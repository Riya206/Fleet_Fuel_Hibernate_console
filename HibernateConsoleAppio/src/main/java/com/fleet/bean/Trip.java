package com.fleet.bean;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="TRIP_TBL")
public class Trip {

    @Id
    @Column(name="TRIP_ID")
    private int tripID;

    @ManyToOne
    @JoinColumn(name="VEHICLE_ID")
    private Vehicle vehicle;

    @Column(name="TRIP_DATE")
    @Temporal(TemporalType.DATE)
    private Date tripDate;

    @Column(name="DISTANCE_TRAVELED")
    private double distanceTraveled;

    @Column(name="FUEL_CONSUMED")
    private double fuelConsumed;

	public int getTripID() {
		return tripID;
	}

	public void setTripID(int tripID) {
		this.tripID = tripID;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public Date getTripDate() {
		return tripDate;
	}

	public void setTripDate(Date tripDate) {
		this.tripDate = tripDate;
	}

	public double getDistanceTraveled() {
		return distanceTraveled;
	}

	public void setDistanceTraveled(double distanceTraveled) {
		this.distanceTraveled = distanceTraveled;
	}

	public double getFuelConsumed() {
		return fuelConsumed;
	}

	public void setFuelConsumed(double fuelConsumed) {
		this.fuelConsumed = fuelConsumed;
	}

	@Override
	public String toString() {
		return "Trip [tripID=" + tripID + ", vehicle=" + vehicle + ", tripDate=" + tripDate + ", distanceTraveled="
				+ distanceTraveled + ", fuelConsumed=" + fuelConsumed + "]";
	}

   
}
