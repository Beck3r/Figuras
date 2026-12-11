package com.krakedev.figuras;

public class Triangulo extends Figura{
	
	private double base;
    private double altura;
    private int lado1;
    private int lado2;
    private int lado3;

    public Triangulo(String nombre, String color) {
        super(nombre, color);
    }

    public Triangulo(String nombre, String color, double base, double altura, int lado1, int lado2, int lado3) {
        super(nombre, color);
        this.base = base;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    @Override
    public int calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }
}
