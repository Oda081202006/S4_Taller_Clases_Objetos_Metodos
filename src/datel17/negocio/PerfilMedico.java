package datel17.negocio;

public class PerfilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int diaNa;
    private int mesNa;
    private int anioNa;
    private double altura; //cm
    private double peso; //kg

    public PerfilMedico(String nombre, String apellido, String sexo, int diaNa, int mesNa, int anioNa, double altura, double peso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.diaNa = diaNa;
        this.mesNa = mesNa;
        this.anioNa = anioNa;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getDiaNa() {
        return diaNa;
    }

    public void setDiaNa(int diaNa) {
        this.diaNa = diaNa;
    }

    public int getMesNa() {
        return mesNa;
    }

    public void setMesNa(int mesNa) {
        this.mesNa = mesNa;
    }

    public int getAnioNa() {
        return anioNa;
    }

    public void setAnioNa(int anioNa) {
        this.anioNa = anioNa;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    public int calcularEdad() {
        return 2026 - anioNa;
    }
    public int frecuenciaMax() {
        return 220 - calcularEdad();
    }
    public double frecuenciaMin() {
        return frecuenciaMax() * 0.50;
    }

    public double frecuenciaMaxEsperada() {
        return frecuenciaMax() * 0.85;
    }
    public double calcularBMI() {
        double alturaMetros = altura / 100;
        return peso / (alturaMetros * alturaMetros);
    }
    public String clasificarBMI() {
        double bmi = calcularBMI();

        if (bmi < 18.5)
            return "Bajo peso";
        else if (bmi < 25)
            return "Normal";
        else if (bmi < 30)
            return "Sobrepeso";
        else
            return "Obeso";
    }
}
