package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*
        //Ejercicio #1 - mostrar un mensaje

        System.out.println("Hola, estoy aprendiendo lógica de programación");

        //Ejercicio #2 - pedir un nombre y saludar

        String nombre;

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su nombre:");
        nombre = sc.nextLine();

        System.out.println("Hola, " +  nombre);

        //Ejercicio #3 - sumar dos numeros

        int num1;
        int num2;

        System.out.println(nombre + " Introduzca el primer numero ");
        num1 = sc.nextInt();
        System.out.println(nombre + " Ahora introduzca el segundo numero ");
        num2 = sc.nextInt();

        int result = num1 + num2;
        System.out.println("La suma es " + result + ". Que te parecio " + nombre);

        //Ejercicio #4 - Saber si un número es mayor o menor que 10

        int num3;
        int num4 = 10;

        System.out.println(nombre + " Digita otro numero. ");
        num3 = sc.nextInt();

        if (num3 > num4) {
            System.out.println("El numero es mayor que 10");
            } else if (num3 < num4) {
            System.out.println("El numero es menor que 10");
            } else  {
            System.out.println("El numero es igual a 10");
        }


        //Ejercicio #5 - Saber si un número es par o impar

        int num5;
        int num6 = 2;

        System.out.println("Digita un numero para saber si es par o impar");
        num5 = sc.nextInt();

        if (num5 % num6 == 0) {
            System.out.println("El numero es par");
        } else{
            System.out.println("El numero es impar");
        }

        //Ejercicio #6 - Contar de 1 a 5

        int contador = 1;
        while (contador <= 5) {

            System.out.println("El numero es " + contador);
            contador++;
        }


        //ejercicio #7 - sumar 5 numeros ingresados por el usuario

        int suma = 0;
        int numero;
        Scanner input = new Scanner(System.in);

        System.out.println("digita 5 numeros, para realizar una suma ");

        for (int i = 0;i<5;i++){
            System.out.println("ingrese el numero " + (i+1) + ": " );
            numero = input.nextInt();
            suma = suma + numero;
        }
        System.out.println("el resultado de la suma es: " + suma);
        */

        //Ejercicio 8: Tabla de multiplicar de un número

        int numero;
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese el numero de la tabla a multiplicar");
        numero = sc.nextInt();

        System.out.println("TABLA DE MULTIPLICAR DEL "+ numero + ": ");

        for (int i = 0; i < 10; i++) {
            System.out.println(numero + " X " + i + " = " + numero * i);
        }











    }
}
