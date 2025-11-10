import java.util.Scanner;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        float price;
        float taxAmout = 18f;
        Scanner input = new Scanner(System.in);
        System.out.println("Fiyat bilgisi giriniz: ");
        price = input.nextInt();
        price += price * taxAmout / 100f;
        System.out.println("KDV dahil fiyatı: " + price);
    }

}