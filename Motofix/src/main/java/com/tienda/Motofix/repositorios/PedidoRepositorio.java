package com.tienda.Motofix.repositorios;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.Motofix.model.Pedido;

public interface PedidoRepositorio extends JpaRepository<Pedido, Integer> {

}
