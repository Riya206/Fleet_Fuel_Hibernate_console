package com.fleet.service;

import com.fleet.bean.Vehicle;
import com.fleet.bean.Trip;
import com.fleet.bean.FuelExpense;
import com.fleet.dao.VehicleDAO;
import com.fleet.dao.TripDAO;
import com.fleet.dao.FuelExpenseDAO;

import java.util.Date;
import java.util.List;

public class FleetService {
    private VehicleDAO vehicleDAO = new VehicleDAO();
    private TripDAO tripDAO = new TripDAO();
    private FuelExpenseDAO fuelDAO = new FuelExpenseDAO();

    public boolean logTrip(String vehicleID, Date tripDate, double distance, double fuelConsumed) {
        if (distance <= 0 || fuelConsumed <= 0) return false;
        Vehicle vehicle = vehicleDAO.findVehicle(vehicleID);
        if (vehicle == null) return false;
        if (fuelConsumed > vehicle.getTankCapacity()) return false;

        Trip t = new Trip();
        t.setVehicle(vehicle);
        t.setTripDate(tripDate);
        t.setDistanceTraveled(distance);
        t.setFuelConsumed(fuelConsumed);

        boolean tripInserted = tripDAO.recordTrip(t);
        boolean mileageUpdated = vehicleDAO.updateMileage(vehicleID,
                vehicle.getTotalDistance() + distance,
                vehicle.getTotalFuelUsed() + fuelConsumed);
        return tripInserted && mileageUpdated;
    }

    public boolean recordFuelPurchase(String vehicleID, double fuelVolume, double cost, Date purchaseDate, String stationName) {
        if (fuelVolume <= 0 || cost <= 0) return false;
        Vehicle vehicle = vehicleDAO.findVehicle(vehicleID);
        if (vehicle == null) return false;
        if (fuelVolume > vehicle.getTankCapacity()) return false;

        FuelExpense fe = new FuelExpense();
        fe.setVehicle(vehicle);
        fe.setFuelVolume(fuelVolume);
        fe.setCost(cost);
        fe.setPurchaseDate(purchaseDate);
        fe.setStationName(stationName);

        boolean expenseInserted = fuelDAO.recordFuelExpense(fe);
        boolean fuelUpdated = vehicleDAO.updateMileage(vehicleID,
                vehicle.getTotalDistance(),
                vehicle.getTotalFuelUsed() + fuelVolume);
        return expenseInserted && fuelUpdated;
    }

    public double calculateFuelEfficiency(String vehicleID) {
        Vehicle vehicle = vehicleDAO.findVehicle(vehicleID);
        if (vehicle == null || vehicle.getTotalFuelUsed() == 0) return 0.0;
        return vehicle.getTotalDistance() / vehicle.getTotalFuelUsed();
    }
}
