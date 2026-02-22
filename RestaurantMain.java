import java.util.Scanner;

public class RestaurantMain {
    public static void main(String[] args){
        Restaurant menu = new Restaurant();

        menu.tambahMenuMakanan("0. Nasi Goreng",22000, 15);
        Restaurant.nextId();
        menu.tambahMenuMakanan("1. Nasi Liwet",25000, 3);
        Restaurant.nextId();
        menu.tambahMenuMakanan("2. Mie Goreng",18000, 6);
        Restaurant.nextId();
        menu.tambahMenuMakanan("3. Es Jeruk",22000, 6);
        Restaurant.nextId();        
        menu.tambahMenuMakanan("4. Es Buah",22000, 12);
        Restaurant.nextId();        
        menu.tambahMenuMakanan("5. Kopi Susu",22000, 8);
        Restaurant.nextId();
        menu.tambahMenuMakanan("6. French Fries",22000, 5);
        Restaurant.nextId();

        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== DAFTAR MENU ===");
        menu.tampilMenuMakanan();

        System.out.println("\n=== PESAN MENU ===");
        System.out.println("\nMenu yang ingin dipesan: ");  
        int index = sc.nextInt();
        System.out.println("\nJumlah pesanan: ");  
        int jml = sc.nextInt();

        System.out.println();  
        menu.pesanMenu(index, jml);

        sc.close();
    }
}
