package br.com.celso.contatos;

import br.com.celso.contatos.model.Contato;
import br.com.celso.contatos.repository.ContatoRepository;

public class ContatosApp {
    public static void main(String[] args) {
        System.out.println("Contatos");

        Contato c1 = new Contato();
        c1.nome = "Yasmin";
        c1.email = "yasmin@gmail.com";
        c1.telefone = "(11)94435-0922";
        System.out.println(c1.id);

        Contato c2 = new Contato();
        c2.nome = "Chaves";
        c2.email = "chaves@gmail.com";
        c2.telefone = "(11)92355-0762";
        System.out.println(c2.id);

        ContatoRepository cr = new ContatoRepository();
        cr.contato = c1;
        cr.gravar();

        cr.contato = c2;
        cr.gravar();
    }
}
