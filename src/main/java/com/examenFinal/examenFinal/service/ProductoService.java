package com.examenFinal.examenFinal.service;

import com.examenFinal.examenFinal.dto.CrearProductoRequest;
import com.examenFinal.examenFinal.dto.ProductoDTO;
import com.examenFinal.examenFinal.entity.Producto;
import com.examenFinal.examenFinal.entity.Proveedor;
import com.examenFinal.examenFinal.repository.ProductoRepository;
import com.examenFinal.examenFinal.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final ProveedorRepository proveedorRepository;

    public List<ProductoDTO> listarTodos() {
        return productoRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    public ProductoDTO obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        return convertirADTO(producto);
    }

    public List<ProductoDTO> listarStockBajo() {
        return productoRepository.findProductosStockBajo().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    @Transactional
    public ProductoDTO crear(CrearProductoRequest request) {
        Proveedor proveedor = proveedorRepository.findById(request.getIdProveedor())
            .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        Producto producto = Producto.builder()
            .codigo(request.getCodigo())
            .nombre(request.getNombre())
            .descripcion(request.getDescripcion())
            .precioCompra(request.getPrecioCompra())
            .precioVenta(request.getPrecioVenta())
            .stockActual(0)
            .stockMinimo(request.getStockMinimo())
            .proveedor(proveedor)
            .build();

        return convertirADTO(productoRepository.save(producto));
    }

    @Transactional
    public ProductoDTO actualizar(Long id, CrearProductoRequest request) {
        Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Proveedor proveedor = proveedorRepository.findById(request.getIdProveedor())
            .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        producto.setCodigo(request.getCodigo());
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecioCompra(request.getPrecioCompra());
        producto.setPrecioVenta(request.getPrecioVenta());
        producto.setStockMinimo(request.getStockMinimo());
        producto.setProveedor(proveedor);

        return convertirADTO(productoRepository.save(producto));
    }

    private ProductoDTO convertirADTO(Producto producto) {
        return ProductoDTO.builder()
            .idProducto(producto.getIdProducto())
            .codigo(producto.getCodigo())
            .nombre(producto.getNombre())
            .descripcion(producto.getDescripcion())
            .precioCompra(producto.getPrecioCompra())
            .precioVenta(producto.getPrecioVenta())
            .stockActual(producto.getStockActual())
            .stockMinimo(producto.getStockMinimo())
            .idProveedor(producto.getProveedor().getIdProveedor())
            .nombreProveedor(producto.getProveedor().getNombre())
            .stockBajo(producto.getStockActual() <= producto.getStockMinimo())
            .build();
    }
}
