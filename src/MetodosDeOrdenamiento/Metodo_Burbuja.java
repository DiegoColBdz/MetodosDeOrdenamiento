package MetodosDeOrdenamiento;
import java.util.Scanner;
public class Metodo_Burbuja {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner (System.in);
		int nele;
		int auxiliar;
		
		System.out.println("Digite la cantidad de elementos del arreglo");
		nele = sc.nextInt();
		
		int arreglo [] = new int [nele];
		
		for (int i=0; i<nele; i++) {
			System.out.println((i+1)+".  Digite un numero cualquiera");
			arreglo[i]= sc.nextInt();
		}
		
		//Metodo burbuja
		for(int i=0; i<(nele-1) ; i++) {
			for(int j=0; j<(nele-1); j++) {
				if(arreglo[j] > arreglo[j+1]) {
					auxiliar = arreglo[j];
					arreglo [j] = arreglo[j+1];
					arreglo [j+1] = auxiliar;
				}
			}
		}
		System.out.print("Los numeros ordenados de forma ascendete son: ");
		for(int i=0; i<nele;i++) {
			System.out.print(arreglo[i]+ " ");
		}
		System.out.println();
		System.out.print("Los numeros ordenados de forma descendete son: ");
		for(int i=(nele-1);i>=0; i--) {
			System.out.print(arreglo[i]+ " " );
		}
		
	}

}
