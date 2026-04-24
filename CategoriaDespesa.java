public enum CategoriaDespesa {
    ALIMENTACAO(1), 
    TRANSPORTE(2), 
    LAZER(3), 
    SAUDE(4), 
    EDUCACAO(5);

    private final int codigo;

    CategoriaDespesa(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    // Método para converter o número digitado de volta para o Enum
    public static CategoriaDespesa fromCodigo(int codigo) {
        for (CategoriaDespesa c : CategoriaDespesa.values()) {
            if (c.getCodigo() == codigo) {
                return c;
            }
        }
        throw new IllegalArgumentException("Código de categoria inválido: " + codigo);
    }
}