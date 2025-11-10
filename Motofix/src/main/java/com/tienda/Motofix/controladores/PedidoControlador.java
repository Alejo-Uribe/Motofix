package com.tienda.Motofix.controladores;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.tienda.Motofix.repositorios.PedidoRepositorio;
import com.tienda.Motofix.model.Pedido;
import com.tienda.Motofix.model.Producto;
import com.tienda.Motofix.repositorios.ProductoRepositorio;
import com.tienda.Motofix.model.Cliente;
import com.tienda.Motofix.repositorios.ClienteRepositorio;

@Controller
@RequestMapping("/pedidos")
public class PedidoControlador {
    private final PedidoRepositorio pedidoRepositorio;
    private final ProductoRepositorio productoRepositorio;
    private final ClienteRepositorio clienteRepositorio;
    public PedidoControlador(PedidoRepositorio pedidoRepositorio,
                             ProductoRepositorio productoRepositorio,
                             ClienteRepositorio clienteRepositorio) {
        this.pedidoRepositorio = pedidoRepositorio;
        this.productoRepositorio = productoRepositorio;
        this.clienteRepositorio = clienteRepositorio;
    }

    @GetMapping
    public String ListarPedidos(Model model) {
        model.addAttribute("pedidos", pedidoRepositorio.findAll());
        return "pedidos/listar";
    }
    @GetMapping("/nuevo")
    public String NuevoPedido(Model model){
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("productos", productoRepositorio.findAll());
        model.addAttribute("clientes", clienteRepositorio.findAll());
        return "pedidos/nuevo";
    }

    @PostMapping("/guardar")
    public String GuardarPedido(@ModelAttribute Pedido pedido) {
        pedidoRepositorio.save(pedido);
        return "redirect:/pedidos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPedido(@PathVariable int id) {
        pedidoRepositorio.deleteById(id);
        return "redirect:/pedidos";
    }
}
