
package main;
import javax.swing.*;

import Metodo.Metodo;

public class main {
    public static void main(String args[]){
    
        Metodo m = new Metodo();
    
        int a = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero para somar"));
        int b = Integer.parseInt(JOptionPane.showInputDialog("Digite outro numero para somar"));
        
        int res = m.SomaNumeros(a, b);
        System.out.println("RESULTADO DA SOMA => " + res);
    
    
    }
}
