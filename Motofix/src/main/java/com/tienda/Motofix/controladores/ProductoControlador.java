package com.tienda.Motofix.controladores;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.tienda.Motofix.repositorios.ProductoRepositorio;
import com.tienda.Motofix.model.Producto;

@Controller
@RequestMapping("/productos")
public class ProductoControlador {
    private final ProductoRepositorio productoRepositorio;
    public ProductoControlador(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }
    @GetMapping
    public String ListarProductos(Model model) {
        model.addAttribute("productos", productoRepositorio.findAll());
        return "productos/listar";
    }
    @GetMapping("/nuevo")
    public String NuevoProducto(Model model){
        model.addAttribute("producto", new Producto());
        return "productos/nuevo";
    }
    @PostMapping("/guardar")
    public String GuardarProducto(@ModelAttribute Producto producto){
        productoRepositorio.save(producto);
        return "redirect:/productos";
        }
    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable int id) {
        productoRepositorio.deleteById(id);
        return "redirect:/productos";
    }
    
}
