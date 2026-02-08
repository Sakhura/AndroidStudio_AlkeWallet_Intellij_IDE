package com.alkemy.wallet.model;

import com.alkemy.wallet.util.TipoMoneda;

/**
 * Implementación concreta de la interfaz Cuenta
 * Representa una cuenta de wallet digital con operaciones básicas
 * 
 * @author Alkemy Digital
 * @version 1.0
 */
public class CuentaImpl implements Cuenta {
    
    private String titular;
    private double saldo;
    private TipoMoneda moneda;
    
    /**
     * Constructor para crear una nueva cuenta
     * @param titular nombre del titular de la cuenta
     * @param moneda tipo de moneda inicial
     */
    public CuentaImpl(String titular, TipoMoneda moneda) {
        this.titular = titular;
        this.moneda = moneda;
        this.saldo = 0.0;
    }
    
    /**
     * Constructor para crear una cuenta con saldo inicial
     * @param titular nombre del titular
     * @param moneda tipo de moneda
     * @param saldoInicial saldo inicial de la cuenta
     */
    public CuentaImpl(String titular, TipoMoneda moneda, double saldoInicial) {
        this.titular = titular;
        this.moneda = moneda;
        this.saldo = saldoInicial >= 0 ? saldoInicial : 0.0;
    }
    
    @Override
    public double consultarSaldo() {
        return this.saldo;
    }
    
    @Override
    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser mayor a cero");
        }
        this.saldo += monto;
    }
    
    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser mayor a cero");
        }
        if (monto > this.saldo) {
            throw new IllegalArgumentException("Saldo insuficiente. Saldo disponible: " + 
                                             String.format("%.2f", this.saldo));
        }
        this.saldo -= monto;
    }
    
    @Override
    public String getTitular() {
        return this.titular;
    }
    
    @Override
    public TipoMoneda getMoneda() {
        return this.moneda;
    }
    
    @Override
    public void setMoneda(TipoMoneda moneda) {
        this.moneda = moneda;
    }
    
    @Override
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    /**
     * Representación en String de la cuenta
     * @return información de la cuenta
     */
    @Override
    public String toString() {
        return "Cuenta{" +
                "titular='" + titular + '\'' +
                ", saldo=" + String.format("%.2f", saldo) +
                ", moneda=" + moneda +
                '}';
    }
}
