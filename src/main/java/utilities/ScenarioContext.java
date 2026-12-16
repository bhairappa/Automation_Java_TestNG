package utilities;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ScenarioContext {

    // Stores per-thread runtime data safely across parallel executions
    private static final ConcurrentHashMap<Long, Map<String, Object>> THREAD_DATA = new ConcurrentHashMap<>();

    // Global registry of created Employee IDs across all threads (useful for cleanup or uniqueness checks)
    private static final ConcurrentHashMap<String, String> CREATED_EMPLOYEES = new ConcurrentHashMap<>();

    public static void set(String key, Object value) {
        long threadId = Thread.currentThread().getId();
        THREAD_DATA.computeIfAbsent(threadId, id -> new ConcurrentHashMap<>()).put(key, value);
    }

    @SuppressWarnings("unchecked")
    public static <T> T get(String key, Class<T> type) {
        Map<String, Object> map = THREAD_DATA.get(Thread.currentThread().getId());
        return (map != null) ? (T) map.get(key) : null;
    }

    public static void clearCurrentThread() {
        THREAD_DATA.remove(Thread.currentThread().getId());
    }

    // Track created employees across all parallel threads
    public static void registerCreatedEmployee(String employeeId, String fullName) {
        CREATED_EMPLOYEES.put(employeeId, fullName);
    }

    public static boolean isEmployeeIdInUse(String employeeId) {
        return CREATED_EMPLOYEES.containsKey(employeeId);
    }

    public static Collection<String> getAllCreatedEmployeeIds() {
        return CREATED_EMPLOYEES.keySet();
    }
}