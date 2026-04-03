package com.exampleSeLoMando.SeLoMando.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.exampleSeLoMando.SeLoMando.model.Pedido;

@Repository
public class PedidoRepository {

    private List <Pedido> listaPedidos = new ArrayList<>();

    //metodo permitir agregar, listar y eliminar productos, incluyendo nombre, precio y categoría. 

    //listar
    public List<Pedido> obtenerPedidos (){
        return listaPedidos;
    }

//-----------------------------------------------------------------------
    public Pedido buscarPorId(Integer id){
        for (Pedido pedido : listaPedidos){
            if (pedido.getId() == id){
                return pedido;
            }
        }
        return null;
    }
        
//--------------------------------------------------------------
    // Para otros casos o actividades si se pide la validacion para otros
    // metodos me sirve hacerlo separado

    //agregar
    public Pedido guardar(Pedido ped){
        listaPedidos.add(ped);
        return ped;
    }

    /*public String restriccion(Consumo nuevoEquipaje) {
    int pesoTotal = 0;
    for (Equipaje equipaje : listaEquipajes) {
        pesoTotal += equipaje.getPeso();
    }

    if (pesoTotal + nuevoEquipaje.getPeso() > 500) {
        return "no";
    } else {
        return "chi";
    }

    }*/

//--------------------------------------------------------------------------------------
    //por si acaso

    public Pedido actualizar(Pedido ped){
        for(int i = 0; i < listaPedidos.size(); i++){
            if(listaPedidos.get(i).getId() == ped.getId()){
                listaPedidos.set(i,ped);
                return ped;   
            }
        }
        return null;
    }
//-------------------------------------------------------------------------------------------

//------------------------------------------------------------------------------------------

    public void eliminar(Integer id){
        Pedido pedido = buscarPorId(id);
        if (pedido!=null){
            listaPedidos.remove(pedido);
        }
    } 

    public int historialClientes(String rut) {
        int contador = 0;
        for (Pedido pedido : listaPedidos) {
            if (pedido.getRut_cliente().equals(rut)) {
                contador += 1;
            }
        }
        return contador;
    }

}
