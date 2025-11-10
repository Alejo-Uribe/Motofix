package com.tienda.Motofix.repositorios;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.Motofix.model.Producto;

public interface ProductoRepositorio extends JpaRepository<Producto, Integer> {

}
