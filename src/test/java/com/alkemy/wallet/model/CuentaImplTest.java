package com.alkemy.wallet.model;

import com.alkemy.wallet.util.TipoMoneda;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase CuentaImpl
 * Verifican el correcto funcionamiento de todas las operaciones de la cuenta
 * 
 * @author Alkemy Digital
 * @version 1.0
 */
@DisplayName("Pruebas de CuentaImpl")
class CuentaImplTest {
    
    private Cuenta cuenta;
    
    @BeforeEach
    void setUp() {
        cuenta = new CuentaImpl("Juan Pérez", TipoMoneda.CLP);
    }
    
    @Test
    @DisplayName("Debe crear una cuenta con saldo inicial en cero")
    void testCrearCuentaSaldoCero() {
        assertEquals(0.0, cuenta.consultarSaldo(), 
                    "El saldo inicial debe ser cero");
        assertEquals("Juan Pérez", cuenta.getTitular(), 
                    "El titular debe ser el especificado");
        assertEquals(TipoMoneda.CLP, cuenta.getMoneda(), 
                    "La moneda debe ser la especificada");
    }
    
    @Test
    @DisplayName("Debe crear una cuenta con saldo inicial específico")
    void testCrearCuentaConSaldoInicial() {
        Cuenta cuentaConSaldo = new CuentaImpl("María García", TipoMoneda.USD, 1000.0);
        assertEquals(1000.0, cuentaConSaldo.consultarSaldo(), 
                    "El saldo inicial debe ser 1000");
    }
    
    @Test
    @DisplayName("Debe permitir depositar montos positivos")
    void testDepositarMontoPositivo() {
        cuenta.depositar(5000.0);
        assertEquals(5000.0, cuenta.consultarSaldo(), 
                    "El saldo debe aumentar correctamente");
        
        cuenta.depositar(2500.0);
        assertEquals(7500.0, cuenta.consultarSaldo(), 
                    "El saldo debe acumularse correctamente");
    }
    
    @Test
    @DisplayName("No debe permitir depositar montos negativos")
    void testDepositarMontoNegativo() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cuenta.depositar(-100.0);
        });
        
        String expectedMessage = "El monto a depositar debe ser mayor a cero";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage), 
                  "Debe lanzar excepción con mensaje apropiado");
    }
    
    @Test
    @DisplayName("No debe permitir depositar cero")
    void testDepositarCero() {
        assertThrows(IllegalArgumentException.class, () -> {
            cuenta.depositar(0.0);
        }, "Depositar cero debe lanzar excepción");
    }
    
    @Test
    @DisplayName("Debe permitir retirar cuando hay saldo suficiente")
    void testRetirarConSaldoSuficiente() {
        cuenta.depositar(10000.0);
        cuenta.retirar(3000.0);
        assertEquals(7000.0, cuenta.consultarSaldo(), 
                    "El saldo debe disminuir correctamente");
    }
    
    @Test
    @DisplayName("No debe permitir retirar sin saldo suficiente")
    void testRetirarSinSaldoSuficiente() {
        cuenta.depositar(100.0);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cuenta.retirar(200.0);
        });
        
        assertTrue(exception.getMessage().contains("Saldo insuficiente"), 
                  "Debe indicar saldo insuficiente");
    }
    
    @Test
    @DisplayName("No debe permitir retirar montos negativos")
    void testRetirarMontoNegativo() {
        cuenta.depositar(1000.0);
        
        assertThrows(IllegalArgumentException.class, () -> {
            cuenta.retirar(-50.0);
        }, "Retirar monto negativo debe lanzar excepción");
    }
    
    @Test
    @DisplayName("No debe permitir retirar cero")
    void testRetirarCero() {
        cuenta.depositar(1000.0);
        
        assertThrows(IllegalArgumentException.class, () -> {
            cuenta.retirar(0.0);
        }, "Retirar cero debe lanzar excepción");
    }
    
    @Test
    @DisplayName("Debe consultar el saldo correctamente")
    void testConsultarSaldo() {
        assertEquals(0.0, cuenta.consultarSaldo());
        
        cuenta.depositar(5000.0);
        assertEquals(5000.0, cuenta.consultarSaldo());
        
        cuenta.retirar(2000.0);
        assertEquals(3000.0, cuenta.consultarSaldo());
    }
    
    @Test
    @DisplayName("Debe cambiar el tipo de moneda")
    void testCambiarMoneda() {
        assertEquals(TipoMoneda.CLP, cuenta.getMoneda());
        
        cuenta.setMoneda(TipoMoneda.USD);
        assertEquals(TipoMoneda.USD, cuenta.getMoneda());
    }
    
    @Test
    @DisplayName("Debe permitir establecer el saldo directamente")
    void testSetSaldo() {
        cuenta.setSaldo(15000.0);
        assertEquals(15000.0, cuenta.consultarSaldo());
    }
    
    @Test
    @DisplayName("Múltiples operaciones deben mantener consistencia")
    void testOperacionesMultiples() {
        cuenta.depositar(10000.0);  // 10000
        cuenta.depositar(5000.0);   // 15000
        cuenta.retirar(3000.0);     // 12000
        cuenta.depositar(2000.0);   // 14000
        cuenta.retirar(1000.0);     // 13000
        
        assertEquals(13000.0, cuenta.consultarSaldo(), 
                    "El saldo final debe ser correcto después de múltiples operaciones");
    }
    
    @Test
    @DisplayName("ToString debe mostrar información correcta")
    void testToString() {
        cuenta.depositar(5000.50);
        String resultado = cuenta.toString();
        
        assertTrue(resultado.contains("Juan Pérez"), 
                  "Debe contener el nombre del titular");
        assertTrue(resultado.contains("5000.50") || resultado.contains("5000,50"), 
                  "Debe contener el saldo");
        assertTrue(resultado.contains("CLP"), 
                  "Debe contener el tipo de moneda");
    }
}
