package com.fleet.bean;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="FUEL_EXPENSE_TBL")
public class FuelExpense {

    @Id
    @Column(name="EXPENSE_ID")
    private int expenseID;

    @ManyToOne
    @JoinColumn(name="VEHICLE_ID")
    private Vehicle vehicle;

    @Column(name="FUEL_VOLUME")
    private double fuelVolume;

    @Column(name="COST")
    private double cost;

    @Column(name="PURCHASE_DATE")
    @Temporal(TemporalType.DATE)
    private Date purchaseDate;

    @Column(name="STATION_NAME")
    private String stationName;

	public int getExpenseID() {
		return expenseID;
	}

	public void setExpenseID(int expenseID) {
		this.expenseID = expenseID;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public double getFuelVolume() {
		return fuelVolume;
	}

	public void setFuelVolume(double fuelVolume) {
		this.fuelVolume = fuelVolume;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public Date getPurchaseDate() {
		return purchaseDate;
	}

	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	@Override
	public String toString() {
		return "FuelExpense [expenseID=" + expenseID + ", vehicle=" + vehicle + ", fuelVolume=" + fuelVolume + ", cost="
				+ cost + ", purchaseDate=" + purchaseDate + ", stationName=" + stationName + "]";
	}
}
