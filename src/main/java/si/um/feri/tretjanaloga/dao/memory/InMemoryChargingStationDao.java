package si.um.feri.tretjanaloga.dao.memory;

import si.um.feri.tretjanaloga.dao.ChargingStationDao;
import si.um.feri.tretjanaloga.dao.exceptions.DuplicateResourceException;
import si.um.feri.tretjanaloga.dao.exceptions.ResourceNotFoundException;
import si.um.feri.tretjanaloga.vao.ChargingStation;
import si.um.feri.tretjanaloga.vao.ChargingStationStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryChargingStationDao implements ChargingStationDao {

    ConcurrentHashMap<Integer, ChargingStation> storage = new ConcurrentHashMap<>();

    private InMemoryChargingStationDao() {}

    private static class Holder {
        private static final InMemoryChargingStationDao INSTANCE = new InMemoryChargingStationDao();
    }

    public static InMemoryChargingStationDao getInstance() {
        return Holder.INSTANCE;
    }

    /**
     * <p> Metoda, za ustvarjanje polnilne postaje</p>
     *
     * @param chargingStation polnilna postaja
     */
    @Override
    public void createChargingStation(ChargingStation chargingStation) {
        if(storage.containsKey(chargingStation.getChargingStationID())) {
            throw new DuplicateResourceException("Charging station already exists in the storage");
        }

        storage.put(chargingStation.getChargingStationID(), chargingStation);
    }

    /**
     * <p> Metoda, za posodabljanje vrednosti v polnilni postaji </p>
     *
     * @param chargingStation polnilna postaja
     */
    @Override
    public void updateChargingStation(ChargingStation chargingStation) {
        if(!storage.containsKey(chargingStation.getChargingStationID())) {
            throw new ResourceNotFoundException("Charging station " + chargingStation.getChargingStationName() + " does not exist in the storage");
        }

        storage.put(chargingStation.getChargingStationID(), chargingStation);
    }

    /**
     *  <p> Metoda za odstranitev polnilne postaje </p>
     * 
     * @param chargingStationID ID polnilne postaje
     */
    @Override
    public void deleteChargingStation(int chargingStationID) {
        if(!storage.containsKey(chargingStationID)) {
            throw new ResourceNotFoundException("Charging station " + chargingStationID + " does not exist in the storage");
        }

        storage.remove(chargingStationID);
    }

    /**
     * <p> Metoda, za posodobitev, ko nek uporabnik zasede oz. prične uporabljati polnilno postajo</p>
     *
     * @param chargingStationID ID polnilne postaje
     */
    @Override
    public void occupyChargingStation(int chargingStationID) {
        if(!storage.containsKey(chargingStationID)) {
            throw new ResourceNotFoundException("Charging station " + chargingStationID + " does not exist in the storage");
        }

        ConcurrentHashMap<LocalDate, Integer> numberOfChargesByDate = storage.get(chargingStationID).getNumberOfChargesByDate();
        Integer numOfChargesToday = numberOfChargesByDate.get(LocalDate.now());
        if(numOfChargesToday != null) {
            numOfChargesToday++;
            numberOfChargesByDate.put(LocalDate.now(), numOfChargesToday);
        }

        storage.get(chargingStationID).setChargingStationStatuse(ChargingStationStatus.IN_USE);
    }

    /**
     * <p> Metoda, za posodobitev, ko nek uporabnik zapusti polnilno postajo</p>
     *
     * @param chargingStationID ID polnilne postaje
     */
    @Override
    public void leaveChargingStation(int chargingStationID) {
        if(!storage.containsKey(chargingStationID)) {
            throw new ResourceNotFoundException("Charging station " + chargingStationID + " does not exist in the storage");
        }

        storage.get(chargingStationID).setChargingStationStatuse(ChargingStationStatus.AVALIABLE);
    }

    /**
     *  <p> Metoda, ki vrne povprečno število polnjen glede na dneve obratovanja </p>
     *
     * @param chargingStationID ID polnilne postaje
     * @return povprečno število polnjen zaokroženo na dve decimalki
     */
    @Override
    public float getAvgCharges(int chargingStationID) {
        if(!storage.containsKey(chargingStationID)) {
            throw new ResourceNotFoundException("Charging station ID: " + chargingStationID +  " does not exist in the storage");
        }
        // ce vkljucuje polnilno postajo, potem ne more biti empty in ni skrbi, da bi prislo do deljenja z 0
        float sum = 0, count = 0;
        for(Integer numOfCharges : storage.get(chargingStationID).getNumberOfChargesByDate().values()) {
            sum += numOfCharges;
            count++;
        }

        return (float) Math.round((sum / count) * 100) / 100;
    }

    /**
     * <p> Metoda za pridobivanje polnilne postaje glede na njen ID </p>
     *
     * @param chargingStationID ID polnilne postaje
     * @return polnilna postaja
     */
    @Override
    public ChargingStation getChargingStation(int chargingStationID) {
        if(!storage.containsKey(chargingStationID)) {
            throw new ResourceNotFoundException("Charging station " + chargingStationID + " does not exist in the storage");
        }

        return storage.get(chargingStationID);
    }

    /**
     * <p> Metoda, ki vrača vse polnilne postaje kot ArrayList </p>
     *
     * @return seznam vseh polnilnih postaj
     */
    @Override
    public ArrayList<ChargingStation> getChargingStations() {
        if(storage.isEmpty()) {
            return new ArrayList<>();
        }

        return new ArrayList<>(storage.values());
    }

    /**
     * <p> Metoda za pridobivanje seznama polnilnih mest glede na ID ponudnika </p>
     *
     * @param providerID ponudnik električnih polnilnic
     * @return seznam polnilnih mest
     */
    @Override
    public ArrayList<ChargingStation> getChargingStationsByProviderId(int providerID) {
        ArrayList<ChargingStation> chargingStations = new ArrayList<>();
        for(ChargingStation cs : storage.values()) {
            if(cs.getProviderID() == providerID) {
                chargingStations.add(cs);
            }
        }

        return chargingStations;
    }
}
