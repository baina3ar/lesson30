package kg.attractor.java.homework;

import com.google.gson.Gson;
import kg.attractor.java.homework.domain.Item;
import kg.attractor.java.homework.domain.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class RestaurantOrders {
    // Этот блок кода менять нельзя! НАЧАЛО!
    private List<Order> orders;

    private RestaurantOrders(String fileName) {
        var filePath = Path.of("data", fileName);
        Gson gson = new Gson();
        try {
            orders = List.of(gson.fromJson(Files.readString(filePath), Order[].class));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static RestaurantOrders read(String fileName) {
        var ro = new RestaurantOrders(fileName);
        ro.getOrders().forEach(Order::calculateTotal);
        return ro;
    }

    public List<Order> getOrders() {
        return orders;
    }
    // Этот блок кода менять нельзя! КОНЕЦ!

    //----------------------------------------------------------------------
    //------   Реализация ваших методов должна быть ниже этой линии   ------
    //----------------------------------------------------------------------

    // Наполните этот класс решением домашнего задания.
    // Вам необходимо создать все необходимые методы
    // для решения заданий из домашки :)
    // вы можете добавлять все необходимые imports
    //
    public void printOrders() {
        orders.forEach(System.out::println);
    }
    public List<Order> getTopNOrders(int n) {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }
    public List<Order> getBottomNOrders(int n) {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal))
                .limit(n)
                .collect(Collectors.toList());
    }
    public List<Order> getHomeDeliveryOrders() {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .collect(Collectors.toList());
    }
    public List<Order> getMinMaxHomeDeliveryOrders() {
        var homeOrders = getHomeDeliveryOrders();

        var minOrder = homeOrders.stream()
                .min(Comparator.comparingDouble(Order::getTotal))
                .orElse(null);

        var maxOrder = homeOrders.stream()
                .max(Comparator.comparingDouble(Order::getTotal))
                .orElse(null);

        return List.of(minOrder, maxOrder);
    }
    public List<Order> getOrdersBetween(double minOrderTotal, double maxOrderTotal) {
        return orders.stream()
                .filter(order -> order.getTotal() > minOrderTotal && order.getTotal() < maxOrderTotal)
                .collect(Collectors.toList());
    }
    public double getTotalOrdersCost() {
        return orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }
    public List<String> getSortedUniqueEmails() {
        var uniqueEmails = orders.stream()
                .map(order -> order.getCustomer().getEmail())
                .collect(Collectors.toCollection(TreeSet::new));

        return new ArrayList<>(uniqueEmails);
    }
    public Map<String, List<Order>> getOrdersGroupedByCustomerName() {
        return orders.stream()
                .collect(Collectors.groupingBy(order -> order.getCustomer().getFullName()));
    }
    public Map<String, Double> getTotalSpentByCustomerName() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer().getFullName(),
                        Collectors.summingDouble(Order::getTotal)
                ));
    }
    public String getTopSpendingCustomer() {
        return getTotalSpentByCustomerName().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }
    public String getLowestSpendingCustomer() {
        return getTotalSpentByCustomerName().entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }
    public Map<String, Integer> getSoldItemsCount() {
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item::getName,
                        Collectors.summingInt(Item::getAmount)
                ));
    }
}
