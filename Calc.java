package Controller;

import OrdenaVet.OrdenacaoController;

public class Calc {

	public Calc() {
		super ( );
	}
	
	public void operacao(int [] vetor, int inicio, int fim) {
		OrdenacaoController ordenacaocontroller = new OrdenacaoController();
		 int [] resultado = ordenacaocontroller.MergeSort(vetor,inicio,fim);
		for (int valor : resultado) {
		    System.out.print(valor + " ");
		}
	}
	
//	public void operacao(int [] vetor) {
//		OrdenacaoController ordenacaocontroller = new OrdenacaoController();
//		 int [] resultado = ordenacaocontroller.BubbleSort(vetor);
//		for (int valor : resultado) {
//		    System.out.print(valor + " ");
//		}
//	}
}

