package br.com.celso.contatos;

import br.com.celso.contatos.model.Contato;
import br.com.celso.contatos.repository.ContatoRepository;

import java.util.Scanner;

public class ContatosApp {
    public static void main(String[] args) {
        System.out.println("Contatos");

//        Scanner sc = new Scanner(System.in);

//        Contato c1 = new Contato();
//        System.out.print("Nome: ");
//        c1.nome = sc.nextLine();

//        System.out.print("Email: ");
//        c1.email = sc.nextLine();

//        System.out.print("Telefone: ");
//        c1.telefone = sc.nextLine();

//        System.out.println(c1.id);

        ContatoRepository cr = new ContatoRepository();
        cr.listarContatos();
//        cr.contato = c1;
//        cr.gravar();
    }
}
