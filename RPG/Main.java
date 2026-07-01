/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prova_Javapoo.RPG;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
    public class Main {
    public static void main(String[] args) {
    Scanner teclado = new Scanner (System.in);
        
        PersonagemRPG p1 = new PersonagemRPG ("Cavaleiro", 50);
    
        System.out.println("Seu personagem: "+p1.Nome+ " tem 50 pontos de vida");
        int Pontosdevida = 50;
        
        System.out.println("Orc ataca voce!");
        
        p1.Receberdano(Pontosdevida);
        
    }
    
}
