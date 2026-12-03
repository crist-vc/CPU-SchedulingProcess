/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Paginacion;

import java.text.DecimalFormat;

public class Main {
  
    public static void main(String[] args)
    {
    int f=0;
    
    String secuencia="0";
    int marco=3;
    
    Fifo fif=new Fifo(marco);
        for(int i=0;i<secuencia.length();i++)
        {
            fif.Insertar(secuencia.charAt(i));
            if(i<10)
            {
            System.out.println(" "+fif.Imprimir()+"   "+i);
            }else{
            System.out.println(" "+fif.Imprimir()+"   "+i);
            }
            f++;
        }
        
        
        
        
        
        //nuemro de fallas
        double NF=fif.conta()+marco;
        //nuemro de fallas en porcentaje 
        double FF=NF/f;
        
        double FF1 = Redondear(FF);
        
        double ff=(1-FF1)*100;
        
        
        int nf=(int)NF;
        
        int r = (int)ff;
        System.out.println("===================================");
        System.out.println("NUMERO DE FALLAS = "+nf);
        System.out.println("FF               = "+FF1);
        System.out.println("RENDIMIENTO      = "+r+" %");
    }
    public static double Redondear(double numero)
    {
       return Math.rint(numero*100)/100;
    }
}
