package za.ac.cput.ordersystem.util;

import java.util.UUID;

public class Helper {
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public static String generateId(String idPrefix) {
        return idPrefix + UUID.randomUUID();
    }
}
