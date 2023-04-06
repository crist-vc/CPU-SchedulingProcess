package Simulador;

import javax.swing.table.DefaultTableModel;

public class TablaFCFS {
    DefaultTableModel tbl = new DefaultTableModel();
    String [] datos = new String [3];
    {
        tbl.addColumn("Process ID");
        tbl.addColumn("Arribe Time");
        tbl.addColumn("Burst Time");
    }
    
    public void TBL(String ID, String Arribe, String Burst){
        tbl.setRowCount(0);
        for(int j = 0; j < 10; j++){
            for(int i = 0; i <datos.length; i++){
            datos[i] = ID;
            datos[i+1] = Arribe;
            datos[i+2] = Burst;
            break;
            }
            tbl.addRow(datos);
        }
        
    }
}
