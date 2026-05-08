package com.krakedev.producto.servicios;

import org.springframework.stereotype.Service;

import com.krakedev.producto.entidades.Producto;

import java.util.ArrayList;

@Service
public class ServicioProducto {
	 // Almacenamiento en memoria usando ArrayList
    private final ArrayList<Producto> productos = new ArrayList<Producto>();
    
    // Crear un registro
    public Producto crearProducto(Producto producto) {
        // Verificar si ya existe un producto con el mismo código
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p.getCodigo().equals(producto.getCodigo())) {
                throw new RuntimeException("Ya existe un producto con el código: " + producto.getCodigo());
            }
        }
        productos.add(producto);
        return producto;
    }
    
    // Listar todos los registros
    public ArrayList<Producto> listarTodos() {
        ArrayList<Producto> copia = new ArrayList<Producto>();
        for (int i = 0; i < productos.size(); i++) {
            copia.add(productos.get(i));
        }
        return copia;
    }
    
    // Buscar un registro por identificador (retorna null si no existe)
    public Producto buscarPorCodigo(String codigo) {
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            if (producto.getCodigo().equals(codigo)) {
                return producto;
            }
        }
        return null;
    }
    
    // Actualizar un registro
    public Producto actualizarProducto(String codigo, Producto productoActualizado) {
        for (int i = 0; i < productos.size(); i++) {
            Producto productoExistente = productos.get(i);
            if (productoExistente.getCodigo().equals(codigo)) {
                productoExistente.setNombre(productoActualizado.getNombre());
                productoExistente.setPrecio(productoActualizado.getPrecio());
                return productoExistente;
            }
        }
        throw new RuntimeException("Producto no encontrado con código: " + codigo);
    }
    
    // Eliminar un registro
    public void eliminarProducto(String codigo) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getCodigo().equals(codigo)) {
                productos.remove(i);
                return;
            }
        }
        throw new RuntimeException("Producto no encontrado con código: " + codigo);
    }
}
