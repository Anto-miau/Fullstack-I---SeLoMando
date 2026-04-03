package com.exampleSeLoMando.SeLoMando.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exampleSeLoMando.SeLoMando.model.Pedido;
import com.exampleSeLoMando.SeLoMando.repository.PedidoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public List<Pedido> getPedidos() {
        return pedidoRepository.obtenerPedidos();
    }

    public Pedido savePedido(Pedido pedido) {
        int montoFinal = calcularMontoFinal(pedido.getRut_cliente(), pedido.getMonto_neto());
        pedido.setMonto_final(montoFinal);
        return pedidoRepository.guardar(pedido);
    }

    public int calcularMontoFinal(String rut, Integer monto_neto) {
        int cantPedidos = pedidoRepository.historialClientes(rut);
        int desc = 0;

        if (cantPedidos < 3) {
            desc = 0;
        } else if (cantPedidos >= 3 && cantPedidos <= 5) {
            desc = 5;
        } else if (cantPedidos > 5) {
            desc = 10;
        }
        int montoFinal = monto_neto - (monto_neto * desc / 100);
        return montoFinal;
    }


    public Pedido updatePedido(Pedido pedido) {
        return pedidoRepository.actualizar(pedido);
    }

    // public string para devolver mensaje
    public String deletePedido(Integer id) {
        pedidoRepository.eliminar(id);
        return "Pedido eliminado";
    }

    public Pedido getPedido(Integer id) {
        return pedidoRepository.buscarPorId(id);
    }

    public int getHistorialClientes(String rut) {
        return pedidoRepository.historialClientes(rut);
    }

}

