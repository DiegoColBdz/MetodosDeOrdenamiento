package MetodosDeOrdenamiento;
import java.util.Scanner;
public class Metodo_Insercion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner (System.in);
		int nele;
		
		
		System.out.println("Digite la cantidad de elementos del arreglo");
		nele = sc.nextInt();
		
		int arreglo [] = new int [nele];
		for(int i=0; i<nele;i++) {
			System.out.println((i+1)+". Digite un numero cualquiera");
			arreglo[i] = sc.nextInt();
		}
		
		//Metodo de insercion
		int p;
		int auxiliar;
		for(int i=0; i<nele;i++) {
			p =i;
			auxiliar = arreglo[i];
			while((p>0) && (arreglo[p-1] > auxiliar)) {
				arreglo[p] = arreglo[p-1];
				p--;
			}
			arreglo[p] = auxiliar;
		}{
		System.out.print("Los numeros ordenados de forma ascendete son: ");
		for(int i=0; i<nele;i++) {
			System.out.print(arreglo[i]+" ");
		}
		System.out.println();
		System.out.print("Los numero ordenados de forma descendete son: ");
		for(int i=(nele-1);i>=0;i--) {
			System.out.print(arreglo[i]+" ");
		}
	}
	}
}
