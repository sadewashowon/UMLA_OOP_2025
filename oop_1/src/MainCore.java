import java.util.ArrayList;
import java.util.Scanner;

public class MainCore {

    static void main() {
        /**
         * User input 5
         * Outputnya
         * -
         * --
         * ---
         * ----
         * -----
         */
        System.out.println("Silahkan masukkan bilangan nilai n:");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        for(int i = 0; i < n; i++){
            for (int j = 0; j <= i; j++) {
                System.out.print("-");
            }
            System.out.println();
        }

        /**
         * User input 5
         * Outputnya
         * -----
         * ----
         * ---
         * --
         * -
         */
        for (int i = n; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("-");
            }
            System.out.println();
        }

        /**
         * User input 5
         * Outputnya
         * -----
         * -----
         * -----
         * -----
         * -----
         */
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("-");
            }
            System.out.println();
        }


        /**
         * User input KATAK
         * Outputnya
         * Sama nilai palindrom
         *
         * User input Joko
         * Outputnya
         * Tidak sama nilai palindrom (okoj)
         */
        String inputPalindrom = "Katak";
        int lengthPalindrom = inputPalindrom.length();
        String tempChar = "";
        for (int i = lengthPalindrom-1; i >= 0; i--) {
            tempChar += inputPalindrom.charAt(i);
        }

        if (inputPalindrom.equalsIgnoreCase(tempChar)){
            System.out.println("Sama nilai palindrom");
        } else {
            System.out.println("Tidak sama nilai palindrom ("+tempChar+")");
        }

//        System.out.println("Sistem Informasi Nilai Mahasiswa");
//        System.out.println("=============================");
//        // Array untuk Data Mahasiswa
//        ArrayList<Mahasiswa> dataMahasiswa = new ArrayList<>();
//        // For dan While
//        while (true) {
//            System.out.println("|||||||||||||||||||||");
//            System.out.println("1. Tambah Mahasiswa");
//            System.out.println("2. Hapus Mahasiswa");
//            System.out.println("3. Jumlah Mahasiswa");
//            System.out.println("4. Selesai");
//            Scanner scan = new Scanner(System.in);
//
//            int optionUser = scan.nextInt();
//            if (optionUser == 1){
//                System.out.println("Masukkan Nama Mahasiswa");
//                scan.nextLine();
//                String name = scan.nextLine();
//                String nim = scan.nextLine();
//                dataMahasiswa.add(new Mahasiswa(
//                        name, nim, 0, 0
//                ));
//            }
//            else if (optionUser == 2){}
//            else if (optionUser == 3){
//                System.out.println("Jumlah Mahasiswa: " + dataMahasiswa.size());
//            }
//            else if (optionUser == 4){
//                break;
//            }
//        }
    }

}
