package si.um.feri.tretjanaloga.dao;

import si.um.feri.tretjanaloga.vao.ChargingStation;

import java.util.ArrayList;

public interface ChargingStationDao {
    void createChargingStation(ChargingStation chargingStation);
    void updateChargingStation(ChargingStation chargingStation);
    void deleteChargingStation(int chargingStationID);
    void occupyChargingStation(int chargingStationID);
    void leaveChargingStation(int chargingStationID);
    float getAvgCharges(int chargingStationID);
    ChargingStation getChargingStation(int chargingStationID);
    ArrayList<ChargingStation> getChargingStations();
    ArrayList<ChargingStation> getChargingStationsByProviderId(int providerID);
}