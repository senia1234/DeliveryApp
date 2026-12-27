package DeliveryCompany.ParcelConfig;

public interface Trackable {
    default void reportStatus(String newLocation) {
    }
}
