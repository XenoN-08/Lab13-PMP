import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;
public class SalesAnalyzer {
    static class Sale {
        private String product;
        private String category;
        private double price;
        private int quantity;
        private LocalDate date;
        public Sale(String product, String category, double price, int quantity, LocalDate date) {
            this.product = product; this.category = category; this.price = price; this.quantity = quantity; this.date = date;
        }
        public String getProduct(){ return product; }
        public String getCategory(){ return category; }
        public double getPrice(){ return price; }
        public int getQuantity(){ return quantity; }
        public double getTotalAmount(){ return price * quantity; }
        @Override public String toString(){
            return String.format("%s (%s) %.2f x%d = %.2f", product, category, price, quantity, getTotalAmount());
        }
    }

    public static void main(String[] args){
        List<Sale> sales = generateSales(120);
        double total = sales.stream().mapToDouble(Sale::getTotalAmount).sum();
        System.out.printf("Всего продаж: %d, Общая сумма: %.2f\n", sales.size(), total);

        Map<String, Double> byCat = sales.stream()
            .collect(Collectors.groupingBy(Sale::getCategory, Collectors.summingDouble(Sale::getTotalAmount)));
        System.out.println("\nПродажи по категориям:");
        byCat.forEach((k,v) -> System.out.printf("%s: %.2f\n", k, v));

        String topProduct = sales.stream()
            .collect(Collectors.groupingBy(Sale::getProduct, Collectors.summingInt(Sale::getQuantity)))
            .entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse("Не найдено");
        System.out.println("\nСамый продаваемый товар: " + topProduct);

        System.out.println("\nТоп-5 самых дорогих продаж:");
        sales.stream().sorted(Comparator.comparingDouble(Sale::getTotalAmount).reversed()).limit(5).forEach(System.out::println);

        DoubleSummaryStatistics stats = sales.stream().mapToDouble(Sale::getPrice).summaryStatistics();
        System.out.println("\nСтатистика по ценам: мин=" + stats.getMin() + ", макс=" + stats.getMax() + ", ср=" + stats.getAverage());
    }

    private static List<Sale> generateSales(int n){
        Random r = new Random(0);
        String[] categories = {"Электроника","Одежда","Продукты","Книги"};
        String[][] products = {
            {"Ноутбук","Смартфон","Планшет","Наушники","Телевизор"},
            {"Футболка","Джинсы","Куртка","Кроссовки","Рубашка"},
            {"Хлеб","Молоко","Яйца","Сыр","Мясо"},
            {"Роман","Учебник","Комикс","Энциклопедия","Детектив"}
        };
        double[][] ranges = {{25000,120000},{2000,15000},{350,5000},{1500,8000}};
        List<Sale> res = new ArrayList<>();
        for (int i=0;i<n;i++){
            int ci = r.nextInt(categories.length);
            String cat = categories[ci];
            String prod = products[ci][r.nextInt(products[ci].length)];
            double p = ranges[ci][0] + (ranges[ci][1]-ranges[ci][0]) * r.nextDouble();
            int q = r.nextInt(5)+1;
            LocalDate d = LocalDate.now().minusDays(r.nextInt(30));
            res.add(new Sale(prod, cat, Math.round(p*100.0)/100.0, q, d));
        }
        return res;
    }
}