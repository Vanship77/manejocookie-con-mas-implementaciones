package services;

import models.Producto;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImplement implements ProductoService {

    @Override
    public List<Producto> listar() {
        return Arrays.asList(
                new Producto(1L, "Laptop", "Computación", 250.25),
                new Producto(2L, "Refrigeradora", "Cocina", 745.31),
                new Producto(3L, "Cama", "Dormitorio", 350.21)
        );
    }

    @Override
    public Optional<Producto> porId(Long id) {
        return listar().stream()
                .filter(p -> p.getIdProducto() == id)  // CORREGIDO: usar == para primitivos
                .findFirst();
    }

}