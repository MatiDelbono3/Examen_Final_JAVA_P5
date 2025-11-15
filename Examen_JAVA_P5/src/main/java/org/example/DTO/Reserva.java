package org.example.DTO;

import java.time.LocalDate;
import java.util.Date;

public class Reserva {
    private int idReserva;
    private LocalDate fechaReserva;
    private String nombreCliente;
    private double monto;

    public Reserva(LocalDate fechaReserva, String nombreCliente, double monto) {
        this.fechaReserva=fechaReserva;
        this.nombreCliente=nombreCliente;
        this.monto=monto;

    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
