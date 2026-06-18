package utils;

import com.github.javafaker.Faker;
import models.request.FuelLogCreate;

import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;

public class DataGenerator {
    private static final Faker faker = new Faker();

    private DataGenerator() {
        throw new UnsupportedOperationException("This is a utility class");
    }

    public static FuelLogCreate generateRandomFuelLog(int vehicleId) {
        FuelLogCreate payload = new FuelLogCreate();
        payload.setVehicleId(vehicleId);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String randomPastDate = sdf.format(faker.date().past(30, TimeUnit.DAYS));
        payload.setDate(randomPastDate);

        double randomOdo = faker.number().randomDouble(1, 10000, 50000);
        payload.setOdometerReading(randomOdo);

        double randomFuel = faker.number().randomDouble(1, 10, 45);
        payload.setFuelQuantity(randomFuel);

        double randomPrice = faker.number().randomDouble(2, 95, 110);
        payload.setPricePerLiter(randomPrice);

        payload.setFullTank(faker.bool().bool());
        payload.setMissed(false);

        return payload;
    }

}
