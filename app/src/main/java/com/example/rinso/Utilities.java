package com.example.rinso;

import android.os.Build;

import java.security.MessageDigest;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A class to provide static methods across the project
 */
public class Utilities {

    private static final String SA_PHONE_REGEX = "^(?:\\+27|0)[6-8][0-9]{8}$";

    /**
     * Hash function for passwords - used in registration
     * @param password
     * @return hashed password
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] hash = md.digest(password.getBytes());
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                return Base64.getEncoder().encodeToString(hash);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Check if the registered number is a valid SA mobile number
     * @param phoneNumber
     * @return true if yes, false if no
     */
    public static boolean isValidSouthAfricanPhoneNumber(String phoneNumber) {
        Pattern pattern = Pattern.compile(SA_PHONE_REGEX);
        Matcher matcher = pattern.matcher(phoneNumber);
        return matcher.matches();
    }

}
