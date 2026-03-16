package si.um.feri.tretjanaloga.service.validator;

import si.um.feri.tretjanaloga.vao.ChargingStation;

import java.time.YearMonth;

public class ChargingStationValidator {
    public static void validateChargingStation(ChargingStation chargingStation) {
        if (chargingStation == null) {
            throw new IllegalArgumentException("ChargingStation cannot be null");
        }
        if (chargingStation.getNumberOfCharges() < 0) {
            throw new IllegalArgumentException("ChargingStation's numberOfCharges cannot be negative");
        }
        if (chargingStation.getChargingStationLocation() == null) {
            throw new IllegalArgumentException("ChargingStation's chargingStationLocation cannot be null");
        }
        if (chargingStation.getFoundingYear().isBefore(YearMonth.of(2000, 1))) {
            throw new IllegalArgumentException("ChargingStation's foundingYear cannot be before 2000");
        }
        if (chargingStation.getFoundingYear().isAfter(YearMonth.now().plusYears(20))) {
            throw new IllegalArgumentException("ChargingStation's foundingYear cannot be saved +20 years in the future");
        }
        if (chargingStation.getChargingStationName() == null) {
            throw new IllegalArgumentException("ChargingStation's chargingStationName cannot be null");
        }
        if (chargingStation.getLastRenovatedAt().isBefore(chargingStation.getFoundingYear())) {
            throw new IllegalArgumentException("ChargingStation's  lastRenovatedAt cannot be before foundingYear");
        }
        if (chargingStation.getLastRenovatedAt().isAfter(YearMonth.now().plusYears(20))) {
            throw new IllegalArgumentException("ChargingStation's lastRenovatedAt cannot be saved +20 years in the future");
        }
        if(chargingStation.getMaxPower() < 0.d) {
            throw new IllegalArgumentException("ChargingStation's maxPower cannot be negative");
        }
        if(chargingStation.getNumberOfChargesByDate() == null) {
            throw new IllegalArgumentException("ChargingStation's numberOfChargesByDate cannot be null");
        }
    }
}
