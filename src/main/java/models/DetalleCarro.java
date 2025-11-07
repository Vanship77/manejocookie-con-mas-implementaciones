package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DetalleCarro {
    private List<ItemCarro> items;

    public DetalleCarro() {
        this.items = new ArrayList<>();
    }

    public void addItemCarro(ItemCarro itemCarro) {
        // Buscar si el producto ya existe en el carrito
        Optional<ItemCarro> itemExistente = items.stream()
                .filter(item -> item.getProducto().getIdProducto() == itemCarro.getProducto().getIdProducto())
                .findFirst();

        if (itemExistente.isPresent()) {
            // Si existe, incrementar la cantidad
            ItemCarro item = itemExistente.get();
            item.setCantidad(item.getCantidad() + itemCarro.getCantidad());
        } else {
            // Si no existe, agregar nuevo item
            this.items.add(itemCarro);
        }
    }

    public List<ItemCarro> getItems() { // CORREGIDO: getItems() no getItem()
        return items;
    }

    public double getTotal() {
        return items.stream()
                .mapToDouble(ItemCarro::getSubtotal)
                .sum();
    }
}