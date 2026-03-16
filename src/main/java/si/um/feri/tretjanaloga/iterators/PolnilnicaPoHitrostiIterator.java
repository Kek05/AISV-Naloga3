package si.um.feri.tretjanaloga.iterators;

import si.um.feri.tretjanaloga.vao.ChargingStation;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class PolnilnicaPoHitrostiIterator implements Iterator<ChargingStation> {
    private final Iterator<ChargingStation> iterator;
    private ChargingStation nextChargingStation;
    private final int providerID;
    private final int minPower;

    public PolnilnicaPoHitrostiIterator(List<ChargingStation> chargingStationList, int providerID, int minPower) {
        this.iterator = chargingStationList.iterator();
        this.providerID = providerID;
        this.minPower = minPower;
        advance();
    }

    private void advance() {
        while (iterator.hasNext()) {
            ChargingStation potentialChargingStation = iterator.next();

            if(potentialChargingStation.getProviderID() == providerID && potentialChargingStation.getMaxPower() >= minPower) {
                nextChargingStation = potentialChargingStation;
                return;
            }
        }

        nextChargingStation = null;
    }

    @Override
    public boolean hasNext() {
        return nextChargingStation != null;
    }

    @Override
    public ChargingStation next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        ChargingStation current = nextChargingStation;
        advance();

        return current;
    }
}
