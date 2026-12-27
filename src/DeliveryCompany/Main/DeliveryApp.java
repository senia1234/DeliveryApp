package DeliveryCompany.Main;

import DeliveryCompany.ParcelConfig.Parcel;
import DeliveryCompany.ParcelConfig.ParcelBox;
import DeliveryCompany.ParcelConfig.Trackable;
import DeliveryCompany.TypeOfParcel.FragileParcel;
import DeliveryCompany.TypeOfParcel.PerishableParcel;
import DeliveryCompany.TypeOfParcel.StandardParcel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackingParcels = new ArrayList<>();

    private static final ParcelBox<StandardParcel> standardBox = new ParcelBox<>(15);
    private static final ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(10);
    private static final ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(20);


    static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    updateTracking();
                    break;
                case 5:
                    showBoxContents();
                    break;

                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить местоположение хрупких посылок");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");
        int parcelType = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите описание:");
        String description = scanner.nextLine();

        System.out.println("Введите вес:");
        int weight = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите адрес доставки:");
        String deliveryAddress = scanner.nextLine();

        System.out.println("Введите день отправки:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        Parcel parcel;

        switch (parcelType) {
            case 1:
                parcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
                if (!standardBox.addParcel((StandardParcel) parcel)) {
                    return;
                }
                break;
            case 2:
                parcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
                if (!fragileBox.addParcel((FragileParcel) parcel)) {
                    return;
                }
                trackingParcels.add((Trackable) parcel);
                break;
            case 3:
                System.out.println("Введите срок хранения (дней):");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                parcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
                if (!perishableBox.addParcel((PerishableParcel) parcel)) {
                    return;
                }
                break;
            default:
                System.out.println("Неверный тип посылки.");
                return;
        }
        allParcels.add(parcel);
        System.out.println("Ваша посылка добавлена!");
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost = totalCost + parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + totalCost);
    }

    private static void updateTracking() {
        if (trackingParcels.isEmpty()) {
            System.out.println("Нет посылок с трекингом.");
            return;
        }
        System.out.println("Введите новое местоположение:");
        String newLocation = scanner.nextLine();

        for (Trackable parcel : trackingParcels) {
            parcel.reportStatus(newLocation);
        }
    }

    private static void showBoxContents() {
        System.out.println("Содержимое какой коробки показать?");
        System.out.println("1 — Стандартные");
        System.out.println("2 — Хрупкие");
        System.out.println("3 — Скоропортящиеся");
        int boxType = Integer.parseInt(scanner.nextLine());

        switch (boxType) {
            case 1:
                printBox(standardBox, "Стандартные посылки");
                break;
            case 2:
                printBox(fragileBox, "Хрупкие посылки");
                break;
            case 3:
                printBox(perishableBox, "Скоропортящиеся посылки");
                break;
            default:
                System.out.println("Неверный выбор.");
        }
    }

    private static void printBox(ParcelBox<? extends Parcel> box, String title) {
        System.out.println("--- " + title + " ---");
        ArrayList<? extends Parcel> parcels = box.getAllParcels();
        if (parcels.isEmpty()) {
            System.out.println("Коробка пуста.");
            return;
        }
        for (Parcel p : parcels) {
            System.out.println(p.getDescription());
        }
    }


}

