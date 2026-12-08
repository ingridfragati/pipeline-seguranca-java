public abstract class FiltroSeguranca {
    protected FiltroSeguranca proximo;

    public void definirProximo(FiltroSeguranca proximo) {
        this.proximo = proximo;
    }

    public abstract boolean verificar(Requisicao requisicao);

    protected boolean passarParaOProximo(Requisicao requisicao) {
        if (proximo == null) {
            return true; // Chegou ao fim da cadeia sem bloqueios!
        }
        return proximo.verificar(requisicao);
    }
}