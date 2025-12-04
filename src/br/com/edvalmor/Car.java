package br.com.edvalmor;

public abstract class Car {
	
	private final String modelo;
	
    public Car(String modelo) {
        this.modelo = modelo;
    }

	public String getModelo() {
		return modelo;
	}


	@Override
	public String toString() {
		return getClass().getSimpleName() + " - Modelo: " + modelo; 
	}
	
	

}
