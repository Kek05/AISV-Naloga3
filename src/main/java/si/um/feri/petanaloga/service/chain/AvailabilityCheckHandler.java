package si.um.feri.petanaloga.service.chain;

import si.um.feri.petanaloga.vao.ChargingStationStatus;

public class AvailabilityCheckHandler extends ChargingStartHandler{
    @Override
    public void check(ChargingRequestContext context) {
        if(context.getChargingStation().getChargingStationStatuse() != ChargingStationStatus.AVALIABLE) {
            throw new IllegalArgumentException("Charging station is not available yet");
        }
    }
}
