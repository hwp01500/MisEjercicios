package com.example;

import java.util.Random;

public class tiroRamdon {
    public static void main(String[] args) {
        Random r = new Random();

        int jugador = r.nextInt(1, 7);
        int ia = r.nextInt(1, 7);

        if (jugador == ia) {
            System.out.println("Empate");
        } else if (jugador > ia) {
            System.out.println("ganaste");
        } else {
            System.out.println("perdiste");
        }
    }
}
