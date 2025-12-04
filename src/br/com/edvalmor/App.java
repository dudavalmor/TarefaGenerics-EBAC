package br.com.edvalmor;

public class App {
	public static void main(String[] args) {
		Garage<Car> garageCars = new Garage<>();
		
		garageCars.adicionar(new Toyota("Corola"));
		garageCars.adicionar(new Fiat("Uno"));
		garageCars.adicionar(new Renault("Kwid"));
		
		System.out.println("Carros na garagem: " + garageCars.tamanho());
		garageCars.getCars().forEach(System.out::println);
		
	}
}
