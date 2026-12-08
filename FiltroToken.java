public class FiltroToken extends FiltroSeguranca {

    @Override
    public boolean verificar(Requisicao requisicao) {
        if (requisicao.getToken() == null || requisicao.getToken().isEmpty()) {
            System.out.println("[BLOQUEADO] Token de autenticacao ausente.");
            return false;
        }

        System.out.println("[OK] Token valido.");
        return passarParaOProximo(requisicao);
    }
}