/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.paralelismo;

/**
 * @author 
 */
public class Paralelismo {

    public static void main(String[] args) {
        while(true) {
            Threads t1 = new Threads("T1");
            Threads t2 = new Threads("T2");
            Threads t3 = new Threads("T3");
            Threads t4 = new Threads("T4");
            Threads t5 = new Threads("T5");
            Threads t6 = new Threads("T6");
            Threads t7 = new Threads("T7");
            Threads t8 = new Threads("T8");
            
        
            t1.start();
            t2.start();
            t3.start();
            t4.start();
            t5.start();
            t6.start();
            t7.start();
            t8.start();
        }
    }
}
