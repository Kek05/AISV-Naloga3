package si.um.feri.petanaloga.app;

import si.um.feri.petanaloga.app.input.ListContentType;
import si.um.feri.petanaloga.iterators.AktivnaPolnilnicaIterator;
import si.um.feri.petanaloga.iterators.PolnilnicaPoHitrostiIterator;
import si.um.feri.petanaloga.iterators.PolnilnicaPoRegijiIterator;
import si.um.feri.petanaloga.iterators.VsePolnilnicePoAbecediIterator;
import si.um.feri.petanaloga.service.ChargingStationService;
import si.um.feri.petanaloga.service.ProviderService;
import si.um.feri.petanaloga.vao.ChargingStation;
import si.um.feri.petanaloga.vao.Contact;
import si.um.feri.petanaloga.vao.Provider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ConsolePrinter {
    public static void printHelp() {
        System.out.println("[1]      Dodaj ponudnika");
        System.out.println("[2]      Pregled ponudnikov");
        System.out.println("[3]      Pregled vseh polnilnic");
        System.out.println("[4]      Pregled polnilnic glede na ponudnika");
        System.out.println("[5]      Pregled kontaktov glede na ponudnika");
        System.out.println("[6]      Dodaj polnilnico glede na ponudnika");
        System.out.println("[7]      Dodaj kontakt za ponudnika");
        System.out.println("[8]      Pregled polnilni, ki so na voljo");
        System.out.println("[9]      Pregled polnilni glede na ponudnika in minimalno močjo");
        System.out.println("[10]     Pregled polnilni, glede na mesto");
        System.out.println("[11]     Pregled polnilni po abecednem vrstnem redu");
        System.out.println("[12]     Zasedi polnilnico");
        System.out.println("[13]     Zapusti polnilnico");
        System.out.println("[14]     Dodaj uporabnika");
        System.out.println("[help]   Prikazi pomoč");
        System.out.println("[clear]  Počisti zaslon");
        System.out.println("[exit]   Izhod");
        System.out.println();System.out.println();
    }

    public static void printPonudnike(ArrayList<Provider> providers) {
        if(providers.isEmpty()) {
            System.out.println("Ni ponudnikov!");
            return;
        }
        for(Provider provider : providers) {
            System.out.println(provider);
        }
    }

    private static void printChargingStationsByProviderHelper(int providerID, ChargingStationService chargingStationService) {
        chargingStationService.getChargingStationsByProviderId(providerID).forEach(System.out::println);
    }

    private static void printContactsByProviderHelper(Provider provider) {
        for(Contact contact : provider.getProviderContacts()) {
            System.out.println(contact);
        }
    }

    public static void pregledByProvider(ProviderService providerService, ChargingStationService chargingStationService, Scanner sc, ListContentType listContentType) {
        String providerName;
        System.out.println("Ime/naziv ponudnika (prazno za preklic):");
        boolean najden;
        while(true) {
            najden = false;
            System.out.print("Naziv ponudnika: ");
            providerName = sc.nextLine();
            if(providerName.isBlank()) {
                System.out.println("Pregled preklican");
                break;
            }

            for(Provider tmpProvider : providerService.getProviders()) {
                if(tmpProvider.getProviderName().equalsIgnoreCase(providerName)) {
                    najden = true;
                    if(listContentType.equals(ListContentType.CHARGINSTATIONS)) { ConsolePrinter.printChargingStationsByProviderHelper(tmpProvider.getProviderID(), chargingStationService);}
                    else{ ConsolePrinter.printContactsByProviderHelper(tmpProvider); }
                    break;
                }
            }

            if(!najden) { System.out.println("Ponudnik ni najden!"); }
        }
    }

    public static void printChargingStations(ArrayList<ChargingStation> chargingStations) {
        if ((chargingStations.isEmpty())) {
            System.out.println("Ni polnilnih postaj!");
        }
        else { chargingStations.forEach(System.out::println); }
    }

    public static void avaiableChargingStations(ChargingStationService chargingStationService) {
        Iterator<ChargingStation> it = new AktivnaPolnilnicaIterator(chargingStationService.getChargingStations());

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
    
    public static void printChargingStationsByProviderAndMinPower(ProviderService providerService, ChargingStationService chargingStationService, Scanner sc) {
        int minPower;
        while(true) {
            boolean valid = true;
            System.out.print("Min power:");
            minPower = sc.nextInt();
            sc.nextLine();

            if(minPower < 0) {
                System.out.println("Ne veljavni vnos! Min power mora biti ne negativno število!");
                valid = false;
            }

            if(valid) { break; }
        }

        int ponudnikID = 0;
        String providerName;
        System.out.println("Ime/naziv ponudnika (prazno za preklic):");
        boolean najden;
        while(true) {
            najden = false;
            System.out.print("Naziv ponudnika: ");
            providerName = sc.nextLine();
            if(providerName.isBlank()) {
                System.out.println("Pregled preklican");
                break;
            }

            for(Provider tmpProvider : providerService.getProviders()) {
                if(tmpProvider.getProviderName().equalsIgnoreCase(providerName)) {
                    najden = true;
                    ponudnikID  = tmpProvider.getProviderID();
                    break;
                }
            }

            if(najden) { break; }
        }

        if(najden) {
            Iterator<ChargingStation> it =  new PolnilnicaPoHitrostiIterator(chargingStationService.getChargingStations(), ponudnikID, minPower);

            while (it.hasNext()) {
                System.out.println(it.next());
            }
        }
        else { System.out.println("Ponudnik ni najden!"); }
    }

    public static void printChargingStationsByCity(ChargingStationService chargingStationService, Scanner sc) {
        String cityName;
        System.out.print("Naziv iskanega mesta: ");
        cityName = sc.nextLine();

        Iterator<ChargingStation> it = new PolnilnicaPoRegijiIterator(chargingStationService.getChargingStations(), cityName);

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    public static void printChargingStationsAlphabeticly(ChargingStationService chargingStationService) {
        Iterator<ChargingStation> it = new VsePolnilnicePoAbecediIterator(chargingStationService.getChargingStations());

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
