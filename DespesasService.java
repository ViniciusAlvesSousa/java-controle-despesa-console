import java.math.BigDecimal;
import java.util.List;

public class DespesasService {
    DespesasRepository repository = new DespesasRepository();

    public String adicionar(int id, String descricao, String valor, int tipoCodigo) {
        if (repository.findById(id) == null) {
            try {
                CategoriaDespesa tipo = CategoriaDespesa.fromCodigo(tipoCodigo);

                repository.add(new Despesas(id, descricao, valor, tipo));
                return "Cadastrado com sucesso";
            } catch (IllegalArgumentException e) {
                return "Erro: Categoria inexistente";
            }
        }

        return "Id já existente";
    }

    public List<Despesas> listar() {
        return repository.listarTodos();
    }

    public BigDecimal gastoTotal() {
        return repository.calcGastoTotal();
    }

    public BigDecimal gastoCategoria(int tipo) {
         try {
            CategoriaDespesa categoria = CategoriaDespesa.fromCodigo(tipo);
            return repository.calcGastoCategoria(categoria);
        } catch (IllegalArgumentException e) {
            return BigDecimal.ZERO;
        }
    }

    public String deletar(int id) {
        if (repository.findById(id) == null) {
            return "Id inexistente";
        }
        repository.deletar(id);
        return "Excluido com sucesso";
    }
}