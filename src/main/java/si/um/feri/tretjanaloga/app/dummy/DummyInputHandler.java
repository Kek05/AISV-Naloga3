package si.um.feri.tretjanaloga.app.dummy;

import si.um.feri.tretjanaloga.app.input.ConsoleInputHelper;
import si.um.feri.tretjanaloga.dao.exceptions.DuplicateResourceException;
import si.um.feri.tretjanaloga.service.ChargingStationService;
import si.um.feri.tretjanaloga.service.ProviderService;
import si.um.feri.tretjanaloga.vao.ChargingStation;
import si.um.feri.tretjanaloga.vao.Provider;

import java.util.ArrayList;
import java.util.Scanner;

public class DummyInputHandler {
    private static void handleArgs(String[] args, ProviderService providerService, ArrayList<Provider> dummyProviders, ArrayList<ChargingStation> dummyChargingStations) {
        int numberOfDummyProviders, numberOfDummyChargingStations;
        if (args.length == 3) {
            numberOfDummyProviders = Integer.parseInt(args[1]);
            numberOfDummyChargingStations = Integer.parseInt(args[2]);

            dummyProviders.addAll(DataGenerator.getDummyProviders(numberOfDummyProviders));
            dummyChargingStations.addAll(DataGenerator.getDummyChargingStations(numberOfDummyChargingStations, numberOfDummyProviders));

            for(Provider provider : dummyProviders) {
                try {
                    providerService.createProvider(provider);
                } catch (DuplicateResourceException | IllegalArgumentException e) {
                    System.err.println("Napaka med dummy ponudniki: " + e.getMessage());
                }
            }
        }
    }

    public static void handle(String[] args, Scanner sc, ArrayList<Provider> dummyProviders, ArrayList<ChargingStation> dummyChargingStations, ProviderService providerService, ChargingStationService chargingStationService) {
        int numberOfDummyProviders, numberOfDummyChargingStations;

        handleArgs(args, providerService, dummyProviders, dummyChargingStations);

        if(!dummyProviders.isEmpty()) return;

        System.out.print("Ali želiš dummy ponudnike (y/n): ");
        String input = sc.nextLine();
        if(ConsoleInputHelper.getUserResponseTrueFalse(input)) {
            do {
                System.out.print("Število dummy ponudnikov: ");
                numberOfDummyProviders = sc.nextInt();
                sc.nextLine();//emm, pac, ker mora pojesti ekstra vrstico zaradi nextInt
            }while(numberOfDummyProviders < 0);

            try{
                dummyProviders.addAll(DataGenerator.getDummyProviders(numberOfDummyProviders));
            } catch (RuntimeException e) {
                System.err.println("Napaka pri generiranju dummy ponudnikov: " + e.getMessage());
            }

            for(Provider provider : dummyProviders) {
                try {
                    providerService.createProvider(provider);
                } catch (DuplicateResourceException | IllegalArgumentException e) {
                    System.err.println("Napaka med dummy ponudniki: " + e.getMessage());
                }
            }

            System.out.print("Ali želiš dummy polnilne postaje za naključne ponudnike (y/n): ");
            input = sc.nextLine();
            if(ConsoleInputHelper.getUserResponseTrueFalse(input)) {
                System.out.print("Število dummy polnilnih postaj: ");
                do {
                    numberOfDummyChargingStations = sc.nextInt();
                    sc.nextLine();//emm, pac, ker mora pojesti ekstra vrstico zaradi nextInt
                } while(numberOfDummyChargingStations < 0);

                try {
                    dummyChargingStations.addAll(DataGenerator.getDummyChargingStations(numberOfDummyChargingStations, numberOfDummyProviders));
                } catch (RuntimeException e) {
                    System.err.println("Napaka pri generiranju dummy polnilnih postaj: " + e.getMessage());
                }

                for(ChargingStation chargingStation : dummyChargingStations) {
                    try {
                        chargingStationService.createChargingStation(chargingStation);
                    }
                    catch (DuplicateResourceException | IllegalArgumentException e) {
                        System.err.println("Napaka med dummy polnilnimi postajami: " + e.getMessage());
                    }
                }
            }
        }
    }
}
