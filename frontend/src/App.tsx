import { useEffect, useState } from 'react';
import { api } from './services/api';
import type { HomeMenuResponse, MenuItem, MenuVariant } from './types/menu';
import { CheckoutBox } from './components/CheckoutBox';

function getEmailFromToken(token: string): string | null {
  try {
    const payload = JSON.parse(atob(token.split('.')));
    if (payload.exp && payload.exp * 1000 < Date.now()) {
      localStorage.removeItem('token');
      return null;
    }
    return payload.email || payload.sub || null;
  } catch {
    return null;
  }
}

export function App() {
  const [menu, setMenu] = useState<HomeMenuResponse>({ pizzas: [], drinks: [], others: [] });
  const [selected, setSelected] = useState<Record<string, MenuVariant>>({});
  // const [cart, setCart] = useState<{ name: string; size: string; price: number }[]>([]);
  const [cart, setCart] = useState<{ variantId: string; name: string; size: string; price: number }[]>([]);

  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [loggedEmail, setLoggedEmail] = useState('');
  const [openModal, setOpenModal] = useState<'login' | 'register' | null>(null);
  const [authError, setAuthError] = useState('');

  const [orderResult, setOrderResult] = useState<{ id: string; totalAmount: number; status: string } | null>(null);

  useEffect(() => {
    const savedToken = localStorage.getItem('token');
    if (savedToken) {
      const emailFromJwt = getEmailFromToken(savedToken);
      if (emailFromJwt) setLoggedEmail(emailFromJwt);
    }

    void api.get<HomeMenuResponse>('/menu/home').then(({ data }) => {
      setMenu(data);
      const init: Record<string, MenuVariant> = {};
      [...data.pizzas, ...data.drinks, ...data.others].forEach((i) => {
        if (i.variants.length > 0) init[i.id] = i.variants;
      });
      setSelected(init);
    });
  }, []);

  // const addItem = (item: MenuItem) => {
  //   const v = selected[item.id] ?? item.variants;
  //   if (v) setCart([...cart, { name: item.name, size: v.sizeLabel, price: v.price }]);
  // };

  const addItem = (item: MenuItem) => {
  const v = selected[item.id] ?? item.variants;
  if (v) setCart([...cart, { variantId: v.id, name: item.name, size: v.sizeLabel, price: v.price }]);
  };

  const removeItem = (indexToRemove: number) => {
    setCart((prevCart) => prevCart.filter((_, idx) => idx !== indexToRemove));
  };

  const openAuthModal = (mode: 'login' | 'register') => {
    setAuthError('');
    setOpenModal(mode);
  };

  const handleAuthSubmit = async (e: React.FormEvent, mode: 'login' | 'register') => {
    e.preventDefault();
    setAuthError('');

    try {
      const endpoint = mode === 'login' ? '/auth/login' : '/auth/register';
      const payload = mode === 'login' ? { email, password } : { name, email, password };

      const { data } = await api.post(endpoint, payload);

      const jwt = data.accessToken || data.token;

      if (jwt) {
        localStorage.setItem('token', jwt);
        const extractedEmail = getEmailFromToken(jwt) || email;
        setLoggedEmail(extractedEmail);
      } else if (data.authenticated) {
        setLoggedEmail(data.email || email);
      }

      setName('');
      setEmail('');
      setPassword('');
      setOpenModal(null);
    } catch (err: any) {
      const status = err?.response?.status;
      if (status === 409) {
        setAuthError('Este e-mail já está cadastrado.');
      } else if (status === 401) {
        setAuthError('E-mail ou senha inválidos.');
      } else {
        setAuthError('Erro ao conectar com o servidor.');
      }
    }
  };

  const handleLogout = () => {
    localStorage.removeItem('token');
    setLoggedEmail('');
  };

  const allItems = [...menu.pizzas, ...menu.drinks, ...menu.others];
  const total = cart.reduce((sum, i) => sum + i.price, 0);

  return (
    <div className="max-w-3xl mx-auto p-6 font-sans">
      <div className="text-white bg-red-600 mb-6 p-3 rounded-lg flex justify-end items-center gap-3">
        {!loggedEmail ? (
          <>
            <button
              type="button"
              onClick={() => openAuthModal('login')}
              className="border-2 border-white text-white font-semibold px-4 py-2 rounded-lg hover:bg-white hover:text-red-700 active:scale-95 transition cursor-pointer"
            >
              Login
            </button>

            <button
              type="button"
              onClick={() => openAuthModal('register')}
              className="bg-white border-2 border-white text-red-700 font-bold px-4 py-2 rounded-lg shadow-sm hover:bg-red-50 active:scale-95 transition cursor-pointer"
            >
              Registrar
            </button>
          </>
        ) : (
          <div className="flex items-center gap-3">
            <span className="text-sm font-medium">{loggedEmail}</span>
            <button
              type="button"
              onClick={handleLogout}
              className="bg-white/15 text-white text-sm font-semibold px-3 py-1.5 rounded-lg hover:bg-white/25 transition cursor-pointer"
            >
              Sair
            </button>
          </div>
        )}
      </div>

      <h1 className="text-3xl font-bold text-red-600 mb-6">iPizza — Cardápio</h1>
            {orderResult && (
        <div className="mb-6 p-4 bg-green-100 border border-green-400 text-green-900 rounded-lg">
          <p className="font-bold">Pedido realizado com sucesso!</p>
          <p className="text-sm">Código: {orderResult.id}</p>
          <p className="text-sm">Total: R$ {orderResult.totalAmount.toFixed(2)} | Status: {orderResult.status}</p>
        </div>
      )}


      <div className="grid gap-4 mb-8">
        {allItems.map((item) => {
          const current = selected[item.id] ?? item.variants;
          return (
            <div key={item.id} className="border p-4 rounded-lg flex justify-between items-center bg-white">
              <div>
                <h2 className="font-bold text-lg">{item.name}</h2>
                <p className="text-sm text-gray-500">{item.description}</p>
                <div className="flex gap-2 mt-2">
                  {item.variants.map((v) => (
                    <button
                      key={v.id}
                      type="button"
                      onClick={() => setSelected({ ...selected, [item.id]: v })}
                      className={`px-2 py-1 text-xs border rounded cursor-pointer ${
                        current?.id === v.id ? 'bg-red-600 text-white' : ''
                      }`}
                    >
                      {v.sizeLabel} (R$ {v.price.toFixed(2)})
                    </button>
                  ))}
                </div>
              </div>
              <button
                type="button"
                onClick={() => addItem(item)}
                className="bg-red-600 text-white px-4 py-2 rounded font-bold cursor-pointer"
              >
                + Adicionar
              </button>
            </div>
          );
        })}
      </div>

      <div className="border-t pt-6">
        <h2 className="text-xl font-bold mb-2">
          Carrinho ({cart.length} itens) — Total: R$ {total.toFixed(2)}
        </h2>

        <ul className="space-y-2">
          {cart.map((c, idx) => (
            <li
              key={idx}
              className="flex justify-between items-center bg-gray-50 px-3 py-2 rounded-lg"
            >
              <span className="text-sm text-gray-700">
                {c.name} ({c.size}) – R$ {c.price.toFixed(2)}
              </span>
              <button
                type="button"
                onClick={() => removeItem(idx)}
                aria-label="Remover item do carrinho"
                className="p-2 text-gray-500 rounded-lg hover:text-red-600 hover:bg-red-50 transition-colors focus:outline-none focus:ring-2 focus:ring-red-200 cursor-pointer"
              >
                <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth="2"
                    d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"
                  />
                </svg>
              </button>
            </li>
          ))}
        </ul>

        {cart.length > 0 && !loggedEmail && (
          <form onSubmit={(e) => handleAuthSubmit(e, 'login')} className="mt-4 flex gap-2">
            <input
              type="email"
              placeholder="E-mail"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              className="border p-2 rounded"
              required
            />
            <input
              type="password"
              placeholder="Senha"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              className="border p-2 rounded"
              required
            />
            <button type="submit" className="bg-green-600 text-white px-4 py-2 rounded font-bold cursor-pointer">
              Entrar e Pedir
            </button>
          </form>
        )}

        {cart.length > 0 && loggedEmail && (
          <CheckoutBox
            loggedEmail={loggedEmail}
            items={cart.map((c) => ({ variantId: c.variantId, quantity: 1 }))}
            onSuccess={(order) => { setOrderResult(order); setCart([]); }}
          />
        )}


        {loggedEmail && (
          <p className="mt-4 text-green-700 font-bold">
            Logado como {loggedEmail}! Pronto para enviar ao order-service.
          </p>
        )}
      </div>

              {openModal && (
        <div
          onClick={() => setOpenModal(null)}
          className="fixed inset-0 bg-black/50 flex items-center justify-center p-4 z-50"
        >
          <div
            onClick={(e) => e.stopPropagation()}
            className="bg-white rounded-xl p-6 w-full max-w-sm shadow-xl relative"
          >
            <button
              type="button"
              onClick={() => setOpenModal(null)}
              className="absolute top-3 right-3 text-gray-400 hover:text-gray-700 font-bold cursor-pointer"
            >
              ✕
            </button>

            <h2 className="text-xl font-bold text-gray-800 mb-4">
              {openModal === 'login' ? 'Fazer Login' : 'Criar Conta'}
            </h2>

            {authError && (
              <div className="mb-3 p-2.5 rounded-lg bg-red-50 border border-red-200 text-red-700 text-sm">
                {authError}
              </div>
            )}

            <form
              onSubmit={(e) => handleAuthSubmit(e, openModal)}
              className="space-y-3"
            >
              {openModal === 'register' && (
                <input
                  type="text"
                  placeholder="Seu nome"
                  value={name}
                  onChange={(e) => setName(e.target.value)}
                  className="w-full border p-2.5 rounded-lg"
                  required
                />
              )}

              <input
                type="email"
                placeholder="Seu e-mail"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                className="w-full border p-2.5 rounded-lg"
                required
              />

              <input
                type="password"
                placeholder="Sua senha"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                className="w-full border p-2.5 rounded-lg"
                required
              />

              <button
                type="submit"
                className="w-full bg-red-600 text-white font-bold py-2.5 rounded-lg hover:bg-red-700 transition cursor-pointer"
              >
                {openModal === 'login' ? 'Entrar' : 'Registrar'}
              </button>
            </form>
          </div>
        </div>
      )}



    </div>
  );
}

export default App;
