package si.um.feri.petanaloga.service.chain;

public class CompatibilityCheckHandler extends ChargingStartHandler{
    @Override
    public void check(ChargingRequestContext context) {
        if(!context.getChargingStation().getSupportedCarTypes().contains(context.getUser().getCarType())) {
            throw new IllegalStateException("User doesn't have compatible car with this charging station");
        }
    }
}
