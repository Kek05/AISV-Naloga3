package si.um.feri.petanaloga.service.chain;

public class BalanceCheckHandler extends ChargingStartHandler{
    @Override
    public void check(ChargingRequestContext context) {
        float userNeeds = (context.getUser().getBatterySizeWattH() - context.getUser().getCurrentBattery()) * context.getChargingStation().getPricePerWatt();
        if(context.getUser().getBalance() < userNeeds) {
            throw new IllegalStateException("User doesn't have enough balance");
        }
    }
}
