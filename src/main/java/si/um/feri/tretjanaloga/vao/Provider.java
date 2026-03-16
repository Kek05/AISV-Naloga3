package si.um.feri.tretjanaloga.vao;

import lombok.Getter;
import lombok.Setter;

import java.time.YearMonth;
import java.util.ArrayList;

public class Provider{
    @Getter private static int numberOfProviders = 0;
    @Getter private final int providerID;                            // ID ponudnika
    @Getter @Setter private String providerName;                     // naziv ponudnika
    @Getter @Setter private String registrationNumber;               // maticna stevilka
    @Getter @Setter private LegalFormType legalForm;                 // s.p.; d.o.o.; d.d.;....
    @Getter @Setter private YearMonth foundingYear;                  // leto ustanovitve ponudnika ISO-8601 YYYY-MM
    @Getter @Setter private boolean status;                          // ali je se ponudnik na voljo/aktiven
    @Getter @Setter private ArrayList<Contact> providerContacts;     // seznam kontaktov za ponudnika

    public Provider(String providerName, String registrationNumber, LegalFormType legalForm, boolean status, ArrayList<Contact> providerContacts) {
        ++numberOfProviders;
        providerID = numberOfProviders;
        this.providerName = providerName;
        this.registrationNumber = registrationNumber;
        this.legalForm = legalForm;
        this.foundingYear = YearMonth.now();
        this.status = status;
        this.providerContacts = new ArrayList<>(); this.providerContacts.addAll(providerContacts);
    }

    public Provider(String providerName, String registrationNumber, LegalFormType legalForm, boolean status, ArrayList<Contact> providerContacts, YearMonth foundingYear) {
        this(providerName, registrationNumber, legalForm, status, providerContacts);
        this.foundingYear = foundingYear;
    }

    public
    @Override
    String toString() {
        String statusString = (this.status ? "Yes" : "No");

        //IntelliJ je priporočal StringBuilder, ker je za String '+=' znotraj zanke
        StringBuilder providerContactsString = new StringBuilder();
        for(Contact contact : this.providerContacts) {
            providerContactsString.append("\t").append(contact.toString()).append("\n\n");
        }

        return
            "\n Provider ID:         " + providerID +
            "\n Provider name:       " + providerName +
            "\n Registration number: " + registrationNumber +
            "\n Leagal form:         " + legalForm +
            "\n Founding year:       " + foundingYear +
            "\n Is active:           " + statusString +
            "\n\n Contacts:"           +
            "\n\t"                     + providerContactsString +
            "\n\n";
    }

}