package personagens;

import Exceptions.AtributoNuloException;
import Exceptions.NomeInvalidoException;

public class Mago extends Personagem {

        public Mago(String nome, Atributos atributos) throws NomeInvalidoException, AtributoNuloException {

            super(nome, atributos);
        }

        @Override
        public double calcularPoderCombate(){
            return ((this.atributos.getInteligencia() + this.atributos.getDestreza())/2f )*1.9;
        }
    
}
