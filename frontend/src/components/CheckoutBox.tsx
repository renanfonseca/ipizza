import { useState } from 'react';
import { api } from '../services/api';

interface CheckoutProps {
  loggedEmail: string;
  items: { variantId: string; quantity: number }[];
  onSuccess: (order: { id: string; totalAmount: number; status: string }) => void;
}

export function CheckoutBox({ loggedEmail, items, onSuccess }: CheckoutProps) {
  const [address, setAddress] = useState('');
  const [payment, setPayment] = useState('PIX');
  const [error, setError] = useState('');

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError('');
    try {
      const { data } = await api.post('/orders', {
        deliveryAddress: address,
        paymentMethod: payment,
        items,
      });
      onSuccess(data);
      setAddress('');
    } catch {
      setError('Erro ao enviar pedido. Verifique se você está logado.');
    }
  };

  return (
    <form onSubmit={handleSubmit} className="mt-4 space-y-3 bg-gray-50 p-4 rounded-lg border">
      <p className="text-sm font-semibold text-gray-700">Entregar para: {loggedEmail}</p>
      <input
        type="text"
        placeholder="Endereço de entrega"
        value={address}
        onChange={(e) => setAddress(e.target.value)}
        className="border p-2 rounded w-full bg-white"
        required
      />
      <div className="flex gap-2">
        <select value={payment} onChange={(e) => setPayment(e.target.value)} className="border p-2 rounded bg-white">
          <option value="PIX">PIX</option>
          <option value="CREDIT_CARD">Cartão de Crédito</option>
          <option value="DEBIT_CARD">Cartão de Débito</option>
          <option value="CASH">Dinheiro</option>
        </select>
        <button type="submit" className="bg-green-600 text-white px-6 py-2 rounded font-bold cursor-pointer flex-1">
          Finalizar Pedido
        </button>
      </div>
      {error && <p className="text-xs text-red-600">{error}</p>}
    </form>
  );
}
