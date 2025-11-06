/*Elias Mebratu
 * QuantumCoinToss.java
 * purpose: Simulate a quantum coin toss modeling a qubit measurment */

import java.util.Random;

public class QuantumCoinToss {
	static Random random = new Random();
	
	public static int measureQubit() {
		double probability = random.nextDouble();
		
		if(probability <0.5) {
			return 0;
		}else {}
		return 1;
		
	}
	public static void main(String[] args) {
		int trials = 15;
		int countZero = 0;
		int countOne = 0;
		
		System.out.println("Quantum Coin Toss Simulation:");
		System.out.println("---------------------------------------------");
		
		for(int i = 1;i<= trials;i++) {
			int result  = measureQubit();
			
			if(result == 0) {
				countZero++;
				System.out.println("Measurment " + i + " :|0⟩ collapse to zero state");
			}else {
				countOne++;
				System.out.println("Measurment " + i + " :|1⟩ collapse to one state");
			}
			
			
			
		}
		System.out.println("---------------------------------------------");
		System.out.println(" |0⟩ outcomes: " + countZero);
		System.out.println(" |1⟩ outcomes:  " + countOne);
		
		double probZero = (double)countZero / trials;
		double probOne = (double)countOne / trials;
		
		
		System.out.printf("Approx probality of |0⟩: %.2f%n",probZero);
		System.out.printf("Approx probality of |1⟩: %.2f%n",probOne);
		System.out.println("\n-> Each measurment represent a qubit collapsing randomly 0 or 1");
		
		
		
	}

}