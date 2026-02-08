package com.alkemy.wallet.util;

/**
 * Enumeración de los tipos de moneda soportados por Alke Wallet
 * 
 * @author Alkemy Digital
 * @version 1.0
 */
public enum TipoMoneda {
    /**
     * Peso Chileno
     */
    CLP("Peso Chileno", "$"),
    
    /**
     * Dólar Estadounidense
     */
    USD("Dólar", "US$"),
    
    /**
     * Euro
     */
    EUR("Euro", "€");
    
    private final String nombre;
    private final String simbolo;
    
    /**
     * Constructor del enum
     * @param nombre nombre completo de la moneda
     * @param simbolo símbolo de la moneda
     */
    TipoMoneda(String nombre, String simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
    }
    
    /**
     * Obtiene el nombre de la moneda
     * @return nombre de la moneda
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Obtiene el símbolo de la moneda
     * @return símbolo de la moneda
     */
    public String getSimbolo() {
        return simbolo;
    }
    
    @Override
    public String toString() {
        return this.name() + " (" + simbolo + ")";
    }
}
