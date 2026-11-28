package com.krakedev.demo;

public class ProcuctoTest {
	public class TestProducto {

	    public static void main(String[] args) {
	        Producto producto = new Producto(101, "Café de Otavalo");

	        producto.setDescripcion("Café molido de 500 gramos");
	        producto.setPeso(0.5);

	        System.out.println("Código: " + producto.getCodigo());
	        System.out.println("Nombre: " + producto.getNombre());
	        System.out.println("Descripción: " + producto.getDescripcion());
	        System.out.println("Peso: " + producto.getPeso() + " kg");
	    }
	}
}

		


	

