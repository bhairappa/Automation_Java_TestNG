package db;

import java.util.List;
import utilities.DBUtils;
import java.util.Map;

public class EmployeeQueries {

    private static final String GET_ALL_EMPLOYEES =
        "SELECT employee_id, first_name, middle_name, last_name, nationality, marital_status, gender " +
        "FROM personal_details ORDER BY employee_id";

    public static List<Map<String,String>> getAllEmployees() {
        return DBUtils.executeQuery(GET_ALL_EMPLOYEES);
    }
}