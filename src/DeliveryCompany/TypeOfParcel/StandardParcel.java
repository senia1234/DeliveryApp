package DeliveryCompany.TypeOfParcel;

import DeliveryCompany.ParcelConfig.Parcel;

public class StandardParcel extends Parcel {
    private static final int SENDCOST = 2;

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }


    @Override
    protected int getSendCost() {
        return SENDCOST;
    }

}

