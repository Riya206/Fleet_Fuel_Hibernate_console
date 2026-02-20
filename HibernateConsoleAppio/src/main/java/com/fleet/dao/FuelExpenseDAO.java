package com.fleet.dao;

import com.fleet.bean.FuelExpense;
import com.fleet.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class FuelExpenseDAO {

    public boolean recordFuelExpense(FuelExpense fe) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(fe);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public List<FuelExpense> findExpensesByVehicle(String vehicleID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM FuelExpense f WHERE f.vehicle.vehicleID = :vid ORDER BY f.purchaseDate", FuelExpense.class)
                          .setParameter("vid", vehicleID)
                          .list();
        }
    }
}
