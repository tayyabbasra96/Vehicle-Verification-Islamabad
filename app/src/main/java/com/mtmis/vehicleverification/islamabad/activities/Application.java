package com.mtmis.vehicleverification.islamabad.activities;


import com.google.android.gms.ads.MobileAds;
import com.mtmis.vehicleverification.islamabad.addUtils.VehicleAppOpenManager;

public class Application extends android.app.Application {
    VehicleAppOpenManager vehicleAppOpenManager;

    @Override
    public void onCreate() {
        super.onCreate();
        MobileAds.initialize(this, initializationStatus -> {});
        vehicleAppOpenManager = new VehicleAppOpenManager(this);

    }
}