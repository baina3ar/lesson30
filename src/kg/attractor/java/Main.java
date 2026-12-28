package kg.attractor.java;

import kg.attractor.java.homework.RestaurantOrders;
import kg.attractor.java.lesson.MovieCollection;

public class Main {

    public static void main(String[] args) {

        // это для занятия
//        var movieCollection = MovieCollection.readFromJson();

        // это для домашки
        // выберите любое количество заказов, какое вам нравится.

        var orders = RestaurantOrders.read("orders_100.json");
        //var orders = RestaurantOrders.read("orders_1000.json").getOrders();
//        var orders = RestaurantOrders.read("orders_10_000.json");

        // протестировать ваши методы вы можете как раз в этом файле (или в любом другом, в котором вам будет удобно)
        orders.printOrders();
        System.out.println("Общая сумма всех заказов: " + orders.getTotalOrdersCost());
        System.out.println("Топ-3 дорогих заказа: " +orders.getTopNOrders(3));
        System.out.println("Топ-3 дешевых заказа: " + orders.getBottomNOrders(3));
        System.out.println("Заказов на дом: " + orders.getHomeDeliveryOrders());
        System.out.println("Заказов на сумму от 50 до 70: " + orders.getOrdersBetween(50, 70));
        System.out.println("Уникальных клиентов (по имени): " + orders.getOrdersGroupedByCustomerName());
        System.out.println("Уникальные email: " + orders.getSortedUniqueEmails());
        System.out.println("Клиент с макс. суммой: " + orders.getTopSpendingCustomer());
        System.out.println("Клиент с мин. суммой: " + orders.getLowestSpendingCustomer());
        System.out.println("Продано товаров: " + orders.getSoldItemsCount());
        System.out.println("Мин. и макс. заказы на дом: " + orders.getMinMaxHomeDeliveryOrders());
        System.out.println("Сумма заказов по каждому клиенту: " + orders.getTotalSpentByCustomerName());
    }
}
