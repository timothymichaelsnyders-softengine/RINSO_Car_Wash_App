package com.example.rinso;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;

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

    /**
     * A method to check if an application is installed the users device
     * @param ctx - this method will mainly be used in Activities so use the Context of the activity to access the packageManager.
     * @param packageName - package name of the application
     * @return true if installed, false if not.
     */
    public static boolean isAppInstalled(Context ctx, String packageName) {
        PackageManager pkg = ctx.getPackageManager();
        boolean is_installed = true;

        try {
            pkg.getPackageInfo(packageName, PackageManager.GET_ACTIVITIES);
            is_installed = true;
        } catch(PackageManager.NameNotFoundException e) {
            is_installed = false;
            e.printStackTrace();
            Log.e("APPLICATION NOT INSTALLED", "Application, " + packageName + ", is not installed!");
        }

        return is_installed;
    }

    /**
     * A method that will check if the number starts with '+27' or '0'.
     * This will be used when sending Whatsapp messages - required format = '+27'
     * @param number
     */
    public static String editMobileNumber(String number) {
        String modifiedString = "";
        if( number.startsWith("0") ) {
            // change to the correct format:
            String originalString = number;
            String newFirstChar = "+27"; // The new first character(s)

            if (originalString != null) {
                // Get the rest of the string
                String restOfString = originalString.substring(1);
                // Concatenate the new first character with the rest of the string
                modifiedString = newFirstChar + restOfString;
            }
        }
        return modifiedString;
    }

}
