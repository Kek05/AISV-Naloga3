package si.um.feri.tretjanaloga.app;

import si.um.feri.tretjanaloga.app.dummy.DummyInputHandler;
import si.um.feri.tretjanaloga.app.input.ConsoleObjectFactory;
import si.um.feri.tretjanaloga.app.input.ListContentType;
import si.um.feri.tretjanaloga.dao.memory.InMemoryChargingStationDao;
import si.um.feri.tretjanaloga.dao.memory.InMemoryProviderDao;
import si.um.feri.tretjanaloga.service.ChargingStationService;
import si.um.feri.tretjanaloga.service.ProviderService;
import si.um.feri.tretjanaloga.vao.*;


import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProviderService providerService = new ProviderService(InMemoryProviderDao.getInstance(), InMemoryChargingStationDao.getInstance());
        ChargingStationService chargingStationService = new ChargingStationService(InMemoryChargingStationDao.getInstance(),  InMemoryProviderDao.getInstance());

        ArrayList<Provider> dummyProviders = new ArrayList<>();
        ArrayList<ChargingStation> dummyChargingStations = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        System.out.println("\n\n=====  WARNING: nekateri exceptioni nisho handlani, zato previdno pri vnosu :)  =====\n\n");

        DummyInputHandler.handle(args, sc, dummyProviders, dummyChargingStations, providerService, chargingStationService);

        ConsolePrinter.printHelp();

        runConsoleApp(providerService,chargingStationService,  sc);

        sc.close();
        System.exit(0);
    }

    static private void runConsoleApp(ProviderService providerService, ChargingStationService chargingStationService, Scanner sc) {
        String input;
        boolean exit = false;

        while(!exit) {
            System.out.print("[Vnos]: ");
            input = sc.nextLine();
            // Mozna nadgradnja tega switcha bi lahko verjetno bila state
            switch (input.toLowerCase()) {
                case "1":
                    System.out.println("[Dodaj ponudnika]:");
                    ConsoleObjectFactory.dodajPonudnika(providerService, sc);
                    break;
                case "2":
                    System.out.println("[Pregled ponudnikov podrobno]:");
                    ConsolePrinter.printPonudnike(providerService.getProviders());
                    break;
                case "3":
                    System.out.println("[Pregled vseh polnilnic]:");
                    ConsolePrinter.printChargingStations(chargingStationService.getChargingStations());
                    break;
                case "4":
                    System.out.println("[Pregled polnilnic glede na ponudnika]:");
                    ConsolePrinter.pregledByProvider(providerService, chargingStationService, sc, ListContentType.CHARGINSTATIONS);
                    break;
                case "5":
                    System.out.println("[Pregled kontakt za ponudnika]:");
                    ConsolePrinter.pregledByProvider(providerService, chargingStationService, sc, ListContentType.CONTACT);
                    break;
                case "6":
                    System.out.println("[Dodaj polnilnico za ponudnika]:");
                    ConsoleObjectFactory.dodajKontaktPolnilnicoZaPonudnika(providerService, chargingStationService, sc, ListContentType.CHARGINSTATIONS);
                    break;
                case "7":
                    System.out.println("[Dodaj kontakt za ponudnika]:");
                    ConsoleObjectFactory.dodajKontaktPolnilnicoZaPonudnika(providerService, chargingStationService,  sc, ListContentType.CONTACT);
                    break;
                case "8":
                    System.out.println("[Pregled polnilni, ki so na voljo]:");
                    ConsolePrinter.avaiableChargingStations(chargingStationService);
                    break;
                case "9":
                    System.out.println("[Pregled polnilni glede na ponudnika in minimalno močjo]:");
                    ConsolePrinter.printChargingStationsByProviderAndMinPower(providerService, chargingStationService, sc);
                    break;
                case "10":
                    System.out.println("[Pregled polnilni, glede na mesto]:");
                    ConsolePrinter.printChargingStationsByCity(chargingStationService, sc);
                    break;
                case "11":
                    System.out.println("[Pregled polnilni po abecednem vrstnem redu]:");
                    ConsolePrinter.printChargingStationsAlphabeticly(chargingStationService);
                    break;
                case "h":
                case "help":
                    ConsolePrinter.printHelp();
                    break;
                case "cls":
                case "clear":
                    for(int i = 0; i < 100; i++) { System.out.println(); }// To je grda resitev, kjer spodnji del ne deluje
                    System.out.print("\033[H\033[2J");// To sem na spletu naso in za moj terminal to deluje
                    System.out.flush();
                    break;
                case "bye":
                case "quit":
                case "exit":
                    exit = true;
                    break;
                default:
                    System.out.println("Neveljavna zahteva");
            }
        }
    }
}