package lista3;

public abstract class ItemPedido {
    protected String nome;
    protected double precoBase;

    public ItemPedido(String nome, double precoBase) throws PrecoInvalidoException {
        if (precoBase <= 0) {
            throw new PrecoInvalidoException(
                "Preço inválido para \"" + nome + "\": o preço-base deve ser maior que zero."
            );
        }
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public abstract double calcularPrecoFinal();
}