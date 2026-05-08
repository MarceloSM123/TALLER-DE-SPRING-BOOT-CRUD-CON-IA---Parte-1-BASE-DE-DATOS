package com.krakedev.producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.producto.entidades.Producto;
import com.krakedev.producto.servicios.ServicioProducto;

import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
public class TestProducto {
	   
    private ServicioProducto productoService;
    private Producto producto;
    
    @BeforeEach
    void setUp() {
        productoService = new ServicioProducto();
        producto = new Producto("PROD001", "Laptop", 999.99);
    }
    
    @Test
    void crearProducto_Exitoso() {
        Producto resultado = productoService.crearProducto(producto);
        
        assertNotNull(resultado);
        assertEquals("PROD001", resultado.getCodigo());
        assertEquals("Laptop", resultado.getNombre());
        assertEquals(999.99, resultado.getPrecio());
    }
    
    @Test
    void crearProducto_CodigoExistente_Exception() {
        productoService.crearProducto(producto);
        
        RuntimeException exception = assertThrows(RuntimeException.class, 
            () -> productoService.crearProducto(producto));
        assertEquals("Ya existe un producto con el código: PROD001", exception.getMessage());
    }
    
    @Test
    void listarTodos_ReturnArrayList() {
        productoService.crearProducto(producto);
        Producto producto2 = new Producto("PROD002", "Mouse", 29.99);
        productoService.crearProducto(producto2);
        
        ArrayList<Producto> resultado = productoService.listarTodos();
        
        assertEquals(2, resultado.size());
        assertEquals("PROD001", resultado.get(0).getCodigo());
        assertEquals("PROD002", resultado.get(1).getCodigo());
    }
    
    @Test
    void buscarPorCodigo_Existente() {
        productoService.crearProducto(producto);
        
        Producto resultado = productoService.buscarPorCodigo("PROD001");
        
        assertNotNull(resultado);
        assertEquals("Laptop", resultado.getNombre());
    }
    
    @Test
    void buscarPorCodigo_NoExistente() {
        Producto resultado = productoService.buscarPorCodigo("PROD999");
        
        assertNull(resultado);
    }
    
    @Test
    void actualizarProducto_Exitoso() {
        productoService.crearProducto(producto);
        Producto productoActualizado = new Producto("PROD001", "Laptop Pro", 1299.99);
        
        Producto resultado = productoService.actualizarProducto("PROD001", productoActualizado);
        
        assertEquals("Laptop Pro", resultado.getNombre());
        assertEquals(1299.99, resultado.getPrecio());
        
        // Verificar que se actualizó correctamente
        Producto verificar = productoService.buscarPorCodigo("PROD001");
        assertEquals("Laptop Pro", verificar.getNombre());
    }
    
    @Test
    void actualizarProducto_NoExistente_Exception() {
        Producto productoActualizado = new Producto("PROD999", "Test", 100.0);
        
        RuntimeException exception = assertThrows(RuntimeException.class,
            () -> productoService.actualizarProducto("PROD999", productoActualizado));
        assertEquals("Producto no encontrado con código: PROD999", exception.getMessage());
    }
    
    @Test
    void eliminarProducto_Exitoso() {
        productoService.crearProducto(producto);
        
        productoService.eliminarProducto("PROD001");
        
        Producto resultado = productoService.buscarPorCodigo("PROD001");
        assertNull(resultado);
        assertEquals(0, productoService.listarTodos().size());
    }
    
    @Test
    void eliminarProducto_NoExistente_Exception() {
        RuntimeException exception = assertThrows(RuntimeException.class,
            () -> productoService.eliminarProducto("PROD999"));
        assertEquals("Producto no encontrado con código: PROD999", exception.getMessage());
    }
    
    @Test
    void listarTodos_CuandoNoHayProductos_ReturnArrayListVacio() {
        ArrayList<Producto> resultado = productoService.listarTodos();
        
        assertNotNull(resultado);
        assertEquals(0, resultado.size());
    }
}
