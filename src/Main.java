import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        List<Integer> listaNumeros = pedirDiezNumeros();
        mostrarLista(ordenarNumeros(listaNumeros));
    }

    public static List<Integer> pedirDiezNumeros(){
        List<Integer> listaNumeros = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
           int numero = pedirEntero("Introduce un número:");
           listaNumeros.add(numero);
        }
        return listaNumeros;
    }

    public static int pedirEntero(String msj){
        boolean correcto = false;
        int numero = 0;
        do {
            try{
                System.out.println(msj);
                numero = sc.nextInt();
                correcto = true;
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }while(!correcto);
        return numero;
    }


    public static List<Integer> ordenarNumeros(List<Integer> listaNumeros){
        List<Integer> listaOrdenados = new ArrayList<>();
        int tamanioLista = listaNumeros.size();
        for (int i = 0; i < (listaNumeros.size() / 2); i++){
            listaOrdenados.add(listaNumeros.get(tamanioLista -1));
            listaOrdenados.add(listaNumeros.get(i));
            tamanioLista--;
        }
        return listaOrdenados;
    }

    public static void mostrarLista(List<Integer> listaNumeros){
        for(Integer numero : listaNumeros){
            System.out.println(numero);
        }
    }

}