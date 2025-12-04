package br.com.edvalmor;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import br.com.edvalmor.Car;

public class Garage <T extends Car>{
	
	private final List<T> cars = new ArrayList<>();
	
	public void adicionar(T car) {		
		cars.add(car);
	}
	
	public Boolean remover (T car) {
		return cars.remove(car);
	}
	
	public List<T> getCars() {
		return new ArrayList<>(cars);
	}
	
	public void limpar () {
		cars.clear();
	}
	
	public int tamanho() {
		return cars.size();
	}

}
