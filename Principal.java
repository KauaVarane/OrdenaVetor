package View;

import Controller.Calc;

public class Principal {

	public static void main(String[] args) {
		Calc calc = new Calc ();
//      # Merge Sort		
		int [] vetor = { 74, 20, 74, 87, 81, 16, 25, 99, 44, 58 }; 
//		int [] vetor = { 44, 43, 42, 41, 40, 39, 38, }; 
//		int [] vetor = { 101, 102, 103, 125, 124, 123, 104, 105, 106, 122 }; 
		int inicio = 0; 
		int fim = vetor.length-1;
		calc.operacao(vetor, inicio, fim) ;
		
		
	
//      # Bubble Sort		
//		int [] vetor = { 74, 20, 74, 87, 81, 16, 25, 99, 44, 58 }; 
//		int [] vetor = { 44, 43, 42, 41, 40, 39, 38, }; 
//		int [] vetor = { 101, 102, 103, 125, 124, 123, 104, 105, 106, 122 }; 
//		calc.operacao(vetor) ;
	}
}
