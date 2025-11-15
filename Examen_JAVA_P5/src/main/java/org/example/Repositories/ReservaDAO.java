package org.example.Repositories;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.time.LocalDate;

import org.example.Connections.HibernateUtils;
import org.example.DTO.Cliente;
import org.example.DTO.Reserva;
import org.hibernate.Session;




public class ReservaDAO {
    public void CrearReserva(Reserva reserva) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            session.save(reserva);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Reserva> ObtenerReservas() {
        try (Session session = HibernateUtils.getSession()) {
            CriteriaBuilder builder =  session.getCriteriaBuilder();
            CriteriaQuery<Reserva> criteria = builder.createQuery(Reserva.class);
            Root<Reserva> root = criteria.from(Reserva.class);
            criteria.select(root);
            return session.createQuery(criteria).getResultList();
        }
    }

    public void ActualizarReserva(Integer idReserva, LocalDate fechaReserva, String nombreCliente, double monto) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Reserva reserva = session.get(Reserva.class, idReserva);
            if (reserva != null) {
                reserva.setFechaReserva(fechaReserva);
                reserva.setNombreCliente(nombreCliente);
                reserva.setMonto(monto);
                session.update(reserva);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void EliminarReserva(Integer idReserva) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Reserva reserva = session.get(Reserva.class, idReserva);
            if (reserva != null) {
                session.delete(reserva);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
