package br.fiap.conexao;

import br.fiap.modelo.Categoria;
import br.fiap.modelo.CategoriaDAO;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //System.out.println(Conexao.conectar());
        CategoriaDAO dao = new CategoriaDAO();
//        Categoria categoria = new Categoria(4L, "gasolina");
//        dao.inserir(categoria);
        List<Categoria> categorias = dao.listar();

        for(Categoria c : categorias){
            System.out.println("ID: "+ c.getId() + " | Categoria: "+ c.getCategoria());
        }

    }
}
