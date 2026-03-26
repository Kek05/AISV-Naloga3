package si.um.feri.petanaloga.service.chain;

import lombok.Getter;
import si.um.feri.petanaloga.vao.ChargingStation;
import si.um.feri.petanaloga.vao.User;

public class ChargingRequestContext {
    @Getter private final User user;
    @Getter private final ChargingStation chargingStation;

    public ChargingRequestContext(User user, ChargingStation chargingStation) {
        this.user = user;
        this.chargingStation = chargingStation;
    }
}
