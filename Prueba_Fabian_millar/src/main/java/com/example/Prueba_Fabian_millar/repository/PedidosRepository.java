package com.example.Prueba_Fabian_millar.repository;

import org.springframework.stereotype.Repository;

import com.example.Prueba_Fabian_millar.model.Pedidos;

import java.util.ArrayList;
import java.util.List;


@Repository
public class PedidosRepository {

    private List<Pedidos> listaPedidos = new ArrayList<>();
        public PedidosRepository() {
        
        listaPedidos.add(new Pedidos(1, "12", 10, 20.000, "Completo", "07/04/26"));
        listaPedidos.add(new Pedidos(2, "15", 12, 25.000, "Cancelado", "02/04/26"));
        }





    public List<Pedidos> obtenerPedidos() {
        return listaPedidos;
    }


    public Pedidos buscarPorId(int id) {
        for (Pedidos p : listaPedidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }


    public List<Pedidos> obtenerPorCliente(int clienteId) {
        List<Pedidos> resultado = new ArrayList<>();
        for (Pedidos p : listaPedidos) {
            if (p.getClienteId() == clienteId) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Pedidos> obtenerPorEstado(String estado) {
        List<Pedidos> resultado = new ArrayList<>();
        for (Pedidos p : listaPedidos) {
            if (p.getEstado().equalsIgnoreCase(estado)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public Pedidos guardar(Pedidos pedidos) {
        listaPedidos.add(pedidos);
        return pedidos;
    }


    public Pedidos actualizar(Pedidos pedidos) {
        int idPosicion = 0;
        for (int i = 0; i < listaPedidos.size(); i++) {
            if (listaPedidos.get(i).getId() == pedidos.getId()) {
                idPosicion = i;
            }
        }
        listaPedidos.set(idPosicion, pedidos);
        return pedidos;
    }

    public void eliminar(int id) {
        listaPedidos.removeIf(p -> p.getId() == id);
    }

    public int totalPedidos() {
        return listaPedidos.size();
    }

}




