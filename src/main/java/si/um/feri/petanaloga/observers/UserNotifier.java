package si.um.feri.petanaloga.observers;

import si.um.feri.petanaloga.vao.ChargingStation;
import si.um.feri.petanaloga.vao.ChargingStationStatus;

public class UserNotifier implements ChargingStationObserver{
    /**
     * <p> Metoda za obveščanje uporabnika ob spremembi </p>
     *
     * @param chargingStation polnilna postaja
     */
    @Override
    public void update(ChargingStation chargingStation) {
        String email = chargingStation.getCurrentUserEmail();

        if(email == null) { return; }

        // Zapusca polnilno postajo
        if(chargingStation.getChargingStationStatuse() == ChargingStationStatus.AVALIABLE) {
            //noreply@chargingstations.com bi naj bil email od te storitve/platforme ne od ponudnika
            System.out.println("[EMAIL] Od: noreply@chargingstations.com Za: " + chargingStation.getCurrentUserEmail());
            System.out.println("Zadeva: Polnjenje končano!");
            System.out.println("Pozdravljeni, vaše polnjenje na polnilnici " + chargingStation.getChargingStationName() + " je končano. ");
            System.out.println("Lep pozdrav.\n");
        }

        // Pricenja z uporabo polnilne postaje
        if(chargingStation.getChargingStationStatuse() == ChargingStationStatus.IN_USE) {
            //noreply@chargingstations.com bi naj bil email od te storitve/platforme ne od ponudnika
            System.out.println("[EMAIL] Od: noreply@chargingstations.com Za: " + chargingStation.getCurrentUserEmail());
            System.out.println("Zadeva: Polnjenje se je začelo!");
            System.out.print("Pozdravljeni, vaše polnjenje na polnilnici " + chargingStation.getChargingStationName() + " se je uspešno začelo. ");
            System.out.println("Max moč polnjenja: " + chargingStation.getMaxPower() + "W Lep pozdrav.\n");
        }
    }
}