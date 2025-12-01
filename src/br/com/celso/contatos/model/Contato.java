package br.com.celso.contatos.model;

import java.util.UUID;

public class Contato {

    public  String nome;
    public String email;
    public String telefone;
    public String id = UUID.randomUUID().toString();

    public String serializarContato(){
        String contatoSerializado = id + ";" + nome + ";" + email + ";" + telefone + "\n";
        return contatoSerializado;
    }
}
