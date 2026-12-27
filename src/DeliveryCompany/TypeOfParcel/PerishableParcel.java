package DeliveryCompany.TypeOfParcel;

import DeliveryCompany.ParcelConfig.Parcel;

public class PerishableParcel extends Parcel {
    private static final int SENDCOST = 3;
    private final int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    protected int getSendCost() {
        return SENDCOST;
    }

    public boolean isExpired(int currentDay) {
        return sendDay + timeToLive < currentDay;
    }
}
