package Expos;

import javax.swing.*;

public class grupo2 {
    public void menu1() {
        String opci;
        System.out.println("Menu de Opciones: ");
        System.out.println("1.Pupusas: ");
        System.out.println("2.Baleadas: ");
        System.out.println("3.Pollo: ");
        String op= JOptionPane.showInputDialog("Eliga una opcion: ");
        switch (op){
            case "Pupusas":
                System.out.println("Producto Agregado");
                opci=JOptionPane.showInputDialog("Desea agregar bebida? (Si/No):");
                if(opci.equals("Si")){
                    System.out.println("Agregando bebida");
                    System.out.println("1.Pupusas");
                    System.out.println("2.Bebida: Si");
                }else{
                    System.out.println("Pedido Completo");
                    System.out.println("1.Pupusas");
                    System.out.println("2.Bebida: No");
                }
                break;
            case "Baleadas":
                System.out.println("Producto Agregado");
                opci=JOptionPane.showInputDialog("Desea agregar bebida? (Si/No):");
                if(opci.equals("Si")){
                    System.out.println("Agregando bebida");
                    System.out.println("1.Baleadas");
                    System.out.println("2.Bebida: Si");
                }else{
                    System.out.println("Pedido Completo");
                    System.out.println("1.Baledas");
                    System.out.println("2.Bebida: No");
                }
                break;
            case "Pollo":
                System.out.println("Producto Agregado");
                opci=JOptionPane.showInputDialog("Desea agregar bebida? (Si/No):");
                if(opci.equals("Si")){
                    System.out.println("Agregando bebida");
                    System.out.println("1.Pollo");
                    System.out.println("2.Bebida: Si");
                }else{
                    System.out.println("Pedido Completo");
                    System.out.println("1.Pollo");
                    System.out.println("2.Bebida: No");
                }
                break;
            default:
                System.out.println("Opcion incorrecta");
                break;
        }

    }

    public void menu2(){//menu de Montufar
        String letra= JOptionPane.showInputDialog("Ingresa una letra: ");
        letra=letra.toUpperCase();
        switch (letra){
            case "A":
                JOptionPane.showInputDialog(null,"Sobresaliente");
                break;
            case "B":
                JOptionPane.showInputDialog(null,"Buena");
                break;
            case "C":
                JOptionPane.showInputDialog(null,"Regular");
                break;
            case "D":
                JOptionPane.showInputDialog(null,"Deficiente");
                break;
            case "E":
                JOptionPane.showInputDialog(null,"Insatisfactorio");
                break;
            case "F":
                JOptionPane.showInputDialog(null,"Reprobado");
                break;
            default:
                JOptionPane.showInputDialog(null,"Opcion incorrecta");
                break;
        }
    }

    public void opera(){//Montufar\
        float n1= Float.parseFloat(JOptionPane.showInputDialog("Ingrese numero 1:"));
        float n2= Float.parseFloat(JOptionPane.showInputDialog("Ingrese numero 2:"));

        int opc= Integer.parseInt(JOptionPane.showInputDialog("opciones\n1.suma\n2.resta\n3.Multiplicacion\4.Division\nOpcion:"));
        switch (opc){
                case 1:
                    JOptionPane.showMessageDialog(null,"Resultado es:"+(n1+n2));
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null,"Resultado es:"+(n1-n2));
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null,"Resultado es:"+(n1*n2));
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null,"Resultado es:"+(n1/n2));
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opcion incorrecta");
                    break;
        }
    }
}
