package it.ICasiDUso.mechanical.helper;

public class LicensePlateValidator {

    public static void isValidLicensePlateCar(String input) {
        if (!input.matches("^[A-Z]{2}[0-9]{3}[A-Z]{2}$"))
            throw new IllegalArgumentException("license plate pattern not valid");
    }

    public static void isValidLicensePlateMotorcycle(String input) {
        if (!input.matches("([A-Z]{2}[0-9]{3}[A-Z]{2})|([A-Z]{2}[0-9]{5})"))
            throw new IllegalArgumentException("license plate pattern not valid");
    }
}
