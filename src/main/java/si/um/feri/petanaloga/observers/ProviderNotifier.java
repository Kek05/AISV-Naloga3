package si.um.feri.petanaloga.observers;

import si.um.feri.petanaloga.vao.ChargingStation;
import si.um.feri.petanaloga.vao.ChargingStationStatus;

public class ProviderNotifier implements ChargingStationObserver {
    /**
     * <p> Metoda za obveščanje ponudnika ob spremembi uporabe polnilne postaje </p>
     *
     * @param chargingStation polnilna postaja
     */
    @Override
    public void update(ChargingStation chargingStation) {
        // Zapusca polnilno postajo
        if(chargingStation.getChargingStationStatuse() == ChargingStationStatus.AVALIABLE) {
            System.out.println("Ponudnik obveščen:");
            System.out.println("Polnilnica " + chargingStation.getChargingStationName() + " pri ponudniku z ID: " + chargingStation.getProviderID() + " je sedaj prosta.");
        }

        // Pricenja z uporabo polnilne postaje
        if(chargingStation.getChargingStationStatuse() == ChargingStationStatus.IN_USE) {
            System.out.println("Ponudnik obveščen:");
            System.out.println("Polnilnica " + chargingStation.getChargingStationName() + " pri ponudniku z ID: " + chargingStation.getProviderID() + " je sedaj zasedena.");
        }
    }
}


//Ponudnik obveščen: Polnilnica Ljubljana pri ponudniku Elektro Ljubljana je zdaj prosta.