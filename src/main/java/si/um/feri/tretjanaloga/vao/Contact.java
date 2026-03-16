package si.um.feri.tretjanaloga.vao;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

public class Contact {
    @Getter @Setter private String fax;                         // fax za pošiljanje dokumentov
    @Getter @Setter private String email;                       // glavni email za kontakt
    @Getter @Setter private ArrayList<String> phoneNumbers;     // seznam telefonske stevilke
    @Getter @Setter private ArrayList<Location> locations;      // seznam prebivalisc, za kontakt (stalni naslov, zacasni naslov, naslov podjetja)

    public Contact(String email, ArrayList<String> phoneNumbers, ArrayList<Location> locations) {
        this.email = email;
        this.phoneNumbers = new ArrayList<>(); this.phoneNumbers.addAll(phoneNumbers);
        this.locations = new ArrayList<>(); this.locations.addAll(locations);
        this.fax = "";
    }

    public Contact(String fax, String email, ArrayList<String> phoneNumbers, ArrayList<Location> locations) {
        this(email, phoneNumbers, locations);
        this.fax = fax;
    }

    @Override
    public String toString() {
        StringBuilder locationsString = new StringBuilder();
        for (Location location : locations) {
            locationsString.append(location.toString()).append("\n");
        }
        return email + " " + phoneNumbers.toString() + "\n" + locationsString + "\n";
    }

}
