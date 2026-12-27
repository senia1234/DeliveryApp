package DeliveryCompany.ParcelConfig;

import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
    private final int maxWeight;
    private final ArrayList<T> parcelsBox = new ArrayList<>();

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public boolean addParcel(T parcel) {
        int currentWeight = 0;
        for (T p : parcelsBox) {
            currentWeight = currentWeight + p.getWeight();
        }
        if (currentWeight + parcel.getWeight() <= maxWeight) {
            parcelsBox.add(parcel);
            return true;
        }
        System.out.println("Коробка заполнена, посылка не добавлена");
        return false;
    }

    public ArrayList<T> getAllParcels() {
        return parcelsBox;
    }
}

