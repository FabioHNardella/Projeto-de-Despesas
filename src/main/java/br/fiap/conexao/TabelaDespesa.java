package br.fiap.conexao;

import br.fiap.modelo.Categoria;
import br.fiap.modelo.Despesa;
import br.fiap.modelo.DespesaDAO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TabelaDespesa {
    public static void main(String[] args) {
        DespesaDAO dao = new DespesaDAO();
        DateTimeFormatter mascara = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        Despesa despesa = new Despesa(103L, "monster para assistir aula de java", 55.00, LocalDate.parse("21/08/2025", mascara), new Categoria(3L, ""));
        dao.inserir(despesa);

        List<Despesa> despesas = dao.listar();

        for(Despesa d : despesas){
            System.out.println("ID_Despesa: "+ d.getId() + " | Descricao: "+ d.getDescricao() + " | Valor: "+ d.getValor() + " | Data: "+ d.getData()+ " | ID_Categoria: "+ d.getCategoria().getId());
        }
    }
}
