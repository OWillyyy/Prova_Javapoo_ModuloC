/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prova_Javapoo.RPG;

/**
 *
 * @author Aluno
 */
public class PersonagemRPG {
    
    String Nome;
    int Pontosdevida;

    public PersonagemRPG(String Nome, int Pontosdevida) {
        this.Nome = Nome;
        this.Pontosdevida = Pontosdevida;
    }

    public String getNome() {
        return Nome;
    }

    public int getPontosdevida() {
        Pontosdevida = 50;
        return Pontosdevida;
        
    }

    public void Receberdano (int dano){
        dano = 60;
        int Vidaatual = Pontosdevida - dano;
        System.out.println("Voce recebeu "+dano+" de dano");
        
        
        if(dano >  50){
            Vidaatual = 0;
            System.out.println(Nome+ " Morreu, Pontos de Vida atual: "+Vidaatual);
            
        }
        
        
    }
    
}
