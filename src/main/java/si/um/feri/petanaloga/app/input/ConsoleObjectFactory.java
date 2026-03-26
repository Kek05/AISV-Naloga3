package si.um.feri.petanaloga.app.input;

import si.um.feri.petanaloga.dao.exceptions.ResourceNotFoundException;
import si.um.feri.petanaloga.observers.ChargingStationDisplay;
import si.um.feri.petanaloga.observers.ProviderNotifier;
import si.um.feri.petanaloga.observers.UserNotifier;
import si.um.feri.petanaloga.service.ChargingSessionService;
import si.um.feri.petanaloga.service.ChargingStationService;
import si.um.feri.petanaloga.service.ProviderService;
import si.um.feri.petanaloga.service.UserService;
import si.um.feri.petanaloga.vao.*;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleObjectFactory {
    public static void dodajKontaktPolnilnicoZaPonudnika(ProviderService providerService, ChargingStationService chargingStationService, Scanner sc, ListContentType listContentType, UserNotifier userNotifier, ProviderNotifier providerNotifier, ChargingStationDisplay chargingStationDisplay) {
        Contact contact;
        ChargingStation chargingStation;
        String providerName;
        System.out.println("Ime/naziv ponudnika (prazno za preklic):");
        boolean najden = false;
        while(true) {
            System.out.print("Naziv ponudnika: ");
            providerName = sc.nextLine();
            if (providerName.isBlank()) {
                System.out.println("Dodajanje preklicano");
                break;
            }

            for (Provider tmpProvider : providerService.getProviders()) {
                if (tmpProvider.getProviderName().equalsIgnoreCase(providerName)) {
                    najden = true;
                    if(listContentType.equals(ListContentType.CONTACT)) {
                        contact = ConsoleObjectFactory.createContact(sc);
                        providerService.addContact(tmpProvider.getProviderID(), contact);
                    }
                    else{
                        chargingStation = ConsoleObjectFactory.createChargingStation(tmpProvider.getProviderID(), sc);

                        chargingStation.addObserver(userNotifier);
                        chargingStation.addObserver(providerNotifier);
                        chargingStation.addObserver(chargingStationDisplay);

                        chargingStationService.createChargingStation(chargingStation);
                    }

                    break;
                }
            }
            if (!najden) { System.out.println("Ponudnik ni najden!"); }
        }
    }

    public static void dodajPonudnika(ProviderService providerService, Scanner sc) {
        String providerName, registrationNumber, legalForm, foundingYear, statusString;
        System.out.print("Naziv ponudnika: ");
        providerName = sc.nextLine();
        System.out.print("\nRegistracijska številka ponudnika: ");
        registrationNumber = sc.nextLine();

        boolean validFormTypeInout;
        do {
            System.out.print("\nLegal form: ");
            for (LegalFormType legalFormType : LegalFormType.values()) {
                System.out.print("\n\t" + legalFormType.toString());
            }
            System.out.print("\nTip podjetja:");
            // tu bi lahko nredil da se izpisejo vsi tipi podjetji
            legalForm = sc.nextLine();
            validFormTypeInout = ConsoleInputHelper.legalFormInputValid(legalForm);
            if(!validFormTypeInout) {
                System.out.println("\nNeveljaven vnos!");
            }
        } while(!validFormTypeInout);

        System.out.print("\nFounding year (YYYY-MM): ");
        foundingYear = sc.nextLine();

        boolean inputStatusValid;
        do {
            System.out.print("\nStatus (Obratuje/Ne obratuje): ");
            statusString = sc.nextLine();
            String response = ConsoleInputHelper.statusProviderInputvalid(statusString);
            inputStatusValid = response.equalsIgnoreCase("true") || response.equalsIgnoreCase("false");
            if(!inputStatusValid) {
                System.out.println("\nNeveljaven vnos!");
            }
        } while(!inputStatusValid);

        int numberOfContacts;
        System.out.print("Število kontaktov za to podjetje: ");
        numberOfContacts = sc.nextInt();
        sc.nextLine();//popapa prazno vrstico
        ArrayList<Contact> contacts = new ArrayList<>();
        for(int i = 0; i < numberOfContacts; i++) {
            System.out.println("\nKontakt #" + (i+1) + ":");
            Contact tmpContact = ConsoleObjectFactory.createContact(sc);
            contacts.add(tmpContact);
        }

        LegalFormType legalFormType = ConsoleInputHelper.legalFormTypeFormStringToEnum(legalForm);
        Provider createdProvider = new Provider(providerName, registrationNumber, legalFormType, statusString.equals("true"), contacts, YearMonth.parse(foundingYear));
        providerService.createProvider(createdProvider);

        int numberOfChargingStationsForProvider;
        System.out.print("\nŠtevilo polnilnic ponudnika: ");
        numberOfChargingStationsForProvider = sc.nextInt();
        sc.nextLine();
        if(numberOfChargingStationsForProvider > 0) {
            for(int i = 0; i < numberOfChargingStationsForProvider; i++) {
                System.out.println("\nPolnilna postaja #" + (i+1) + ":");
                ConsoleObjectFactory.createChargingStation(createdProvider.getProviderID(), sc);
            }
        }
    }

    public static ChargingStation createChargingStation(int providerID, Scanner sc) {
        System.out.println("  Dodaj polnilno postajo");
        System.out.println("--------------------------");

        System.out.print("Naziv polnilne postaje: ");
        String name = sc.nextLine();

        System.out.println("\nLokacija");
        System.out.println("--------");

        Location location = ConsoleObjectFactory.createLocation(sc);

        System.out.print("\nNajvečja moč v Watt-ih (ENTER če neznano): ");
        String powerInput = sc.nextLine();

        double maxPower = 0;
        if(!powerInput.isBlank()) {
            maxPower = Double.parseDouble(powerInput);
        }

        System.out.print("Leto ustanovitve (YYYY-MM) [ENTER = trenutno]: ");
        String foundingInput = sc.nextLine();

        YearMonth foundingYear = foundingInput.isBlank() ? YearMonth.now() : YearMonth.parse(foundingInput);

        System.out.print("Zadnja prenova (YYYY-MM) [ENTER = isto kot ustanovitev]: ");
        String renovatedInput = sc.nextLine();

        YearMonth renovatedYear = renovatedInput.isBlank() ? foundingYear : YearMonth.parse(renovatedInput);

        System.out.println("\nStatus postaje:");

        ChargingStationStatus[] statuses = ChargingStationStatus.values();

        for(int i = 0; i < statuses.length; i++) {
            System.out.println((i+1) + " - " + statuses[i]);
        }

        System.out.print("Izberi status [1]: ");
        String statusInput = sc.nextLine();

        int statusIndex = statusInput.isBlank() ? 1 : Integer.parseInt(statusInput);
        ChargingStationStatus status = statuses[statusIndex-1];

        return new ChargingStation(providerID, name, location, maxPower, foundingYear, renovatedYear, status);
    }

    public static Location createLocation(Scanner sc) {
        System.out.print("\tDržava: ");
        String country = sc.nextLine();

        System.out.print("\tMesto: ");
        String city = sc.nextLine();

        System.out.print("\tPoštna številka: ");
        String postalCode = sc.nextLine();

        System.out.print("\tUlica: ");
        String street = sc.nextLine();

        System.out.print("\tHišna številka: ");
        String houseNumber = sc.nextLine();

        System.out.println("\tTip lokacije:");

        LocationType[] types = LocationType.values();
        for(int i = 0; i < types.length; i++) {
            System.out.println("\t\t" + (i+1) + " - " + types[i]);
        }

        System.out.print("\tIzberi tip: ");
        int izbranTip = sc.nextInt();
        sc.nextLine();//popapa...
        LocationType type = types[izbranTip - 1];

        System.out.print("\n\tDodaj GPS koordinate? (y/n): ");
        String addGps = sc.nextLine();

        if(ConsoleInputHelper.getUserResponseTrueFalse(addGps)) {
            System.out.print("\tLatitude: ");
            float lat = Float.parseFloat(sc.nextLine());

            System.out.print("\tLongitude: ");
            float lon = Float.parseFloat(sc.nextLine());

            return new Location(country, city, postalCode, street, houseNumber, type, lat, lon);
        }
        return new Location(country, city, postalCode, street, houseNumber, type);
    }

    public static Contact createContact(Scanner sc) {
        String email;
        boolean inputEmailValid;
        do {
            System.out.print("Email: ");
            email = sc.nextLine();
            inputEmailValid = isValidEmailAddress(email);
            if(!inputEmailValid) {
                System.out.println("Neveljavni email!");
            }
        }while(!inputEmailValid);
        System.out.print("Fax (pusti prazno ce ga nima): ");
        String fax = sc.nextLine();

        ArrayList<String> phoneNumbers = new ArrayList<>();
        String tmpPhoneNumber;
        int counterPhoneNumber = 1;
        System.out.println("  Dodaj telefonske številke (ENTER za konec)");
        System.out.println("----------------------------------------------");
        while (true) {
            System.out.print("Telefonska #" + counterPhoneNumber + ": ");
            tmpPhoneNumber = sc.nextLine().trim();

            if (tmpPhoneNumber.isBlank()) {
                System.out.println("Konec z vnosom telefonski");
                break;
            }

            if (phoneNumbers.contains(tmpPhoneNumber)) {
                System.out.println("Telefonska številka že obstaja!");
                continue;
            }

            phoneNumbers.add(tmpPhoneNumber);
            System.out.println("Dodana");

            counterPhoneNumber++;
        }

        ArrayList<Location> lokacije = new ArrayList<>();
        Location tmpLocation;
        int locationCounter = 1;
        String addMore;
        do {
            System.out.println("\nDodaj novo lokacijo");
            System.out.println("-------------------");

            System.out.println("Lokacije #" + locationCounter + ": ");

            tmpLocation = ConsoleObjectFactory.createLocation(sc);

            lokacije.add(tmpLocation);
            System.out.println("\nLokacija dodana.");
            System.out.println("------------------");
            System.out.println("Dodaj naslednjo lokacijo (y/n)");
            addMore = sc.nextLine();
        } while (ConsoleInputHelper.getUserResponseTrueFalse(addMore));
        if(fax.isBlank()) { return new Contact(email, phoneNumbers, lokacije); }
        return new Contact(fax, email, phoneNumbers, lokacije);
    }

    // Source - https://stackoverflow.com/a/16058059
    // Posted by Pujan, modified by community. See post 'Timeline' for change history
    // Retrieved 2026-03-04, License - CC BY-SA 3.0
    // Spremenjen iz public na private static, namenjen offline osnovnem validiranju
    private static boolean isValidEmailAddress(String email) {
        String ePattern = "^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(ePattern);
        java.util.regex.Matcher m = p.matcher(email);
        return m.matches();
    }

    public static void zasediPolnilnico(ChargingStationService chargingStationService, UserService userService, ChargingSessionService chargingSessionService, Scanner sc) {
        int idPolnilnice = getIdPolnilniceByUser(chargingStationService, sc);
        if(idPolnilnice < 1) {
            return;
        }

        int idUser;
        String email;
        while (true) {
            System.out.print("Vnesi email uporabnika: ");
            email = sc.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("Email ne sme biti prazen.");
                continue;
            }

            try {
                idUser = userService.getUserByEmail(email).getId();
                break;
            } catch (Exception ex) {
                System.out.println("Uporabnik s tem emailom ne obstaja.");
            }
        }

        chargingSessionService.startCharging(idPolnilnice, idUser);
    }

    public static void sprostiPolnilnico(ChargingStationService chargingStationService, ChargingSessionService chargingSessionService, Scanner sc) {
        int idPolnilnice = getIdPolnilniceByUser(chargingStationService, sc);
        if(idPolnilnice < 1) {
            return;
        }
        chargingSessionService.stopCharging(idPolnilnice);
    }
    // ime te metode je bilo takrat misljeno kot da pridobi s strani uporabnika kot tistega ki ta sistem uporablja zato user
    private static int getIdPolnilniceByUser(ChargingStationService chargingStationService, Scanner sc) {
        int idPolnilnice = 1;
        String naziv;
        boolean validNaziv = false;
        while(!validNaziv) {
            System.out.print("Vnesi naziv polnilne postaje (prazno za preklic): ");
            naziv = sc.nextLine();
            if(naziv.isBlank()) {
                idPolnilnice = -1;
                break;
            }
            for (ChargingStation ch : chargingStationService.getChargingStations()) {
                if (ch.getChargingStationName().equals(naziv)) {
                    idPolnilnice = ch.getChargingStationID();
                    validNaziv = true;
                    break;
                }
            }

            if(!validNaziv) {
                System.out.println("Naziv polnilne postaje ne obstaja!");
            }
        }
        return idPolnilnice;
    }

    public static void dodajUporabnika(UserService userService, Scanner sc) {
        String ime, email;
        CarType carType;

        System.out.print("Vnesi ime: ");
        ime = sc.nextLine();

        while (true) {
            System.out.print("Vnesi email: ");
            email = sc.nextLine();

            if (isValidEmailAddress(email)) {
                break;
            } else {
                System.out.println("Neveljaven email. Poskusi znova.");
            }
        }

        int izbira;
        while (true) {
            System.out.println("Izberi tip prikljucka:");
            System.out.println("1 - TYPE2 (AC EU)");
            System.out.println("2 - CCS2 (DC EU)");
            System.out.println("3 - CHADEMO (legacy EU)");
            System.out.print("Tvoja izbira: ");

            if (sc.hasNextInt()) {
                izbira = sc.nextInt();
                sc.nextLine();

                if (izbira >= 1 && izbira <= 3) {
                    break;
                } else {
                    System.out.println("Napacna izbira. Vnesi 1, 2 ali 3.");
                }
            } else {
                System.out.println("Vnesi stevilo!");
                sc.nextLine();
            }
        }

        System.out.println();

        carType = switch (izbira) {
            case 2 -> CarType.CCS2;
            case 3 -> CarType.CHADEMO;
            default -> CarType.TYPE2;
        };

        float balance;
        System.out.print("Dodaj balance: ");
        balance = sc.nextFloat();
        sc.nextLine();
        System.out.println();

        userService.createUser(new User(ime, email, carType, balance));
    }
}
