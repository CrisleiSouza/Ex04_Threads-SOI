package view;

import controller.ThreadCorrida;

public class Main {
	public static void main (String[] args) {
		int[] posicao = new int[5];
		
		for (int i = 1 ; i < 6 ; i++) {
			ThreadCorrida t = new ThreadCorrida(i, posicao);
			t.start();
		}
	}
}
