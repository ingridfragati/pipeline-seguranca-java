public class FiltroInjection extends FiltroSeguranca {

    @Override
    public boolean verificar(Requisicao requisicao) {
        String texto = requisicao.getPayload().toLowerCase();

        if (texto.contains("drop table") || texto.contains("ignore previous instructions")) {
            System.out.println("[BLOQUEADO] Tentativa de Injection detectada no payload!");
            return false;
        }

        System.out.println("[OK] Payload limpo.");
        return passarParaOProximo(requisicao);
    }
}