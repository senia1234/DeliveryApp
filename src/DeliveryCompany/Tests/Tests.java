package DeliveryCompany.Tests;

import DeliveryCompany.ParcelConfig.Parcel;
import DeliveryCompany.ParcelConfig.ParcelBox;
import DeliveryCompany.TypeOfParcel.FragileParcel;
import DeliveryCompany.TypeOfParcel.PerishableParcel;
import DeliveryCompany.TypeOfParcel.StandardParcel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Tests {
    @Test
    public void testZeroWeightCost() {
        Parcel parcel = new StandardParcel("Пустая", 0, "Москва", 2);
        Assertions.assertEquals(0, parcel.calculateDeliveryCost());
    }

    @Test
    public void testStandardParcelCost() {
        Parcel parcel = new StandardParcel("Книга", 2, "Мурманск", 6);
        Assertions.assertEquals(4, parcel.calculateDeliveryCost());
    }

    @Test
    public void testFragileParcelCost() {
        Parcel parcel = new FragileParcel("Игрушка", 3, "Тула", 1);
        Assertions.assertEquals(12, parcel.calculateDeliveryCost());
    }

    @Test
    public void testPerishableParcelCost() {
        Parcel parcel = new PerishableParcel("Рыба", 10, "Сочи", 3, 3);
        Assertions.assertEquals(30, parcel.calculateDeliveryCost());
    }

    @Test
    public void testIsExpired() {
        PerishableParcel parcel = new PerishableParcel("Мясо", 10, "Казань", 4, 3);
        Assertions.assertFalse(parcel.isExpired(3));
        Assertions.assertFalse(parcel.isExpired(7));
        Assertions.assertTrue(parcel.isExpired(8));
    }

    @Test
    public void testAddParcelBox() {
        ParcelBox<StandardParcel> standardBox = new ParcelBox<>(20);
        boolean result = standardBox.addParcel(new StandardParcel("Кирпич", 15, "Москва", 8));
        Assertions.assertTrue(result);
    }

    @Test
    public void testAddParcelBoxOverflow() {
        ParcelBox<StandardParcel> standardBox = new ParcelBox<>(10);
        standardBox.addParcel(new StandardParcel("Книга", 7, "Москва", 6));
        boolean result = standardBox.addParcel(new StandardParcel("Цемент", 25, "Тула", 4));
        Assertions.assertFalse(result);
    }

}
