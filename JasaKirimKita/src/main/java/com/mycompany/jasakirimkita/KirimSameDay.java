/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jasakirimkita;

/**
 *
 * @author Praktikum
 */
public class KirimSameDay extends PaketKiriman implements DiskonOngkir {
    
    public KirimSameDay(Integer ongkirDasar, Integer hargaPaket) {
        super.namaPaket = "Kirim SameDay";
        super.ongkirDasar = ongkirDasar;
        super.hargaPaket = hargaPaket;
    }

    @Override
    public Integer hitungTotalHarga() {
        return (super.ongkirDasar - this.hitungDiskon(super.ongkirDasar)) + 10000;
    }

    @Override
    public Integer hitungDiskon(int ongkirDasar) {
        if (hargaPaket >= 30000) {
            return Integer.min(super.ongkirDasar, 40000);
        } else {
            return 0;
        }
    }
    
    @Override
    public String getType() {
        return super.namaPaket;
    }
    
    @Override
    public void cetakInfoDiskon() {
        if (this.hargaPaket >= 30000) {
            Integer Diskon = this.hitungDiskon(this.ongkirDasar);
            System.out.println("Diskon Ongkir : Diskon Rp " + Diskon + ", Bayar Ongkos Kirim Rp. " + this.hitungTotalHarga());
        } else {
            System.out.println("Diskon Ongkir : tidak memenuhi syarat diskon");
        }
    }
}
