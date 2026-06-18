package models.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FuelLogCreate {

    @JsonProperty("vehicle_id")
    private int vehicleId;

    @JsonProperty("date")
    private String date;

    @JsonProperty ("odometer_reading")
    private double odometerReading;

    @JsonProperty("fuel_quantity")
    private double fuelQuantity;

    @JsonProperty("price_per_liter")
    private double pricePerLiter;

    @JsonProperty ("is_full_tank")
    private boolean isFullTank;

    @JsonProperty ("missed")
    private boolean missed;

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getOdometerReading() {
        return odometerReading;
    }

    public void setOdometerReading(double odometerReading) {
        this.odometerReading = odometerReading;
    }

    public double getFuelQuantity() {
        return fuelQuantity;
    }

    public void setFuelQuantity(double fuelQuantity) {
        this.fuelQuantity = fuelQuantity;
    }

    public double getPricePerLiter() {
        return pricePerLiter;
    }

    public void setPricePerLiter(double pricePerLiter) {
        this.pricePerLiter = pricePerLiter;
    }

    public boolean isFullTank() {
        return isFullTank;
    }

    public void setFullTank(boolean fullTank) {
        isFullTank = fullTank;
    }

    public boolean isMissed() {
        return missed;
    }

    public void setMissed(boolean missed) {
        this.missed = missed;
    }
}
