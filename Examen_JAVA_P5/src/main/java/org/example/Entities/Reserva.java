package org.example.Entities;

import jakarta.persistence.*;
import org.example.DTO.Cliente;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name="Reservas")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idReserva;
    @Column(name = "fechaReserva")
    private LocalDate fechaReserva;
    @Column(name = "nombreCliente")
    private String nombreCliente;
    @Column(name = "monto")
    private double monto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nombreCliente")
    private Cliente cliente;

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

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}