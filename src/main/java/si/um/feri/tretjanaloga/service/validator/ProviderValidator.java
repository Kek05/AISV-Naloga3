package si.um.feri.tretjanaloga.service.validator;

import si.um.feri.tretjanaloga.vao.Provider;

public class ProviderValidator {
    public static void validateProvider(Provider provider) {
        if(provider == null) {
            throw new IllegalArgumentException("Provider should not be null");
        }
        if(provider.getProviderName() == null || provider.getProviderName().isEmpty()) {
            throw new IllegalArgumentException("Provider name should not be empty");
        }
        if(provider.getRegistrationNumber() == null || provider.getRegistrationNumber().isEmpty()) {
            throw new IllegalArgumentException("Registration number should not be empty");
        }
        if(provider.getLegalForm() == null) {
            throw new IllegalArgumentException("Legal form should not be empty");
        }
        if(provider.getProviderContacts() == null || provider.getProviderContacts().isEmpty()) {
            throw new IllegalArgumentException("Provider's contacts should not be empty");
        }
    }
}
