/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prova_Javapoo.Pokemon;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
    public class Main {
    public static void main(String[] args) {
    Scanner teclado = new Scanner (System.in);
      
    tipofogo meupokemon;
    Tipoagua meupokemon2;
        
        System.out.println("Digite o nome do seu Pokemon:");
        String Nome = teclado.nextLine();
        
        System.out.println("Selecione o tipo do seu Pokemon:");
        System.out.println("1. Tipo Fogo");
        System.out.println("2. Tipo Agua");
        int op = teclado.nextInt();
        
        switch (op){
            
            case 1:
            meupokemon = new tipofogo(Nome);
            meupokemon.atacar();
            break;
            
            case 2:
            meupokemon2 = new Tipoagua(Nome);
            meupokemon2.atacar();
            break;
        
        }
            
       
        
    }
    
}
