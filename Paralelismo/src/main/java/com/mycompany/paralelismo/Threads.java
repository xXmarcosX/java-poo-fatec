package com.mycompany.paralelismo;

import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Classe criada para gerar uma thread
 * @author 
 */
public class Threads extends Thread {
    int sleepTime;
    
    public Threads(String nome) {
        super(nome);
        sleepTime = (int) (Math.random() * 60000);
        
        System.out.println("A thread " + getName() + " vai dormir por " + sleepTime + " ms");
    }
    
    @Override
    public void run() {
        System.out.println("A thread " + getName() + " foi dormir...");
        
        try {
            Thread.sleep(sleepTime);
            System.err.print("\nA thread " + getName() + " ===> ACORDOU!!!");
        } catch (InterruptedException ex) {
            System.out.println("A thread " + getName() + " foi interrompida.");
        }
    }
}
