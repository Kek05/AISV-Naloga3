package si.um.feri.petanaloga.service.chain;

public abstract class ChargingStartHandler {
    private ChargingStartHandler next;

    public ChargingStartHandler setNext(ChargingStartHandler next) {
        this.next = next;
        return next;
    }

    public void handle(ChargingRequestContext context) {
        check(context);

        if(next != null) {
            next.handle(context);
        }
    }

    abstract void check(ChargingRequestContext context);
}
