import java.util.Scanner;
public class forumlatihanperulangantunggal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Selamat Datang di warung enaak");

        double totalHarga = 0;
        String pesanLagi;

        do {
            System.out.println("\n--- Pilihan Menu ---");
            System.out.println("1. Sate");
            System.out.println("2. Pecel");
            System.out.println("3. Penyetan");
            System.out.print("Mau pesan apa? (1/2/3): ");
            String pesan = input.nextLine();

            double hargaItem = 0;

            switch (pesan) {
                case "1":
                    System.out.print("Varian sate apa? (ayam/kambing): ");
                    String varianSate = input.nextLine();
                    if (varianSate.equalsIgnoreCase("ayam")) {
                        System.out.println("Harga sate ayam: 1500/tusuk");
                        System.out.print("Mau pesan berapa tusuk? ");
                        int jumlah = input.nextInt();
                        input.nextLine(); // consume newline
                        hargaItem = 1500 * jumlah;
                        System.out.println("Total harga sate ayam: " + (int)hargaItem);
                    } else if (varianSate.equalsIgnoreCase("kambing")) {
                        System.out.println("Harga sate kambing: 3000/tusuk");
                        System.out.print("Mau pesan berapa tusuk? ");
                        int jumlah = input.nextInt();
                        input.nextLine(); // consume newline
                        hargaItem = 3000 * jumlah;
                        System.out.println("Total harga sate kambing: " + (int)hargaItem);
                    } else {
                        System.out.println("Varian sate tidak tersedia.");
                    }
                    break;
                case "2":
                    System.out.print("Lauk apa? (ayam/empal): ");
                    String varianPecel = input.nextLine();
                    if (varianPecel.equalsIgnoreCase("ayam")) {
                        System.out.println("Harga pecel ayam: 13.000");
                        System.out.print("Mau pesan berapa porsi? ");
                        int jumlah = input.nextInt();
                        input.nextLine(); // consume newline
                        hargaItem = 13000 * jumlah;
                        System.out.println("Total harga pecel ayam: " + (int)hargaItem);
                    } else if (varianPecel.equalsIgnoreCase("empal")) {
                        System.out.println("Harga pecel empal: 15.000");
                        System.out.print("Mau pesan berapa porsi? ");
                        int jumlah = input.nextInt();
                        input.nextLine(); // consume newline
                        hargaItem = 15000 * jumlah;
                        System.out.println("Total harga pecel empal: " + (int)hargaItem);
                    } else {
                        System.out.println("Lauk tidak tersedia.");
                    }
                    break;
                case "3":
                    System.out.println("Lauk apa?");
                    System.out.println("1. Tahu Tempe (5.000)");
                    System.out.println("2. Telur (7.000)");
                    System.out.println("3. Ayam (10.000)");
                    System.out.print("Pilih lauk (1/2/3): ");
                    String varianPenyetan = input.nextLine();
                    int hargaPenyetan = 0;
                    switch (varianPenyetan) {
                        case "1": hargaPenyetan = 5000; break;
                        case "2": hargaPenyetan = 7000; break;
                        case "3": hargaPenyetan = 10000; break;
                        default: System.out.println("Maaf, lauk tidak tersedia."); break;
                    }
                    if (hargaPenyetan > 0) {
                        System.out.print("Mau pesan berapa porsi? ");
                        int jumlah = input.nextInt();
                        input.nextLine(); // consume newline
                        hargaItem = hargaPenyetan * jumlah;
                        System.out.println("Total harga penyetan: " + (int)hargaItem);
                    }
                    break;
                default:
                    System.out.println("Maaf, pilihan menu tidak valid.");
                    break;
            }
            totalHarga += hargaItem;
            System.out.print("\nTotal belanja sementara: " + (int)totalHarga);
            System.out.print("\nMau pesan lagi? (ya/tidak): ");
            pesanLagi = input.nextLine();
        } while (pesanLagi.equalsIgnoreCase("ya"));

        System.out.println("\n--- Total Pembayaran ---");
        System.out.println("Total seluruh pembelian: " + (int)totalHarga);

        if (totalHarga > 0) {
            System.out.print("Apakah anda member? (ya/tidak): ");
            String member = input.nextLine();
            if (member.equalsIgnoreCase("ya")) {
                double akhir = totalHarga * 0.95; // 5% diskon
                System.out.println("Anda mendapatkan diskon 5%");
                System.out.println("Total yang harus dibayar: " + (int)akhir);
            } else {
                System.out.println("Anda tidak mendapatkan diskon");
                System.out.println("Total yang harus dibayar: " + (int)totalHarga);
            }
        }
        System.out.println("Terima kasih telah berbelanja!");
        input.close();
    }   
}