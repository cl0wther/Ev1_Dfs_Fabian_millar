package com.example.Prueba_Fabian_millar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Prueba_Fabian_millar.exeption.ClienteNotFoundException;
import com.example.Prueba_Fabian_millar.model.Pedidos;
import com.example.Prueba_Fabian_millar.repository.PedidosRepository;

import java.util.List;


@Service
public class PedidosService {

    @Autowired
    private PedidosRepository pedidoRepository;

    public List<Pedidos> getPedidos() {
        return pedidoRepository.obtenerPedidos();
    }

    public Pedidos getPedidoPorId(int id) {
        Pedidos obj = pedidoRepository.buscarPorId(id);
        if (obj == null) throw new ClienteNotFoundException(id);
        return obj;
    }

    public List<Pedidos> getPedidosPorCliente(int clienteId) {
        return pedidoRepository.obtenerPorCliente(clienteId);
    }

    public Pedidos cambiarEstado(int id, String nuevoEstado) {
        Pedidos obj = pedidoRepository.buscarPorId(id);
        if (obj == null) throw new ClienteNotFoundException(id);
        obj.setEstado(nuevoEstado);
        return pedidoRepository.actualizar(obj);
    }

    public Pedidos savePedido(Pedidos obj) {
        return pedidoRepository.guardar(obj);
    }

    public Pedidos updatePedido(int id, Pedidos obj) {
        if (pedidoRepository.buscarPorId(id) == null) throw new ClienteNotFoundException(id);
        return pedidoRepository.actualizar(obj);
    }

    public String deletePedido(int id) {
        if (pedidoRepository.buscarPorId(id) == null) throw new ClienteNotFoundException(id);
        pedidoRepository.eliminar(id);
        return "Pedido eliminado";
    }


    public int totalPedidos() {
        return pedidoRepository.totalPedidos();
    }
}