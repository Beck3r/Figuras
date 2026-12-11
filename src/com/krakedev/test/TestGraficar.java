package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;

public class TestGraficar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Graficador graficador = new Graficador();
        Figura figura = new Figura("Figura", "Blanco");
        Cuadrado cuadrado = new Cuadrado("Cuadrado", "Rojo",4);
        Rectangulo rectangulo = new Rectangulo("Rectangulo", "Azul",6,5);

        graficador.graficar(figura);
        graficador.graficar(cuadrado);
        graficador.graficar(rectangulo);
	}

}
