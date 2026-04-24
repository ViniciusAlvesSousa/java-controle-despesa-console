import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DespesasRepository {
    List<Despesas> despesas = new ArrayList<>();

    public void add(Despesas despesa){
        despesas.add(despesa);
    }

    public List<Despesas> listarTodos(){
        return despesas;
    }

    public BigDecimal calcGastoTotal(){
        BigDecimal total = new BigDecimal("0");
        for(Despesas d: despesas){
            total =total.add(new BigDecimal(d.getValor().toString()));
        }
        return total;
    }

    public BigDecimal calcGastoCategoria(CategoriaDespesa tipo){
        BigDecimal total = new BigDecimal("0");
        for(Despesas d: despesas){
            if (d.getTipo() == tipo) {
                total = total.add(new BigDecimal(d.getValor().toString()));
            }
        }
        return total;
    }

    public void deletar(int id){
        int i = 0;
        for (Despesas d : despesas) {
            if (d.getId() == id){ 
                despesas.remove(i);
                break;
            }
            i++;
        }

    }

    public Despesas findById(int id){
        for(Despesas d : despesas){
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}
