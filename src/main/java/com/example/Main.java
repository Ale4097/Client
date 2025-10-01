package com.example;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnknownHostException, IOException{
        System.out.println("Hello world!");
        System.out.println("Inserisci");

        Scanner myObj = new Scanner(System.in);
        System.out.println("Inserisci l'ip del server");

        String ip = myObj.nextLine();
        System.out.println("Inserisci porta del server");
        int porta = myObj.nextInt();
        Socket mioSocket = new Socket(ip,porta);
    }
}