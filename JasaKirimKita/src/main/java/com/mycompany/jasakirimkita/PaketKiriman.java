/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jasakirimkita;

/**
 *
 * @author Praktikum
 */
public abstract class PaketKiriman {
    public String namaPaket;
    public Integer ongkirDasar;
    public Integer hargaPaket;
    
    public abstract Integer hitungTotalHarga();
    public abstract String getType();
}
