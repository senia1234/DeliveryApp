package DeliveryCompany.TypeOfParcel;

import DeliveryCompany.ParcelConfig.Parcel;
import DeliveryCompany.ParcelConfig.Trackable;

public class FragileParcel extends Parcel implements Trackable {
    private static final int SENDCOST = 4;

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    protected int getSendCost() {
        return SENDCOST;
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка " + description + " обёрнута в защитную плёнку");
        super.packageItem();
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка " + description + " изменила местоположение на " + newLocation);
    }
}
