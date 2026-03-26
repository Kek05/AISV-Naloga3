package si.um.feri.petanaloga.service;

import si.um.feri.petanaloga.dao.ChargingStationDao;
import si.um.feri.petanaloga.dao.ProviderDao;
import si.um.feri.petanaloga.service.validator.ContactValidator;
import si.um.feri.petanaloga.service.validator.ProviderValidator;
import si.um.feri.petanaloga.vao.Contact;
import si.um.feri.petanaloga.vao.Provider;

import java.util.ArrayList;

public class ProviderService {
    private final ProviderDao providerDao;
    private final ChargingStationDao chargingStationDao;

    public ProviderService(ProviderDao providerDao,  ChargingStationDao chargingStationDao) {
        this.providerDao = providerDao;
        this.chargingStationDao = chargingStationDao;
    }

    public void createProvider(Provider provider) {
        ProviderValidator.validateProvider(provider);
        providerDao.createProvider(provider);
    }

    public void updateProvider(Provider provider) {
        ProviderValidator.validateProvider(provider);
        providerDao.updateProvider(provider);
    }

    public void deleteProvider(int providerID) {
        if(!(chargingStationDao.getChargingStationsByProviderId(providerID) == null ||  chargingStationDao.getChargingStationsByProviderId(providerID).isEmpty())) {
            throw new IllegalArgumentException("Provider ID:" + providerID + " still have charging stations related to this provider");
        }

        providerDao.deleteProvider(providerID);
    }

    public Provider getProviderByID(int providerID) {
        return providerDao.getProviderByID(providerID);
    }

    public Provider getProviderByName(String providerName) {
        return providerDao.getProviderByName(providerName);
    }

    public ArrayList<Provider> getProviders() {
        return providerDao.getProviders();
    }

    public void addContact(int providerID, Contact contact) {
        ContactValidator.validateContact(contact);
        providerDao.addContact(providerID, contact);
    }
}
