public class FiltroIP extends FiltroSeguranca {

    @Override
    public boolean verificar(Requisicao requisicao) {
        if ("192.168.0.66".equals(requisicao.getIp())) {
            System.out.println("[BLOQUEADO] IP suspeito detectado: " + requisicao.getIp());
            return false;
        }

        System.out.println("[OK] IP liberado.");
        return passarParaOProximo(requisicao);
    }
}