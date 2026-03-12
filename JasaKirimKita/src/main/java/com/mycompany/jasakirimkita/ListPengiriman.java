/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jasakirimkita;
import java.util.HashMap;
import java.util.Scanner;
/**
 *
 * @author Praktikum
 */
public class ListPengiriman {
    HashMap<Pengirim, PaketKiriman> dataPengiriman;
    Integer idSerial;

    public ListPengiriman() {
        this.dataPengiriman = new HashMap<>();
        this.idSerial = 1;
    }
    
    public void add() throws DataKirimTidakValidException{
        String namaPengirim, inputPaket, inputOngkir, inputJenisKirim;
        Integer hargaPaket, hargaOngkir;
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("---------------Data Pengirim-------------------");
        System.out.print("Nama : ");
        namaPengirim = scanner.nextLine();
        
        System.out.println("---------------Data Paket-------------------");
        System.out.print("Harga Paket : ");
        inputPaket = scanner.nextLine();
        try{
            hargaPaket = Integer.parseInt(inputPaket);
            if(hargaPaket < 0){
                throw new DataKirimTidakValidException("Harga paket tidak boleh kurang dari 0");
            }
        }
        catch(NumberFormatException e){
            throw new DataKirimTidakValidException("Harga paket tidak boleh kurang dari 0");
        }   
        
        System.out.print("Ongkos Kirim Dasar : ");
        inputOngkir = scanner.nextLine();
        try{
            hargaOngkir = Integer.parseInt(inputOngkir);
            if(hargaOngkir < 0){
                throw new DataKirimTidakValidException("Harga Ongkos Kirim tidak boleh kurang dari 0");
            }
        }
        catch(NumberFormatException e){
            throw new DataKirimTidakValidException("Harga Ongkos Kirim tidak boleh kurang dari 0");
        }   
        
        System.out.print("Jasa Kirim (1. Reguler / 2.Express / 3.sameDay) : ");
        inputJenisKirim = scanner.nextLine();
        if(inputJenisKirim.equals("1")){
            this.dataPengiriman.put(new Pengirim(("P"+String.format("%03d", this.idSerial)), namaPengirim), new KirimRegular(hargaOngkir, hargaPaket));
        }
        else if(inputJenisKirim.equals("2")){
            this.dataPengiriman.put(new Pengirim(("P"+String.format("%03d", this.idSerial)), namaPengirim), new KirimEkspres(hargaOngkir, hargaPaket));
        }
        else if(inputJenisKirim.equals("3")){
            this.dataPengiriman.put(new Pengirim(("P"+String.format("%03d", this.idSerial)), namaPengirim), new KirimSameDay(hargaOngkir, hargaPaket));
        }
        else{
            throw new DataKirimTidakValidException("Jenis Paket tidak tersedia");
        }
        
        this.idSerial++;
    }
    
    public void printData(){
        this.dataPengiriman.forEach((Pengirim, PaketKiriman) -> {
            System.out.println("-------------------------------------");
            System.out.println("Nama : " + Pengirim.getNama());
            
            if(PaketKiriman instanceof KirimRegular){
                System.out.println("Paket : " + ((KirimRegular) PaketKiriman).getType());
                System.out.println("Total Ongkir : Rp." + ((KirimRegular) PaketKiriman).hitungTotalHarga());
                ((KirimRegular) PaketKiriman).cetakInfoDiskon();
            }
            else if(PaketKiriman instanceof KirimEkspres){
                System.out.println("Paket : " + ((KirimEkspres) PaketKiriman).getType());
                System.out.println("Total Ongkir : Rp." + ((KirimEkspres) PaketKiriman).hitungTotalHarga());
                ((KirimEkspres) PaketKiriman).cetakInfoDiskon();
            }
            else if(PaketKiriman instanceof KirimSameDay){
                System.out.println("Paket : " + ((KirimSameDay) PaketKiriman).getType());
                System.out.println("Total Ongkir : Rp." + ((KirimSameDay) PaketKiriman).hitungTotalHarga());
                ((KirimSameDay) PaketKiriman).cetakInfoDiskon();
            }

        });
        
    }
}
