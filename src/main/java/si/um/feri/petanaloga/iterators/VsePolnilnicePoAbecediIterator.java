package si.um.feri.petanaloga.iterators;

import si.um.feri.petanaloga.vao.ChargingStation;

import java.util.*;

public class VsePolnilnicePoAbecediIterator implements Iterator<ChargingStation> {
    private final Iterator<ChargingStation> iterator;

    public VsePolnilnicePoAbecediIterator(List<ChargingStation> chargingStationList) {
        List<ChargingStation> sorted = new ArrayList<>(chargingStationList);
        sorted.sort(Comparator.comparing(ChargingStation::getChargingStationName, String.CASE_INSENSITIVE_ORDER));
        this.iterator = sorted.iterator();
    }


    @Override
    public boolean hasNext() {
        return iterator.hasNext();
    }

    @Override
    public ChargingStation next() {
        return iterator.next();
    }
}
