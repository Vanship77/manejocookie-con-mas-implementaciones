package models;

/**
 *
 * AUTOR: GABRIEL QUIJIJE PAZMIÑO
 * FECHA: 06/11/2025
 * DESCRIPCIÓN:
 *
 */

public class Producto {

    // ============================
    //   Atributos o propiedades
    // ============================

    /** Identificador único del producto */
    private long idProducto;

    /** Nombre del producto */
    private String nombre;

    /** Categoría o tipo del producto */
    private String categoria;

    /** Precio del producto */
    private double precio;

    // ============================
    //   Constructores
    // ============================

    /**
     * Constructor vacío.
     * Se utiliza cuando se desea crear un objeto sin inicializarlo todavía.
     */
    public Producto() {
        // Constructor por defecto
    }

    /**
     * Constructor con parámetros.
     * Permite crear un producto con todos sus valores definidos desde el inicio.
     *
     * @param idProducto identificador del producto
     * @param nombre nombre del producto
     * @param categoria categoría a la que pertenece el producto
     * @param precio precio del producto
     */
    public Producto(long idProducto, String nombre, String categoria, double precio) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    // ============================
    //   Métodos Getter y Setter
    // ============================

    /**
     * Devuelve el identificador del producto.
     * @return idProducto
     */
    public long getIdProducto() {
        return idProducto;
    }

    /**
     * Asigna un nuevo valor al identificador del producto.
     * @param idProducto identificador único
     */
    public void setIdProducto(long idProducto) {
        this.idProducto = idProducto;
    }

    /**
     * Devuelve el nombre del producto.
     * @return nombre del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna un nuevo nombre al producto.
     * @param nombre nombre del producto
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve la categoría del producto.
     * @return categoría
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Asigna una categoría al producto.
     * @param categoria tipo o grupo al que pertenece el producto
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Devuelve el precio del producto.
     * @return precio
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Asigna un nuevo precio al producto.
     * @param precio valor numérico del producto
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }


}
