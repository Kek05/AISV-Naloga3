package si.um.feri.tretjanaloga.service;

import si.um.feri.tretjanaloga.dao.ChargingStationDao;
import si.um.feri.tretjanaloga.dao.ProviderDao;
import si.um.feri.tretjanaloga.service.validator.ChargingStationValidator;
import si.um.feri.tretjanaloga.vao.ChargingStation;

import java.util.ArrayList;

public class ChargingStationService {
    private final ChargingStationDao chargingStationDao;
    private final ProviderDao providerDao;

    public ChargingStationService(ChargingStationDao chargingStationDao, ProviderDao providerDao) {
        this.chargingStationDao = chargingStationDao;
        this.providerDao = providerDao;
    }

    public void createChargingStation(ChargingStation chargingStation) {
        ChargingStationValidator.validateChargingStation(chargingStation);
        providerDao.getProviderByID(chargingStation.getProviderID());
        chargingStationDao.createChargingStation(chargingStation);
    }

    public void updateChargingStation(ChargingStation chargingStation) {
        ChargingStationValidator.validateChargingStation(chargingStation);
        chargingStationDao.updateChargingStation(chargingStation);
    }

    public void deleteChargingStation(int chargingStationID) {
        providerDao.getProviderByID(chargingStationDao.getChargingStation(chargingStationID).getProviderID());
        chargingStationDao.deleteChargingStation(chargingStationID);
    }

    public void occupyChargingStation(int chargingStationID) {
        chargingStationDao.occupyChargingStation(chargingStationID);
    }

    public void leaveChargingStation(int chargingStationID) {
        chargingStationDao.leaveChargingStation(chargingStationID);
    }

    public float getAvgCharges(int chargingStationID) {
        return chargingStationDao.getAvgCharges(chargingStationID);
    }

    public ChargingStation getChargingStation(int chargingStationID) {
        return chargingStationDao.getChargingStation(chargingStationID);
    }

    public ArrayList<ChargingStation> getChargingStations() {
        return chargingStationDao.getChargingStations();
    }

    public ArrayList<ChargingStation> getChargingStationsByProviderId(int providerID) {
        return chargingStationDao.getChargingStationsByProviderId(providerID);
    }
}