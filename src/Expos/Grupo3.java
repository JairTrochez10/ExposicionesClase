package Expos;

import javax.swing.*;
import java.util.Scanner;

public class Grupo3 {
    public void tabla(){
        int n1;
        n1= Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero: "));
        for(int j=0;j<=10;j++){
            System.out.println(n1+" * "+j+" = "+n1*j);
        }
    }
    public void reto(){
        String Fiz="Fizz";
        String Buz="Buzz";
        for(int i=0;i<=100;i++){
            if(i%3==0 && i%5==0){
                System.out.println(Fiz+Buz);
            }
            else if(i%3==0){
                System.out.println(Fiz);
            }else if(i%5==0) {
                System.out.println(Buz);
            }
            else{
                System.out.println(i);
            }
        }
    }
    public void promedio(){
        Scanner entra=new Scanner(System.in);
        float notas,sum=0,prom;
        for(byte i=0;i<5;i++){
            System.out.println("Ingrese nota "+(i+1)+" :");
            notas=entra.nextFloat();
            sum+=notas;
        }
        prom=sum/5;
        if(prom>=70){
            System.out.println("Aprobado");
        }
        else{
            System.out.println("Reprobado");
        }
    }

    public void pares(){
        int pares=0,impares=0;
        for(int i=0;i<=10;i++){
            if(i%2==0){
                pares++;
            }
            else{
                impares++;
            }
        }
        System.out.println("Numeros Pares: "+pares);
        System.out.println("Numeros Impares: "+impares);
    }
}
