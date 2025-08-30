package controller;

public class ThreadCorrida extends Thread {
	
	private int puloMax = 20;
	private int distancia = 100;
	private int[] posicao;
	private int sapo;
	
	public ThreadCorrida(int sapo, int[] posicao) {
		this.sapo = sapo;
		this.posicao = posicao;
	}

	@Override
	public void run() {
		corrida();
	}
	
	private void corrida() {
		int distanciaPerc = 0;
		int pulo;
		
		while (distanciaPerc < distancia) {
			pulo = (int) (Math.random() * puloMax + 1);
			distanciaPerc = distanciaPerc + pulo;
			
			try {
				Thread.sleep((long) (1000 * Math.random())); // Para ficar lento e simular um sapo, sabe?
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			System.out.println("Sapo " + sapo + " pulou " + pulo + " m, já percorreu " + distanciaPerc + " metros!");
			
			if (distanciaPerc >= distancia) {
				for (int i = 0 ; i < 5 ; i++) {
					if(posicao[i] == 0) {
						posicao[i] = sapo;
						System.out.println("Sapo " + sapo + " chegou em " + (i+1) + "° lugar!");
						break;
					}
				}
			}
		}
	}
}
