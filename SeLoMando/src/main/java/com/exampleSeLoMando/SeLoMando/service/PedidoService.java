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
        return pedidoRepository.guardar(pedido);
    }

    /*     // sacamos equipaje y colocamos string
    public String saveEquipaje(Equipaje equipaje) {
    // primero colocar o llamar a la validacion o metodo
    String resultado = equipajeRepository.restriccion(equipaje);

    if ("no".equals(resultado)) {
      // if return no en la validacion o metodo del repository,
      // retornamos un mensaje de limite.
      return "Se ha alcanzado el límite de capacidad (500 kg). No se puede registrar más equipaje.";
    }
        equipajeRepository.guardar(equipaje);
        return "Equipaje registrado correctamente.";
    }*/
    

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

}
