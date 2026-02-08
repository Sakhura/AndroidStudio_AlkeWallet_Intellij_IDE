package com.alkemy.wallet.service;

import com.alkemy.wallet.util.TipoMoneda;
import java.util.HashMap;
import java.util.Map;

/**
 * Clase utilitaria para realizar conversiones entre diferentes tipos de moneda
 * Utiliza tasas de cambio simplificadas para propósitos demostrativos
 * 
 * @author Alkemy Digital
 * @version 1.0
 */
public class ConversionMoneda {
    
    // Tasas de cambio base (todos los valores relativos a USD)
    private static final Map<TipoMoneda, Double> TASAS_A_USD = new HashMap<>();
    
    static {
        // 1 USD = 1 USD
        TASAS_A_USD.put(TipoMoneda.USD, 1.0);
        
        // 1 CLP = 0.0011 USD (aprox 900 CLP por USD)
        TASAS_A_USD.put(TipoMoneda.CLP, 0.0011);
        
        // 1 EUR = 1.08 USD (el euro vale un poco más que el dólar)
        TASAS_A_USD.put(TipoMoneda.EUR, 1.08);
    }
    
    /**
     * Convierte un monto de una moneda a otra
     * 
     * @param monto cantidad a convertir
     * @param monedaOrigen moneda de origen
     * @param monedaDestino moneda de destino
     * @return monto convertido
     */
    public static double convertir(double monto, TipoMoneda monedaOrigen, TipoMoneda monedaDestino) {
        if (monto < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        
        if (monedaOrigen == monedaDestino) {
            return monto;
        }
        
        // Primero convertir a USD
        double montoEnUSD = monto * TASAS_A_USD.get(monedaOrigen);
        
        // Luego convertir de USD a la moneda destino
        double tasaDestino = TASAS_A_USD.get(monedaDestino);
        double montoFinal = montoEnUSD / tasaDestino;
        
        // Redondear a 2 decimales
        return Math.round(montoFinal * 100.0) / 100.0;
    }
    
    /**
     * Obtiene la tasa de cambio entre dos monedas
     * 
     * @param monedaOrigen moneda de origen
     * @param monedaDestino moneda de destino
     * @return tasa de cambio
     */
    public static double obtenerTasaCambio(TipoMoneda monedaOrigen, TipoMoneda monedaDestino) {
        if (monedaOrigen == monedaDestino) {
            return 1.0;
        }
        
        double tasaOrigenAUSD = TASAS_A_USD.get(monedaOrigen);
        double tasaDestinoAUSD = TASAS_A_USD.get(monedaDestino);
        
        return tasaOrigenAUSD / tasaDestinoAUSD;
    }
    
    /**
     * Muestra información de todas las tasas de cambio disponibles
     * 
     * @return String con información de tasas
     */
    public static String mostrarTasas() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tasas de cambio (base USD):\n");
        
        for (Map.Entry<TipoMoneda, Double> entry : TASAS_A_USD.entrySet()) {
            sb.append(String.format("1 %s = %.4f USD\n", 
                                  entry.getKey(), 
                                  entry.getValue()));
        }
        
        return sb.toString();
    }
}
