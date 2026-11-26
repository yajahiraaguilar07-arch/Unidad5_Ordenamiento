package Metodos_de_ordenamiento;

public class Main {

    public static void main(String[] args) {

        int[] numerosQuick = {45, 12, 89, 3, 27, 65, 8, 34};
        int[] numerosShell = {45, 12, 89, 3, 27, 65, 8, 34};

        System.out.println("===== QUICK SORT =====");
        System.out.println("Arreglo original:");
        QuickSort.imprimirArreglo(numerosQuick);

        QuickSort.ordenar(numerosQuick);

        System.out.println("Arreglo ordenado:");
        QuickSort.imprimirArreglo(numerosQuick);

        System.out.println();

        System.out.println("===== SHELL SORT =====");
        System.out.println("Arreglo original:");
        ShellSort.imprimirArreglo(numerosShell);

        ShellSort.ordenar(numerosShell);

        System.out.println("Arreglo ordenado:");
        ShellSort.imprimirArreglo(numerosShell);
    }
}
