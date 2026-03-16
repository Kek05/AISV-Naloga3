package si.um.feri.tretjanaloga.iterators;

import si.um.feri.tretjanaloga.vao.ChargingStation;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class PolnilnicaPoRegijiIterator implements Iterator<ChargingStation> {
    private final Iterator<ChargingStation> iterator;
    private ChargingStation nextChargingStation;
    private final String regija;

    public PolnilnicaPoRegijiIterator(List<ChargingStation> chargingStationList, String regija) {
        this.iterator = chargingStationList.iterator();
        this.regija = regija;
        advance();
    }

    private void advance() {
        while (iterator.hasNext()) {
            ChargingStation potetntialChargingStation = iterator.next();

            if(potetntialChargingStation.getChargingStationLocation().getCity().equalsIgnoreCase(regija)) {
                nextChargingStation = potetntialChargingStation;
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
        if(!hasNext()) {
            throw new NoSuchElementException();
        }

        ChargingStation current = nextChargingStation;
        advance();

        return current;
    }
}
