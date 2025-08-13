package com.mycompany.menumakanan;
import java.util.Scanner;
public class MenuMakanan {
    public static void main(String[] args) {
     Scanner masuk = new Scanner (System.in);
     boolean lanjut = true;
    while (lanjut){
     String menu = null;
     int pilihan, harga=0,porsi;
        System.out.println("---Menu makanan---");
        System.out.println("1. Bakso\n2. Mie ayam\n3. Rujak\n4 Keluar");
        System.out.print("Pilihan : ");
        pilihan = masuk.nextInt();
        if(pilihan==1){
            menu = "Bakso";
            harga = 8000;
        }else if(pilihan==2){
            menu = "Mie ayam";
            harga = 9000;
        }else if (pilihan==3){
            menu = "Rujak";
            harga = 6000;
        }else if (pilihan == 4){
            lanjut = false;
            System.out.println("Terima kasih telah pesan!");
            continue;
        }
        if(menu == null){
            System.out.println("Pilihan salah");
            continue;
        }else{
             System.out.print("Jumlah porsi : ");
        porsi = masuk.nextInt();
        System.out.println("============");
        System.out.println("Menu dipesan : ");
        System.out.println(menu+" - Rp."+harga+"/porsi");
        harga = harga * porsi;
        System.out.println("Total harga : Rp. " + harga);

        }
    }
    masuk.close();
}
}