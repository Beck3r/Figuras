package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestGraficar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Graficador graficador = new Graficador();
        //Figura figura = new Figura("Figura", "Blanco");
        Figura cuadrado = new Cuadrado("Cuadrado", "Rojo",4);
        Figura rectangulo = new Rectangulo("Rectangulo", "Azul",6,5);
        Figura trianguloRectangulo = new TrianguloRectangulo("TrianguloRectangulo", "Amarillo", 3, 4);
        Figura hexagono = new Hexagono("Hexagono", "Morado", 6);
        
        //graficador.graficar(figura);
        graficador.graficar(cuadrado);
        graficador.graficar(rectangulo);
        graficador.graficar(trianguloRectangulo);
        graficador.graficar(hexagono);
	}

}
