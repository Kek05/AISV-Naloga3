package si.um.feri.petanaloga.vao;

import lombok.Getter;
import lombok.Setter;

public class User {
    @Getter private static int nextUserId = 0;   // stevilo vseh vnesenih uporabnikov namenjen auto increment za id uporabnika

    @Getter private final int id;                   // id uporabnika
    @Getter @Setter private String name;            // ime uporabnika
    @Getter @Setter private String email;           // email uporabnika
    @Getter @Setter private float balance;          // razmerje v eurih
    @Getter @Setter private CarType carType;        // kaksen tip polnjenja podpira njegov avto (ocitno predpostavljamo, da ima lahko en avto, ali pa vsi avti en tip polnjenja)
    @Getter @Setter private float batterySizeWattH; // velikost baterije v Wattn-ih urah
    @Getter @Setter private float currentBattery;   // trenutna polnost baterije v wattih (predpostavimo, da se baterija ne more izgubiti zdravja)

    public User(String name, String email, CarType carType) {
        this.id = ++nextUserId;
        this.name = name;
        this.email = email;
        this.carType = carType;
        balance = 100f;                                                 // toliko, da bo vedno imel dovolj za plačati
        batterySizeWattH = 120f * 1000;                                 // recimo, da je 120KW max; da vsi imajo premium razred EV vozil pri nas hehe
        currentBattery = (float) (batterySizeWattH * Math.random());    // da nekje med 0 in 100%
    }

    public User(String name, String email, CarType carType, float balance) {
        this(name, email, carType);
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Uporabnik: " + name + "\n" +
                "Razmerje: " + balance + "€\n" +
                "Tip adapterja:"+ carType + "\n";
    }
}
