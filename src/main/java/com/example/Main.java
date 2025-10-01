package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnknownHostException, IOException{
        System.out.println("Hello world!");

        Scanner myObj = new Scanner(System.in);
        System.out.println("Inserisci l'ip del server");

        String ip = myObj.nextLine();
        System.out.println("Inserisci porta del server");
        int porta = myObj.nextInt();
        Socket mioSocket = new Socket(ip,porta);
    
        BufferedReader in = new BufferedReader(new InputStreamReader(mioSocket.getInputStream()));
        PrintWriter out = new PrintWriter(mioSocket.getOutputStream(), true);
        
        System.out.println("Inserisci la stringa");

        Scanner myObj2 = new Scanner(System.in);
        String stringaDaINviare = myObj2.nextLine();
        out.println(stringaDaINviare);

        String strignaClient = in.readLine();
        System.out.println("La stringa ricevuta dal server e' " + strignaClient);
    
    
    }
}