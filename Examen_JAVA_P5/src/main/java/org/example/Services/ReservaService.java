package org.example.Services;

import java.time.LocalDate;
import java.util.List;

import org.example.DTO.Reserva;
import org.example.Repositories.ReservaDAO;

public class ReservaService {

    private ReservaDAO reservaDAO;

    public  ReservaService( ReservaDAO reservaDAO)
    {
        this.reservaDAO = reservaDAO;
    }

    public void CrearReserva(Reserva reserva) {

        if (reserva.getFechaReserva() == null) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (reserva.getNombreCliente() == null || reserva.getNombreCliente().isEmpty()) {
            throw new IllegalArgumentException("El nommbre del cliente es obligatorio");
        }
        if (reserva.getMonto() <0 ) {
            throw new IllegalArgumentException("El teléfono debe tener al menos 10 dígitos");
        }


        reservaDAO.CrearReserva(reserva);
    }

    public List<Reserva> ObtenerReservas() {
        return reservaDAO.ObtenerReservas();
    }

    public void ActualizarReserva(Integer idReserva, LocalDate fechaReserva, String nombreCliente, double monto) {

        if (idReserva == null || idReserva <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }


        if (fechaReserva==null) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (nombreCliente == null || nombreCliente.isEmpty()) {
            throw new IllegalArgumentException("El apellido es obligatorio");
        }
        if (monto <0 ) {
            throw new IllegalArgumentException("El teléfono debe tener al menos 10 dígitos");
        }


        reservaDAO.ActualizarReserva(idReserva, fechaReserva, nombreCliente, monto);
    }

    public void EliminarPaciente(Integer idReserva) {
        if (idReserva == null || idReserva <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }

        reservaDAO.EliminarReserva(idReserva);
    }
}