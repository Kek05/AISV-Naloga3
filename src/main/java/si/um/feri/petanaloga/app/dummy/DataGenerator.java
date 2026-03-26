package si.um.feri.petanaloga.app.dummy;

import si.um.feri.petanaloga.observers.ChargingStationDisplay;
import si.um.feri.petanaloga.observers.ProviderNotifier;
import si.um.feri.petanaloga.observers.UserNotifier;
import si.um.feri.petanaloga.vao.*;

import java.util.ArrayList;
import java.util.Random;

public class DataGenerator {
    private static final Random random = new Random();

    public static ArrayList<Provider> getDummyProviders(int dummyProvidersToGenerate) {
        ArrayList<Provider> providers = new ArrayList<>();

        if(dummyProvidersToGenerate <= 0) {
            throw new IllegalArgumentException("Invalid dummy provider count " +  dummyProvidersToGenerate + ", should be above 0");
        }

        /// Vse, kar je potrebno za generiranje in tudi sama generacija
        {
            /// Podatki za generiranje
            String[] providerNames = {"zeleniPogon", "PetrolElectric", "TeslaPower", "UltraCharger", "GoGreen", "PureElectric"};
            String[] emailContactTypes = {"info", "direktor", "racunovodja", "oskrbnik"};
            String[] emailDomains = {"zeleni", "modri", "rdeci", "hitri", "ucinkovit"};

            /// Generiranje ponudnikov
            {
                /// Generiranje kontakta in leketricnih polnilnic za ponudnika
                {
                    ArrayList<Contact> contactsDummyProvider = new ArrayList<>();

                    for (int i = 0; i < dummyProvidersToGenerate; i++) {
                        Contact tmpContact;
                        Provider tmpProvider = new Provider("", "", LegalFormType.UNKNOWN, true, contactsDummyProvider);
                        /// Generiranje kontakta torej emailov, en email predstavlja eno osebo, zato ima lahko vec telefonskih stevilk in lokacij
                        {
                            int maxEmails = random.nextInt(3) + 1; // Nakljucno generira med 1 in 3 kontakte na ponudnika
                            for (int emailCounter = 0; emailCounter < maxEmails; emailCounter++) {
                                String tmpEmail = emailContactTypes[random.nextInt(emailContactTypes.length)] + i + "@" + emailDomains[random.nextInt(emailDomains.length)];

                                /// Generiranje telefonske za trenutni email
                                ArrayList<String> tmpPhones = new ArrayList<>();
                                int maxPhones = random.nextInt(4) + 1; // Za vsak email se generira med 1 in 4 telefonske stevilke
                                for(int phoneCounter = 0; phoneCounter < maxPhones; phoneCounter++) {
                                    // Ne zagotavljam, da se dve telefonski stevilki ne moreta ponoviti, glede na kodo to ni problem, glede na platformo ni ravno cool, ampak so tako ali tako dummy podatki :)
                                    String tmpPhone = "+386 " + (random.nextInt(90) + 10) + " " + (random.nextInt(900) + 100) + " " + (random.nextInt(900) + 100);
                                    tmpPhones.add(tmpPhone);
                                }

                                /// Generiranje lokacij za trenutni email
                                ArrayList<Location> tmpLocations = getDummyLocations(random.nextInt(2) + 1);

                                // Shranjevanje kontaktov za ponudnika
                                tmpContact = new Contact(tmpEmail, tmpPhones, tmpLocations);
                                contactsDummyProvider.add(tmpContact);
                            }
                            tmpProvider.setProviderContacts(contactsDummyProvider);
                        }

                        String tmpProviderName = providerNames[random.nextInt(providerNames.length)] + '_' + i;
                        String tmpProviderRegistrationNumber = random.nextInt(10000, 99999) + "SI_" + i;
                        LegalFormType tmpProviderLeagalForm = LegalFormType.values()[random.nextInt(LegalFormType.values().length)];

                        // Shranjevanje ponudnika
                        tmpProvider.setProviderName(tmpProviderName);
                        tmpProvider.setRegistrationNumber(tmpProviderRegistrationNumber);
                        tmpProvider.setLegalForm(tmpProviderLeagalForm);
                        providers.add(tmpProvider);
                    }
                }
            }
        }

        return providers;
    }

    public static ArrayList<ChargingStation> getDummyChargingStations(int numberOfDummyChargingStations, int numberOfDummyProviders, UserNotifier userNotifier, ProviderNotifier providerNotifier, ChargingStationDisplay chargingStationDisplay) {
        ArrayList<ChargingStation> dummyChargingStations = new ArrayList<>();
        {
            ArrayList<Location> dummyChargingStationLocations = getDummyLocations(numberOfDummyChargingStations);
            for(int stationCounter = 0; stationCounter < numberOfDummyChargingStations; stationCounter++) {
                // za providerID je random.nextInt(numberOfDummyProviders) + 1 zato ker se ID-ji pricnejo od 1 dalje
                ChargingStation tmpChargingStation = new ChargingStation(random.nextInt(numberOfDummyProviders) + 1, "Pos" + stationCounter, dummyChargingStationLocations.get(stationCounter), random.nextInt(10)+2);

                tmpChargingStation.addObserver(userNotifier);
                tmpChargingStation.addObserver(providerNotifier);
                tmpChargingStation.addObserver(chargingStationDisplay);

                dummyChargingStations.add(tmpChargingStation);
            }
        }

        return dummyChargingStations;
    }

    private static ArrayList<Location> getDummyLocations(int dummyLocationsToGenerate) {
        // 14 sem jih sam napisal potem se mi ni dalo vec pa sem jih generiral s promptom, ne mi zamerit :)
        String[][] sloMestaPostene = {
                {"Ljubljana", "1000"},
                {"Maribor", "2000"},
                {"Celje", "3000"},
                {"Kranj", "4000"},
                {"Koper", "6000"},
                {"Novo Mesto", "8000"},
                {"Murska Sobota", "9000"},
                {"Nova Gorica", "5000"},
                {"Ptuj", "2250"},
                {"Velenje", "3320"},
                {"Domžale", "1230"},
                {"Kamnik", "1241"},
                {"Trbovlje", "1420"},
                {"Hrastnik", "1430"},
                {"Zagorje ob Savi", "1410"},
                {"Slovenj Gradec", "2380"},
                {"Ravne na Koroškem", "2390"},
                {"Dravograd", "2370"},
                {"Jesenice", "4270"},
                {"Radovljica", "4240"},
                {"Bled", "4260"},
                {"Bohinjska Bistrica", "4264"},
                {"Kranjska Gora", "4280"},
                {"Škofja Loka", "4220"},
                {"Ajdovščina", "5270"},
                {"Postojna", "6230"},
                {"Logatec", "1370"},
                {"Sežana", "6210"},
                {"Izola", "6310"},
                {"Piran", "6330"},
                {"Portorož", "6320"},
                {"Kočevje", "1330"},
                {"Črnomelj", "8340"},
                {"Brežice", "8250"},
                {"Krško", "8270"},
                {"Laško", "3270"}
        };
        String[] seznamUlic = {
                "Trg revolucije",
                "Partizanska cesta",
                "Ribiška ulica",
                "Borci za severno mejo",
                "Dunajska cesta",
                "Slovenska ulica",
                "Prešernova ulica",
                "Cankarjeva ulica",
                "Tržaška cesta",
                "Industrijska cesta",
                "Obrtna ulica",
                "Kolodvorska ulica",
                "Titova cesta",
                "Ljubljanska cesta",
                "Mariborska cesta"
        };
        ArrayList<Location> returnLocations = new ArrayList<>();

        for(int locationCounter = 0; locationCounter < dummyLocationsToGenerate; locationCounter++) {
            int randMesto = random.nextInt(sloMestaPostene.length);
            Location tmpLocation = new Location("SI", sloMestaPostene[randMesto][0], sloMestaPostene[randMesto][1], seznamUlic[random.nextInt(seznamUlic.length)], Integer.toString(random.nextInt(300) + 1) + (char) ('a' + random.nextInt(26)), LocationType.values()[random.nextInt(LocationType.values().length)]);
            returnLocations.add(tmpLocation);
        }

        return returnLocations;
    }
}
