import java.math.BigDecimal;

public class Despesas {

    private int id;
    private String descricao;
    private BigDecimal valor;
    private CategoriaDespesa tipo;

    public Despesas(int id, String descricao, String valor, CategoriaDespesa tipo){
        this.id = id;
        this.descricao = descricao;
        this.valor = new BigDecimal(valor);
        this.tipo = tipo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTipo(CategoriaDespesa tipo) {
        this.tipo = tipo;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getId() {
        return id;
    }

    public CategoriaDespesa getTipo() {
        return tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    
}
