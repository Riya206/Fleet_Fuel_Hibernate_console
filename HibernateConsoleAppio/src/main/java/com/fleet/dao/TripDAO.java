package com.fleet.dao;

import com.fleet.bean.Trip;
import com.fleet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class TripDAO {

    public boolean recordTrip(Trip t) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(t);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public List<Trip> findTripsByVehicle(String vehicleID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Trip t WHERE t.vehicle.vehicleID = :vid", Trip.class)
                          .setParameter("vid", vehicleID)
                          .list();
        }
    }
}
