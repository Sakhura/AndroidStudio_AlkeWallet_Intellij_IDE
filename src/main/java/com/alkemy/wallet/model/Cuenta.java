package com.alkemy.wallet.model;

import com.alkemy.wallet.util.TipoMoneda;

/**
 * Interfaz que define las operaciones básicas de una cuenta de wallet digital
 * Implementa el principio de reutilización de código mediante interfaces
 * 
 * @author Alkemy Digital
 * @version 1.0
 */
public interface Cuenta {
    
    /**
     * Consulta el saldo actual de la cuenta
     * @return saldo actual
     */
    double consultarSaldo();
    
    /**
     * Realiza un depósito en la cuenta
     * @param monto cantidad a depositar (debe ser positiva)
     * @throws IllegalArgumentException si el monto es negativo o cero
     */
    void depositar(double monto);
    
    /**
     * Realiza un retiro de la cuenta
     * @param monto cantidad a retirar (debe ser positiva y menor o igual al saldo)
     * @throws IllegalArgumentException si el monto es inválido o excede el saldo
     */
    void retirar(double monto);
    
    /**
     * Obtiene el titular de la cuenta
     * @return nombre del titular
     */
    String getTitular();
    
    /**
     * Obtiene el tipo de moneda de la cuenta
     * @return tipo de moneda
     */
    TipoMoneda getMoneda();
    
    /**
     * Establece el tipo de moneda de la cuenta
     * @param moneda nuevo tipo de moneda
     */
    void setMoneda(TipoMoneda moneda);
    
    /**
     * Establece el saldo de la cuenta
     * @param saldo nuevo saldo
     */
    void setSaldo(double saldo);
}
