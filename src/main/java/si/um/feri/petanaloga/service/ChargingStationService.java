package si.um.feri.petanaloga.service;

import si.um.feri.petanaloga.dao.ChargingStationDao;
import si.um.feri.petanaloga.dao.ProviderDao;
import si.um.feri.petanaloga.service.validator.ChargingStationValidator;
import si.um.feri.petanaloga.vao.ChargingStation;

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

    public float getAvgCharges(int chargingStationID) {
        return chargingStationDao.getAvgCharges(chargingStationID);
    }

    public ChargingStation getChargingStation(int chargingStationID) {
        return chargingStationDao.getChargingStation(chargingStationID);
    }

    public void occupyChargingStation(int chargingStationID, String email) {
        chargingStationDao.getChargingStation(chargingStationID).occupyChargingStation(email);
    }

    public void leaveChargingStation(int chargingStationID) {
        chargingStationDao.getChargingStation(chargingStationID).leaveChargingStation();
    }

    public ArrayList<ChargingStation> getChargingStations() {
        return chargingStationDao.getChargingStations();
    }

    public ArrayList<ChargingStation> getChargingStationsByProviderId(int providerID) {
        return chargingStationDao.getChargingStationsByProviderId(providerID);
    }
}