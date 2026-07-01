/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prova_Javapoo.Pokemon;

/**
 *
 * @author Aluno
 */
public class Tipoagua extends Pokemon{

    public Tipoagua(String Nome) {
        super(Nome);
    }

    @Override
    public void atacar() {
        System.out.println(Nome+ "Usou Jato de Agua");
        
    }
    
}
