package si.um.feri.tretjanaloga.iterators;

import si.um.feri.tretjanaloga.vao.ChargingStation;
import si.um.feri.tretjanaloga.vao.ChargingStationStatus;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class AktivnaPolnilnicaIterator implements Iterator<ChargingStation> {
    private final Iterator<ChargingStation> iterator;
    private ChargingStation nextChargingStation;

    public AktivnaPolnilnicaIterator(List<ChargingStation> chargingStationList) {
        this.iterator = chargingStationList.iterator();
        advance();
    }

    private void advance() {
        while (iterator.hasNext()) {
            ChargingStation potentialChargingStation = iterator.next();

            if(potentialChargingStation.getChargingStationStatuse() == ChargingStationStatus.AVALIABLE) {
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
