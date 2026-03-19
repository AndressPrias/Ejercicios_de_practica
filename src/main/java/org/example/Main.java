package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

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






    }
}
