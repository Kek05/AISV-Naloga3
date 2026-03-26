package  si.um.feri.petanaloga.vao;

import lombok.Getter;
import lombok.Setter;
import si.um.feri.petanaloga.observers.ChargingStationObserver;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

public class ChargingStation {
    @Getter private static int nextChargingStationId = 0;
    @Getter private final int chargingStationID;                                          // ID polnilne postaje
    @Getter @Setter private int providerID;                                               // ID ponudnika te polnilnice (predpostavljam, da si vec ponudnikov ne more deliti ene polnilne postaje)
    @Getter @Setter private String chargingStationName;                                   // naziv polnilnice
    @Getter @Setter private Location chargingStationLocation;                             // lokacija polnilnice
    @Getter @Setter private int numberOfCharges;                                          // koliko vozil je bilo napolnjenih s tole polnilnico
    @Getter @Setter private ConcurrentHashMap<LocalDate, Integer> numberOfChargesByDate;  // LocalDate je v formatu YYYY-MM-DD, shranjuje pa se stevilo polnjen glede na datum
    @Getter @Setter private YearMonth foundingYear;                                       // leto ustanovitve postaje  ISO-8601  YYYY-MM
    @Getter @Setter private YearMonth lastRenovatedAt;                                    // leto obnovitve postaje    ISO-8601  YYYY-MM
    @Getter @Setter private ChargingStationStatus chargingStationStatuse;                 // status polnilnice ali je v uporabi, na voljo, ne delujoca, ...
    @Getter @Setter private double maxPower;                                              // najvišja polnilna moč polnilnice podana v W
    @Getter @Setter private String currentUserEmail;                                      // trenuten email uporabnika, ki uporablja polnilnico
    @Getter @Setter private ArrayList<CarType> supportedCarTypes;                         // seznam podprtih tipov adapterjev za polnilnico
    @Getter @Setter private float pricePerWatt;                                           // cena na Watt

    private ArrayList<ChargingStationObserver> chargingStationObservers = new ArrayList<>();

    public ChargingStation(int providerID, String chargingStationName, Location chargingStationLocation) {
        chargingStationID = ++nextChargingStationId;
        this.providerID = providerID;
        this.chargingStationName = chargingStationName;
        this.chargingStationLocation = chargingStationLocation;
        this.numberOfCharges = 0;
        this.numberOfChargesByDate = new ConcurrentHashMap<>();
        this.numberOfChargesByDate.put(LocalDate.now(), 0);
        this.foundingYear = YearMonth.now();
        this.lastRenovatedAt = YearMonth.now();
        this.chargingStationStatuse = ChargingStationStatus.AVALIABLE;
        this.maxPower = 35 * 1000;                          // recimo, da so vse naše polnilnice v osnovi 35kw
        this.currentUserEmail = null;
        this.supportedCarTypes = new ArrayList<>();         // to je samo testno, da ne rabim implementirati posebej za dodajanj tipa polnilnic bo sedaj samo zaenkrat narejeno tako da ne podpira CHADEMO, ki je tako ali tako legacy
        this.supportedCarTypes.add(CarType.TYPE2);
        this.supportedCarTypes.add(CarType.CCS2);
        this.pricePerWatt = 0.62f / 1000;                   // cena v € na watt (nekje med DC in HPC ceno), prav tako namenjeno samo testiranju, ker se trenutno ne bom implemntiral mozne implementacije za nastavljanje cene
    }

    public ChargingStation(int providerID, String chargingStationName, Location chargingStationLocation, int numberOfCharges) {
        this(providerID, chargingStationName, chargingStationLocation);
        this.numberOfCharges = numberOfCharges;
    }

    public ChargingStation(int providerID, String chargingStationName, Location chargingStationLocation, int numberOfChargers, YearMonth foundingYear) {
        this(providerID, chargingStationName, chargingStationLocation, numberOfChargers);
        this.foundingYear = foundingYear;
    }

    public ChargingStation(int providerID, String chargingStationName, Location chargingStationLocation, int numberOfChargers, YearMonth foundingYear, YearMonth lastRenovatedAt) {
        this(providerID, chargingStationName, chargingStationLocation, numberOfChargers,  foundingYear);
        this.lastRenovatedAt = lastRenovatedAt;
    }

    public ChargingStation(int providerID, String chargingStationName, Location chargingStationLocation, int numberOfChargers, YearMonth foundingYear, YearMonth lastRenovatedAt, ChargingStationStatus chargingStationStatuse) {
        this(providerID, chargingStationName, chargingStationLocation, numberOfChargers,  foundingYear, lastRenovatedAt);
        this.chargingStationStatuse = chargingStationStatuse;
    }

    public ChargingStation(int providerID, String chargingStationName, Location chargingStationLocation, double maxPower) {
        this(providerID, chargingStationName, chargingStationLocation);
        this.maxPower = maxPower;
    }

    public ChargingStation(int providerID, String chargingStationName, Location chargingStationLocation, double maxPower, YearMonth foundingYear) {
        this(providerID, chargingStationName, chargingStationLocation, maxPower);
        this.foundingYear = foundingYear;
    }

    public ChargingStation(int providerID, String chargingStationName, Location chargingStationLocation, double maxPower, YearMonth foundingYear, YearMonth lastRenovatedAt, ChargingStationStatus chargingStationStatuse) {
        this(providerID, chargingStationName, chargingStationLocation, maxPower,  foundingYear);
        this.lastRenovatedAt = lastRenovatedAt;
        this.chargingStationStatuse = chargingStationStatuse;
    }

    public void addObserver(ChargingStationObserver observer) {
        chargingStationObservers.add(observer);
    }

    public void removeObserver(ChargingStationObserver observer) {
        chargingStationObservers.remove(observer);
    }

    private void notifyObservers() {
        for(ChargingStationObserver observer : chargingStationObservers) {
            observer.update(this);
        }
    }

    public void occupyChargingStation(String email) {
        if(this.currentUserEmail != null || this.chargingStationStatuse.equals(ChargingStationStatus.IN_USE)) {
            throw new IllegalStateException("Polnilna postaja je že v uporabi");
        }

        this.currentUserEmail = email;
        this.chargingStationStatuse = ChargingStationStatus.IN_USE;
        notifyObservers();
    }

    public void leaveChargingStation() {
        if(this.currentUserEmail == null || !this.chargingStationStatuse.equals(ChargingStationStatus.IN_USE)) {
            throw new IllegalStateException("Polnilna postaja ni bila v uporabi in je nobeden ne more zapustiti");
        }

        this.chargingStationStatuse = ChargingStationStatus.AVALIABLE;
        notifyObservers();
        this.currentUserEmail = null;
    }

    @Override
    public String toString() {
        String maxPowerString = (maxPower == 0) ? "Unknown" : ((Double) maxPower).toString();
        return
                "\n\tCharging station provider's ID: " + providerID +
                "\n\tCharging station name:           " + chargingStationName +
                "\n\tLocation:                        " + chargingStationLocation +
                "\n\tNumber of charging cycles:       " + numberOfCharges +
                "\n\tSince:                           " + foundingYear.toString() +
                "\n\tLast renovated at:               " + lastRenovatedAt.toString() +
                "\n\tStatus:                          " + chargingStationStatuse.toString() +
                "\n\tMax Power:                       " +  maxPowerString;
    }
}