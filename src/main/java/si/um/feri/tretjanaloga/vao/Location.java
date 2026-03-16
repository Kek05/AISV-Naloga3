package si.um.feri.tretjanaloga.vao;

import lombok.Getter;
import lombok.Setter;

public class Location {
    @Getter @Setter private String city;                 // mesto
    @Getter @Setter private String country;              // drzava
    @Getter @Setter private String postalCode;           // postna stevilka
    @Getter @Setter private String street;               // ulica
    @Getter @Setter private String houseNumber;          // hisna stevilka
    @Getter @Setter private float latitude;              // goegrafska sirina
    @Getter @Setter private float longitude;             // geografska dolzina
    @Getter @Setter private LocationType locationType;   // tip lokacije

    private String getLatitudeLongitudeAsString() {
        if (Float.isNaN(latitude) || Float.isNaN(longitude)) { return ""; }

        return String.format("%.6f,%.6f", latitude, longitude);
    }

    public Location(String country, String city, String postalCode, String street, String houseNumber, LocationType locationType) {
        this.city = city;
        this.country = country;
        this.postalCode = postalCode;
        this.street = street;
        this.houseNumber = houseNumber;
        this.locationType = locationType;
        this.latitude = 0.f;
        this.longitude = 0.f;
    }

    public Location(String country, String city, String postalCode, String street, String houseNumber, LocationType locationType, float latitude, float longitude) {
        this(country, city, postalCode, street, houseNumber, locationType);
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Override
    public String toString() {
        String latLongString = ((latitude == 0 && longitude == 0)) ? "" : getLatitudeLongitudeAsString();

        return
            "\n\t\t Country: " + country +
            "\n\t\t City:    " + city +
            "\n\t\t Postal Code: " + postalCode +
            "\n\t\t Street: " + street +
            "\n\t\t HouseNumber: " + houseNumber +
            "\n\t\t LocationType: " + locationType.toString() +
            "\n\t\t Coordinates: " + latLongString + "\n";
    }
}