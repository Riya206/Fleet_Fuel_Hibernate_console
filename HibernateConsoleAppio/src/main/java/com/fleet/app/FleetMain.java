package com.fleet.app;

import com.fleet.service.FleetService;
import java.util.Date;
import java.util.Scanner;

public class FleetMain {
    private static FleetService fleetService = new FleetService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Fleet Management Console ---");

        try {
            boolean r = fleetService.logTrip("VH1001", new Date(), 200.0, 10.0);
            System.out.println(r ? "TRIP LOGGED" : "FAILED");
        } catch(Exception e) { System.out.println(e); }

        try {
            boolean r = fleetService.recordFuelPurchase("VH1001", 20.0, 1800.0, new Date(), "HP Pump - Pune");
            System.out.println(r ? "PURCHASE RECORDED" : "FAILED");
        } catch(Exception e) { System.out.println(e); }

        double eff = fleetService.calculateFuelEfficiency("VH1001");
        System.out.println("Fuel Efficiency: " + eff + " km/l");

        sc.close();
    }
}
