/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jasakirimkita;

import java.util.Scanner;

/**
 *
 * @author Praktikum
 */
public class JasaKirimKita {
    
    public static void main(String[] args) throws DataKirimTidakValidException {
        ListPengiriman dataKirim = new ListPengiriman();
        String inputMenu;
        Scanner scanner = new Scanner(System.in);
        
        do{
            System.out.println("1. Tambah Pengiriman");
            System.out.println("2. keluar");
            System.out.print("Pilih Menu : ");
            inputMenu = scanner.nextLine();
            if(inputMenu.equals("1")){
                try{
                    dataKirim.add(); 
                }
                catch(DataKirimTidakValidException e){
                    System.out.println(e.getMessage());
                }
            }
        }
        while(!inputMenu.equals("2"));
        dataKirim.printData();
    }
}
