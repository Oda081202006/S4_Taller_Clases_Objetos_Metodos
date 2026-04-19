package datel14.interfaz;

import datel14.negocio.Fecha;
import javax.swing.JOptionPane;

public class PruebaFecha {
    public static void main(String[] args) {
        int mes, dia, anio;
        Fecha f1;

        mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes:"));
        dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el día:"));
        anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año:"));

        f1 = new Fecha(mes, dia, anio);

        JOptionPane.showMessageDialog(null, "La fecha es: " + f1.mostrarFecha());
    }
}