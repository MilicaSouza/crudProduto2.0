import java.util.Objects;

/** Representa um produto armazenado no banco de dados. */
public class Produto {
    private int id;
    private String codigo;
    private String descricao;
    private double preco;
    private int estoque;

    public Produto() {
    }

    public Produto(int id, String codigo, String descricao, double preco, int estoque) {
        this.id = id;
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }

    public Produto(String codigo, String descricao, double preco, int estoque) {
        this(0, codigo, descricao, preco, estoque);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public boolean isValidoParaCadastro() {
        return codigo != null && !codigo.trim().isEmpty()
                && descricao != null && !descricao.trim().isEmpty()
                && preco >= 0
                && estoque >= 0;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (R$ %.2f, estoque: %d)", codigo, descricao, preco, estoque);
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (!(objeto instanceof Produto)) return false;
        Produto outro = (Produto) objeto;
        return id == outro.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}