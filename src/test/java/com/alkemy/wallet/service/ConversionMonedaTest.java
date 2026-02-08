package com.alkemy.wallet.service;

import com.alkemy.wallet.util.TipoMoneda;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase ConversionMoneda
 * Verifican el correcto funcionamiento de las conversiones entre monedas
 * 
 * @author Alkemy Digital
 * @version 1.0
 */
@DisplayName("Pruebas de ConversionMoneda")
class ConversionMonedaTest {
    
    @Test
    @DisplayName("Debe convertir de CLP a USD correctamente")
    void testConvertirCLPaUSD() {
        double montoCLP = 900.0;
        double resultado = ConversionMoneda.convertir(montoCLP, TipoMoneda.CLP, TipoMoneda.USD);
        
        // 900 CLP * 0.0011 = 0.99 USD (aproximadamente 1 USD)
        assertEquals(0.99, resultado, 0.01, 
                    "La conversión de CLP a USD debe ser correcta");
    }
    
    @Test
    @DisplayName("Debe convertir de USD a CLP correctamente")
    void testConvertirUSDaCLP() {
        double montoUSD = 1.0;
        double resultado = ConversionMoneda.convertir(montoUSD, TipoMoneda.USD, TipoMoneda.CLP);
        
        // 1 USD / 0.0011 ≈ 909.09 CLP
        assertEquals(909.09, resultado, 1.0, 
                    "La conversión de USD a CLP debe ser correcta");
    }
    
    @Test
    @DisplayName("Debe convertir de USD a EUR correctamente")
    void testConvertirUSDaEUR() {
        double montoUSD = 100.0;
        double resultado = ConversionMoneda.convertir(montoUSD, TipoMoneda.USD, TipoMoneda.EUR);
        
        // 100 USD / 1.08 ≈ 92.59 EUR
        assertEquals(92.59, resultado, 0.01, 
                    "La conversión de USD a EUR debe ser correcta");
    }
    
    @Test
    @DisplayName("Debe convertir de EUR a USD correctamente")
    void testConvertirEURaUSD() {
        double montoEUR = 100.0;
        double resultado = ConversionMoneda.convertir(montoEUR, TipoMoneda.EUR, TipoMoneda.USD);
        
        // 100 EUR * 1.08 = 108 USD
        assertEquals(108.0, resultado, 0.01, 
                    "La conversión de EUR a USD debe ser correcta");
    }
    
    @Test
    @DisplayName("Debe convertir de CLP a EUR correctamente")
    void testConvertirCLPaEUR() {
        double montoCLP = 1000.0;
        double resultado = ConversionMoneda.convertir(montoCLP, TipoMoneda.CLP, TipoMoneda.EUR);
        
        // 1000 CLP -> USD -> EUR
        // 1000 * 0.0011 = 1.1 USD
        // 1.1 / 1.08 ≈ 1.02 EUR
        assertEquals(1.02, resultado, 0.01, 
                    "La conversión de CLP a EUR debe ser correcta");
    }
    
    @Test
    @DisplayName("Conversión a la misma moneda debe retornar el mismo monto")
    void testConversionMismaMoneda() {
        double monto = 1000.0;
        
        assertEquals(monto, ConversionMoneda.convertir(monto, TipoMoneda.CLP, TipoMoneda.CLP));
        assertEquals(monto, ConversionMoneda.convertir(monto, TipoMoneda.USD, TipoMoneda.USD));
        assertEquals(monto, ConversionMoneda.convertir(monto, TipoMoneda.EUR, TipoMoneda.EUR));
    }
    
    @Test
    @DisplayName("No debe permitir convertir montos negativos")
    void testConversionMontoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            ConversionMoneda.convertir(-100.0, TipoMoneda.USD, TipoMoneda.EUR);
        }, "Convertir monto negativo debe lanzar excepción");
    }
    
    @Test
    @DisplayName("Conversión de cero debe retornar cero")
    void testConversionCero() {
        double resultado = ConversionMoneda.convertir(0.0, TipoMoneda.USD, TipoMoneda.EUR);
        assertEquals(0.0, resultado, "La conversión de cero debe ser cero");
    }
    
    @Test
    @DisplayName("Debe obtener la tasa de cambio correctamente")
    void testObtenerTasaCambio() {
        double tasaUSDtoEUR = ConversionMoneda.obtenerTasaCambio(TipoMoneda.USD, TipoMoneda.EUR);
        
        // 1.0 / 1.08 ≈ 0.926
        assertEquals(0.926, tasaUSDtoEUR, 0.01, 
                    "La tasa de cambio USD a EUR debe ser correcta");
    }
    
    @Test
    @DisplayName("Tasa de cambio a la misma moneda debe ser 1")
    void testTasaCambioMismaMoneda() {
        assertEquals(1.0, ConversionMoneda.obtenerTasaCambio(TipoMoneda.USD, TipoMoneda.USD));
        assertEquals(1.0, ConversionMoneda.obtenerTasaCambio(TipoMoneda.EUR, TipoMoneda.EUR));
        assertEquals(1.0, ConversionMoneda.obtenerTasaCambio(TipoMoneda.CLP, TipoMoneda.CLP));
    }
    
    @Test
    @DisplayName("Debe mostrar información de tasas")
    void testMostrarTasas() {
        String tasas = ConversionMoneda.mostrarTasas();
        
        assertNotNull(tasas, "La información de tasas no debe ser nula");
        assertTrue(tasas.contains("USD"), "Debe contener información de USD");
        assertTrue(tasas.contains("EUR"), "Debe contener información de EUR");
        assertTrue(tasas.contains("CLP"), "Debe contener información de CLP");
    }
    
    @Test
    @DisplayName("Conversiones deben ser consistentes en ambas direcciones")
    void testConsistenciaBidireccional() {
        double montoOriginal = 1000.0;
        
        // CLP -> USD -> CLP
        double enUSD = ConversionMoneda.convertir(montoOriginal, TipoMoneda.CLP, TipoMoneda.USD);
        double denuevoEnCLP = ConversionMoneda.convertir(enUSD, TipoMoneda.USD, TipoMoneda.CLP);
        
        assertEquals(montoOriginal, denuevoEnCLP, 1.0, 
                    "La conversión ida y vuelta debe ser consistente");
    }
    
    @Test
    @DisplayName("Conversiones con decimales deben redondear correctamente")
    void testRedondeoDecimales() {
        double monto = 123.456;
        double resultado = ConversionMoneda.convertir(monto, TipoMoneda.USD, TipoMoneda.EUR);
        
        // Verificar que el resultado tenga máximo 2 decimales
        String resultadoStr = String.valueOf(resultado);
        int posicionPunto = resultadoStr.indexOf('.');
        if (posicionPunto != -1) {
            int decimales = resultadoStr.length() - posicionPunto - 1;
            assertTrue(decimales <= 2, "El resultado debe tener máximo 2 decimales");
        }
    }
}
