package org.example;

import java.time.LocalDate;
import java.util.Date;

import org.example.DTO.Reserva;

import org.example.Repositories.ReservaDAO;
import org.example.Services.ReservaService;


public class Main {

    public static void main(String[] args) {


        ReservaService reservaService = new ReservaService(new ReservaDAO());


        try {
            Reserva nuevaReserva = new Reserva(LocalDate.of (2025, 3, 1), "Maximiliano Lovera", 450000);
            reservaService.CrearReserva(nuevaReserva);
            System.out.println("Reserva creada con éxito");

        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear reserva: " + e.getMessage());
        }


        try {
            System.out.println("Listado de reservas:");
            reservaService.ObtenerReservas().forEach(reserva -> {
                System.out.println(reserva.getIdReserva() + " " );
            });
        } catch (Exception e) {
            System.out.println("Error al obtener reservas: " + e.getMessage());
        }


        try {
            reservaService.ActualizarReserva(3, LocalDate.of(2025, 1, 4), "Maximiliano Lovera", 450000);
            System.out.println("Paciente actualizado con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al actualizar paciente: " + e.getMessage());
        }


        try {
            reservaService.EliminarPaciente(1);
            System.out.println("Reserva eliminada con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al eliminar reserva: " + e.getMessage());
        }



    }
}