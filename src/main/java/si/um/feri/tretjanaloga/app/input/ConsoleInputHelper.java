package si.um.feri.tretjanaloga.app.input;

import si.um.feri.tretjanaloga.vao.LegalFormType;

public class ConsoleInputHelper {
    public static boolean getUserResponseTrueFalse(String response) {
        return response.equalsIgnoreCase("y") || response.equalsIgnoreCase("yes") || response.equals("1");
    }

    public static boolean legalFormInputValid(String input) {
        for(LegalFormType legalFormType : LegalFormType.values()) {
            if(legalFormType.toString().equals(input)) {
                return true;
            }
        }
        return false;
    }

    public static LegalFormType legalFormTypeFormStringToEnum(String legalFormType) {
        for(LegalFormType tmpLegalFormType : LegalFormType.values()) {
            if(tmpLegalFormType.toString().equalsIgnoreCase(legalFormType)) {
                return tmpLegalFormType;
            }
        }
        return LegalFormType.UNKNOWN;
    }

    public static String statusProviderInputvalid(String input) {
        if(input.equals("1") || input.equalsIgnoreCase("obratuje") || input.equalsIgnoreCase("y")) {
            return "true";
        }
        else if(input.equals("0") || input.equalsIgnoreCase("ne obratuje") || input.equalsIgnoreCase("n")) {
            return "false";
        }
        else{
            return "invalid";
        }
    }
}
