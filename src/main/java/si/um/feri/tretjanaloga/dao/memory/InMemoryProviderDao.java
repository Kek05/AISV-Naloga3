package si.um.feri.tretjanaloga.dao.memory;

import si.um.feri.tretjanaloga.dao.ProviderDao;
import si.um.feri.tretjanaloga.dao.exceptions.DuplicateResourceException;
import si.um.feri.tretjanaloga.dao.exceptions.ResourceNotFoundException;
import si.um.feri.tretjanaloga.service.validator.ProviderValidator;
import si.um.feri.tretjanaloga.vao.Contact;
import si.um.feri.tretjanaloga.vao.Provider;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <p> Dao za ponudnika </p>
 *
 * Zajema vse, od kontaktov, vse, kar je povezano na ponudnika (polnilnice so posebej)
 */

public class InMemoryProviderDao implements ProviderDao {

    private final ConcurrentHashMap<Integer, Provider> storage = new ConcurrentHashMap<>();

    private InMemoryProviderDao() {}
/// ///////////////////////////////////////////preveri kako bos popravil holder
    private static class Holder {
        private static final InMemoryProviderDao INSTANCE = new InMemoryProviderDao();
    }

    public static InMemoryProviderDao getInstance() {
        return Holder.INSTANCE;
    }

    /**
     * <p> Metoda za ustvarjanje/kreiranje ponudnika </p>
     *
     * @param provider ponudnik električnih polnilnic
     */
    @Override
    public void createProvider(Provider provider) {
        ProviderValidator.validateProvider(provider);

        if(storage.containsKey(provider.getProviderID())) {
            throw new DuplicateResourceException("Provider with name " + provider.getProviderName() + " already exists");
        }

        storage.put(provider.getProviderID(), provider);
    }

    /**
     * <p> Metoda za posodabljanje ponudnika </p>
     *
     * @param provider ponudnik električnih polnilnic
     */
    @Override
    public void updateProvider(Provider provider) {
        ProviderValidator.validateProvider(provider);

        if(!storage.containsKey(provider.getProviderID())) {
            throw new ResourceNotFoundException("Provider with name " + provider.getProviderName() + " does not exists");
        }

        storage.put(provider.getProviderID(), provider);
    }

    /**
     * <p> Metoda za odstranitev ponudnika </p>
     *
     * @param providerID ID ponudnika električnih polnilnic
     */
    @Override
    public void deleteProvider(int providerID) {
        if(!storage.containsKey(providerID)) {
            throw new ResourceNotFoundException("Provider with ID: " + providerID + " does not exists");
        }

        storage.remove(providerID);
    }

    /**
     * <p> Metoda za dodajanje nov kontakt ponudnika </p>
     *
     * @param providerID ID ponudnika električnih polnilnic
     * @param contact kontakt za ponudnika
     */
    @Override
    public void addContact(int providerID, Contact contact) {
        if(!storage.containsKey(providerID)) {
            throw new DuplicateResourceException("Provider with ID: " + providerID + " does not exists");
        }

        Provider provider = storage.get(providerID);
        if(provider.getProviderContacts().contains(contact)) { throw new DuplicateResourceException("Contact already exists"); }
        provider.getProviderContacts().add(contact);

        storage.put(providerID, provider);
    }

    /**
     * <p> Metoda za vračanje ponudnika, glede na njegov ID </p>
     *
     * @param providerID ID ponudnika električnih polnilnic
     * @return ponudnika električnih polnilnic
     */
    @Override
    public Provider getProviderByID(int providerID) {
        if(!storage.containsKey(providerID)) {
            throw new ResourceNotFoundException("Provider with ID: " + providerID + " does not exists");
        }

       return storage.get(providerID);
    }

    /**
     * <p> Metoda pridobivanje ponudnika glede na njegov naziv </p>
     *
     * @param providerName naziv ponudnika
     * @return celoten objekt ponudnika z vsemi njegovimi podatki
     */
    @Override
    public Provider getProviderByName(String providerName) {

        for(Provider provider: storage.values()) {
            if (provider.getProviderName().equals(providerName)) {
                return provider;
            }
        }

        throw new ResourceNotFoundException("Provider with name " + providerName + " not found");
    }

    /**
     * <p> Metoda pridobivanje ponudnikov kot ArrayList </p>
     *
     * @return seznam vseh ponudnikov kot ArrayList
     */
    @Override
    public ArrayList<Provider> getProviders() {
        if(storage.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(storage.values());
    }


}