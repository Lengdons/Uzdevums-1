package projekts_atzimes;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Atzimes_draft {

		public static void main(String[] args) {
			int studC, critC;
			Scanner sc = new Scanner(System.in);
			DecimalFormat df = new DecimalFormat("0.#");
			
			do {
				System.out.println("Cik studentiem aprēķināsi gala vērtējumu?");
				while(!sc.hasNextInt()) {
					System.out.println("Cik studentiem aprēķināsi gala vērtējumu?");
					sc.next();
				}
				studC = sc.nextInt();
			}while(studC < 1);
			String[] stud = new String[studC];
			
			do {
				System.out.println("Norādi kritēriju skaitu");
				while(!sc.hasNextInt()) {
					System.out.println("Norādi kritēriju skaitu");
					sc.next();
				}
				critC = sc.nextInt();
			}while(critC < 1);
			String[] crit = new String[critC];
			int[] critW = new int[critC];
			int[][] critG = new int[studC][critC];
			double[] finalG = new double[studC];
			
			sc.nextLine();
			for(int i=0; i<stud.length; i++) {
				do {
					System.out.println("Ievadi " +(i+1)+". studenta vārdu");
					stud[i] = sc.nextLine().trim();
				}while(!stud[i].matches("^[\\p{L} ]+$"));
			}
			for(int i=0; i<crit.length; i++) {
				do {
					System.out.println("Ievadi"+(i+1)+". kritēriju");
					crit[i] = sc.nextLine().trim();
				}while(!crit[i].matches("^[\\p{L} ]+$"));
				
				System.out.println("Norādi kritērija: "+crit[i]+" svaru");
				while(!sc.hasNextInt()) {
					System.out.println("Norādi kritērija: "+crit[i]+" svaru");
					sc.next();
				}
				critW[i] = sc.nextInt();
				sc.nextLine();
			}
			
			for(int i=0; i<critG.length; i++) {
				for(int j=0; j<critG[i].length; j++) {
					do {
						System.out.println("Norādi "+stud[i]+
								" iegūto vērtējumu par kritēriju: "+crit[i]);
						sc.next();
					while(!sc.hasNextInt()) {
						System.out.println("Norādi "+stud[i]+
								" iegūto vērtējumu par kritēriju: "+crit[i]);
						
					}
					critG[i][j] = sc.nextInt();
					} while(critG[i][j]<0 || critG[i][j]>10);
				}
			}
			
			double result;
			for(int i=0; i<stud.length; i++) {
				result = 0;
				for(int j=0; j<crit.length; j++) {
					result += ((double)critW[j]/100)*critG[i][j];
				}
				finalG[i] = result;
			}
			sc.close();
			System.out.println("gala vērtējumi: ");
			for(int i = 0; i<stud.length; i++) {
				for(int j = 0; j<crit.length; j++) {
					System.out.println("Studenta"+stud[i]+
						" vērtējums par kritēriju "+crit[j]+" ir"+critG[i][j]+
						", kura svars ir "+critW[j]);
				}
				System.out.println(
						"Semestra vērtējums: "+df.format(finalG[i])+"balles"+
				"\n++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n");
			}
		}

	}

