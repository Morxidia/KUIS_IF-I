/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package com.mycompany.jasakirimkita;

/**
 *
 * @author Praktikum
 */
public class DataKirimTidakValidException extends Exception {

    /**
     * Creates a new instance of <code>DataKirimTidakValidException</code>
     * without detail message.
     */
    public DataKirimTidakValidException() {
    }

    /**
     * Constructs an instance of <code>DataKirimTidakValidException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public DataKirimTidakValidException(String msg) {
        super(msg);
    }
}
