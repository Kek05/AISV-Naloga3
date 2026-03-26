package si.um.feri.petanaloga.service;

import si.um.feri.petanaloga.dao.ChargingStationDao;
import si.um.feri.petanaloga.dao.UserDao;
import si.um.feri.petanaloga.service.chain.*;
import si.um.feri.petanaloga.vao.ChargingStation;
import si.um.feri.petanaloga.vao.ChargingStationStatus;
import si.um.feri.petanaloga.vao.User;

public class ChargingSessionService {
    private final UserDao userDao;
    private final ChargingStationDao chargingStationDao;
    private final ChargingStartHandler chargingStartChain;

    public ChargingSessionService(UserDao userDao, ChargingStationDao chargingStationDao) {
        this.userDao = userDao;
        this.chargingStationDao = chargingStationDao;

        ChargingStartHandler availability = new AvailabilityCheckHandler();
        ChargingStartHandler balance = new BalanceCheckHandler();
        ChargingStartHandler compatibility = new CompatibilityCheckHandler();

        availability.setNext(balance).setNext(compatibility);

        this.chargingStartChain = availability;
    }

    public void startCharging(int chargingStationID, int userID) {
        User user = userDao.getUser(userID);
        ChargingStation chargingStation = chargingStationDao.getChargingStation(chargingStationID);

        ChargingRequestContext context = new ChargingRequestContext(user, chargingStation);

        chargingStartChain.handle(context);

        chargingStation.occupyChargingStation(user.getEmail());
    }

    public void stopCharging(int chargingStationID) {
        ChargingStation chargingStation = chargingStationDao.getChargingStation(chargingStationID);

        if(chargingStation.getChargingStationStatuse() == ChargingStationStatus.AVALIABLE) {
            throw new IllegalArgumentException("Charging station has already been stopped");
        }

        chargingStation.leaveChargingStation();
    }

}
