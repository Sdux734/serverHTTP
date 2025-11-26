package com.example;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {

        ServerSocket MioServerSocket = new ServerSocket(3000);  //creo una socket che stia in ascolto sulla porta 3000
        Socket s = MioServerSocket.accept();    //fo in modo che la mia socket entri nella modalita ascolto
        System.out.println("qualcuno si e' collegato");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        
        String line = in.readLine();
        System.out.println(line);
        String header = "";
        String[] a = line.split(" ");
        String path = a[1];

        do{
            header = in.readLine();
            System.out.println(header);
        }while(!header.isEmpty());

        if(path.equals("/nome")){
            String body = "<body>ciao davide</body>";
            out.println("HTTP/1.1 200 OK");
            out.println("Content-type: text/html");
            out.println("Content-Lenght: " + body.length());
            out.println("");
            out.println(body);
        }
        else{
            String body = "<body>pagina non trovata</body>";
            out.println("HTTP/1.1 404 NOT FOUND");
            out.println("Content-type: text/html");
            out.println("Content-Lenght: " + body.length());
            out.println("");
            out.println(body);
        }
        

        

        MioServerSocket.close();

    }
}