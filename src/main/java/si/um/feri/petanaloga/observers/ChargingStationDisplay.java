package si.um.feri.petanaloga.observers;

import si.um.feri.petanaloga.dao.ChargingStationDao;
import si.um.feri.petanaloga.vao.ChargingStation;
import si.um.feri.petanaloga.vao.ChargingStationStatus;

import java.util.ArrayList;

public class ChargingStationDisplay implements ChargingStationObserver {

    private final ChargingStationDao chargingStationDao;

    public ChargingStationDisplay(ChargingStationDao chargingStationDao) {
        this.chargingStationDao = chargingStationDao;
    }

    private void setAvailableAndInUseArrays(ArrayList<ChargingStation> chargingStationsAvailable, ArrayList<ChargingStation> chargingStationsInUse) {
        chargingStationsInUse.clear();
        chargingStationsAvailable.clear();
        for(ChargingStation ch : chargingStationDao.getChargingStations()){
            if(ch.getChargingStationStatuse() == ChargingStationStatus.IN_USE) {
                chargingStationsInUse.add(ch);
            }
            if(ch.getChargingStationStatuse() == ChargingStationStatus.AVALIABLE) {
                chargingStationsAvailable.add(ch);
            }
        }
    }

    /**
     * <p> Metoda za obveščanje o stanju zasedenosti/prostosti polnilnic </p>
     *
     * @param chargingStation polnilna postaja
     */
    @Override
    public void update(ChargingStation chargingStation) {
        ArrayList<ChargingStation> chargingStationsAvailable = new ArrayList<>();
        ArrayList<ChargingStation> chargingStationsInUse = new ArrayList<>();
        setAvailableAndInUseArrays(chargingStationsAvailable, chargingStationsInUse);

        System.out.println("ChargingStationDisplay – Prikazuje stanje na zaslonu");
        System.out.println("[Zaslon polnilne postaje] Trenutno stanje polnilnic:");

        System.out.println("Proste polnilne postaje:");
        chargingStationsAvailable.forEach(System.out::println);

        System.out.println("Zasedene polnilne postaje:");
        chargingStationsInUse.forEach(System.out::println);
        System.out.println("\n-----------------------------------------------------------\n\n");
    }
}

/*


Na zaslonu polnilnice prikaže trenutni seznam vseh polnilnic in njihove statuse.
Izpis v terminalu:

📟  ✅ Proste polnilnice: Maribor, Celje ⛔ Zasedene polnilnice: Ljubljana
 */