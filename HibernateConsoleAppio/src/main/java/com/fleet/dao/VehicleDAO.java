package com.fleet.dao;

import com.fleet.bean.Vehicle;
import com.fleet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class VehicleDAO {

    public Vehicle findVehicle(String vehicleID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Vehicle.class, vehicleID);
        }
    }

    public boolean insertVehicle(Vehicle v) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(v);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateMileage(String vehicleID, double newDistance, double newFuel) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Vehicle v = session.get(Vehicle.class, vehicleID);
            if (v != null) {
                v.setTotalDistance(newDistance);
                v.setTotalFuelUsed(newFuel);
                session.update(v);
                tx.commit();
                return true;
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteVehicle(String vehicleID) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Vehicle v = session.get(Vehicle.class, vehicleID);
            if (v != null) {
                session.remove(v);
                tx.commit();
                return true;
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
        return false;
    }
}
