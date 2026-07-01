/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prova_Javapoo.Pokemon;

/**
 *
 * @author Aluno
 */
public abstract class Pokemon {
    
    protected String Nome;

    public Pokemon(String Nome) {
        this.Nome = Nome;
    }
    
   public abstract void atacar();
    
}
