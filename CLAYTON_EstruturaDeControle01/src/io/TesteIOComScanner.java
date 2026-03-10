package io;

import java.util.Scanner;

public class TesteIOComScanner {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Digite seu nome:");
		String name=sc.next();
		System.out.println("Ola " +name+ "!");
		
		sc.close();
	}

}
