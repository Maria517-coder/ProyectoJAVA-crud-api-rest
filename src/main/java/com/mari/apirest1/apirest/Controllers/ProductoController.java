// Expone los endpoints para trabajar con la base de datas
package com.mari.apirest1.apirest.Controllers;
// acá ponemos todas las direcciones y URL para que las personas puedan consumir la informacion que le queremos dar

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mari.apirest1.apirest.Repositories.ProductoRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.mari.apirest1.apirest.Entities.Producto;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;



@RestController // Rest
@RequestMapping("/productos")// si una persona llama a nuestro puerto donde esta escuchando /productos va a poder ingresar a nuestra base de datos productos
public class ProductoController {

    // inyectar una instancia en nuestro repositorio
    @Autowired
    private ProductoRepository productoRepository; //Jpa trae todas las herramientas para hacer una conexión con la base de datos

    // Traer todos los productos

    @GetMapping //metodo http, traer información
    public List <Producto> obtenerProductos(){
        return productoRepository.findAll(); // me trae todos los productos
    }

    // Traer UN producto

    @GetMapping("/{id}")
    public Producto obtenerProductoId(@PathVariable Long id){
        return productoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("No se encontro el producto: " + id)); // si encuentra devuelve, sino error
    }

    // Agregar un nuevo producto
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto){ // acá debe recibir el body o request body
        return productoRepository.save(producto);// Devuelvo el producto tal cual lo encontré
    } 

    // Actualizar un producto

    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto detallesProducto){
        Producto producto = productoRepository.findById(id) // queremos devolverlo antes de devolverlo por lo que lo guardamos en una variable, lo modificamos y luego lo mandamos.
        .orElseThrow(() -> new RuntimeException("No se encontro el producto: " + id)); // si encuentra devuelve, sino error

        producto.setNombre(detallesProducto.getNombre());
        producto.setPrecio(detallesProducto.getPrecio());

        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}")
    public String borrarProducto(@PathVariable Long id){
        Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("No se encontró el producto con el ID: "+ id)
            );

        productoRepository.delete(producto);
        return "El producto con el ID: " + id + "fue eliminado correctamente.";
    }
}
