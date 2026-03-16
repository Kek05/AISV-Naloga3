package si.um.feri.tretjanaloga.dao;

import si.um.feri.tretjanaloga.vao.Contact;
import si.um.feri.tretjanaloga.vao.Provider;

import java.util.ArrayList;

public interface ProviderDao {
    void createProvider(Provider providerID);
    void updateProvider(Provider providerID);
    void deleteProvider(int providerID);
    void addContact(int providerID, Contact contact);
    Provider getProviderByID(int providerID);
    Provider getProviderByName(String providerName);
    ArrayList<Provider> getProviders();
}