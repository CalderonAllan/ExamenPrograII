package com.stockfacil.model;

import java.math.BigDecimal;

/**
 * Semana 12. Una fila del reporte agrupado por categoría (no es una tabla).
 */
public class ResumenCategoria {

    private String categoria;
    private int productos;
    private int unidades;
    private BigDecimal valor;

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getProductos() {
        return productos;
    }

    public void setProductos(int productos) {
        this.productos = productos;
    }

    public int getUnidades() {
        return unidades;
    }

    public void setUnidades(int unidades) {
        this.unidades = unidades;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
}
