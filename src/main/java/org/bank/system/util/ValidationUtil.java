package org.bank.system.util;

public class ValidationUtil {

    public static boolean validateNumber(Number number) {
        if (number == null) {
            return false;
        }

        return number.doubleValue() < 0;
    }

}
