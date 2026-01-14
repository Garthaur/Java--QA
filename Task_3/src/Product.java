

/*1. Создать класс "Товар" с полями: название, дата производства, производитель, страна происхождения,
цена, состояние бронирования покупателем.Конструктор класса должен заполнять эти поля при создании объекта.
Внутри класса «Товар» написать метод, который выводит информацию об объекте в консоль.*/

public class Product {

    private String name;
    private String productionDate;
    private String manufacturer;
    private String countryOfOrigin;
    private double price;
    private boolean isReservedByCustomer;


    public Product(String name, String productionDate, String manufacturer,
                   String countryOfOrigin, double price, boolean isReservedByCustomer) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isReservedByCustomer = isReservedByCustomer;
    }


    public void displayProductInfo() {
        System.out.println("Информация о продукте:");
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + countryOfOrigin);
        System.out.println("Цена: " + price);
        System.out.println("Состояние бронирования покупателем: " + (isReservedByCustomer ? "Да" : "Нет"));
        System.out.println("------------------------");
    }


    public static void main(String[] args) {

        Product product1 = new Product(
                "Laptop",
                "2024, 5, 15",
                "HP",
                "China",
                1500,
                true
        );


        product1.displayProductInfo();


        Product product2 = new Product(
                "Smartphone",
                "2024, 3, 10",
                "Xiaomi",
                "China",
                499.99,
                false
        );


        product2.displayProductInfo();

        /*
    Создать массив из 5 товаров.Пример:
    вначале объявляем массив объектов
    Product[] productsArray = new Product[5];
    потом для каждой ячейки массива задаем объект
productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
    "Samsung Corp.", "Korea", 5599, true);
productsArray[1] = new Product(...);
...
productsArray[4] = new Product(...);
  */

        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.01.2025",
                "Apple Inc.", "USA", 4999, true);
        productsArray[2] = new Product("Xiaomi Mi 14", "10.12.2024",
                "Xiaomi Corporation", "China", 3599, false);
        productsArray[3] = new Product("Google Pixel 9", "05.11.2024",
                "Google LLC", "USA", 4199, true);
        productsArray[4] = new Product("Sony Xperia 1 VI", "20.03.2025",
                "Sony Corporation", "Japan", 4799, true);


        for (Product p : productsArray) {
            System.out.println(p.name + " - " + p.price + "$ - " + p.countryOfOrigin);
        }


    }



}