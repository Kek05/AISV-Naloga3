package si.um.feri.petanaloga.dao;

import si.um.feri.petanaloga.vao.ChargingStation;

import java.util.ArrayList;

public interface ChargingStationDao {
    void createChargingStation(ChargingStation chargingStation);
    void updateChargingStation(ChargingStation chargingStation);
    void deleteChargingStation(int chargingStationID);
    float getAvgCharges(int chargingStationID);
    ChargingStation getChargingStation(int chargingStationID);
    ArrayList<ChargingStation> getChargingStations();
    ArrayList<ChargingStation> getChargingStationsByProviderId(int providerID);
}