package datel17.interfaz;

import datel17.negocio.PerfilMedico;
import javax.swing.JOptionPane;

public class PruebaPerfilMedico {
    public static void main(String[] args) {

        PerfilMedico p1;
        String nombre, apellido, sexo;
        int diaNa, mesNa, anioNa;
        double altura, peso;

        nombre = JOptionPane.showInputDialog("Ingrese el nombre:");
        apellido = JOptionPane.showInputDialog("Ingrese el apellido:");
        sexo = JOptionPane.showInputDialog("Ingrese el sexo:");

        diaNa = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el día de nacimiento:"));
        mesNa = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes de nacimiento:"));
        anioNa = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año de nacimiento:"));

        altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura en cm (solo número):"));
        peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el peso en kg (solo número):"));

        p1 = new PerfilMedico(nombre, apellido, sexo, diaNa, mesNa, anioNa, altura, peso);

        JOptionPane.showMessageDialog(null,
                "Nombre: " + p1.getNombre() + " " + p1.getApellido() +
                        "\nSexo: " + p1.getSexo() +
                        "\nFecha de nacimiento: " + p1.getDiaNa() + "/" + p1.getMesNa() + "/" + p1.getAnioNa() +
                        "\nAltura: " + p1.getAltura() + " cm" +
                        "\nPeso: " + p1.getPeso() + " kg" +
                        "\nEdad: " + p1.calcularEdad() + " años" +
                        "\nFrecuencia cardiaca máxima: " + p1.frecuenciaMax() +
                        "\nFrecuencia cardiaca esperada mínima: " + String.format("%.2f", p1.frecuenciaMin()) +
                        "\nFrecuencia cardiaca esperada máxima: " + String.format("%.2f", p1.frecuenciaMaxEsperada()) +
                        "\nBMI: " + String.format("%.2f", p1.calcularBMI()) +
                        "\nClasificación: " + p1.clasificarBMI() +

                        "\n\nVALORES DE BMI" +
                        "\nBajo peso: menos de 18.5" +
                        "\nNormal: entre 18.5 y 24.9" +
                        "\nSobrepeso: entre 25 y 29.9" +
                        "\nObeso: 30 o más"
        );
    }
}