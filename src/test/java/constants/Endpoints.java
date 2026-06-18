package constants;

public final class Endpoints {
    private Endpoints() {
        throw new UnsupportedOperationException("Cannot instantiate a utility class");
    }

    // HEALTH
    public static final String HEALTH = "/api/health";

    // USERS AND AUTH
    public static final String USERS = "/api/users/";
    public static final String LOGIN = "/api/users/auth/login";

    // VEHICLES
    public static final String VEHICLES = "/api/vehicles/";
    public static final String VEHICLE_BY_ID = "/api/vehicles/{vehicle_id}";

    // FUEL LOGS
    public static final String FUEL_LOGS = "/api/vehicles/{vehicle_id}/fuel-logs/";
    public static final String FUEL_LOG_BY_ID = "/api/vehicles/{vehcile_id}/fuel-logs/{log_id}";

    // STATS
    public static final String STATS = "/api/vehicles/{vehicle_id}/stats/";
    public static final String STATS_MONTHLY = "/api/vehicles/{vehicle_id}/stats/monthly";

    // EXPENSES
    public static final String EXPENSES = "/api/vehicles/{id}/expenses/";
    public static final String EXPENSE_BY_ID = "/api/vehicles/{vehicle_id}/expenses/{exp_id}";
}
