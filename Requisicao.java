public class Requisicao {
    private String ip;
    private String token;
    private String payload;

    public Requisicao(String ip, String token, String payload) {
        this.ip = ip;
        this.token = token;
        this.payload = payload;
    }

    public String getIp() {
        return ip;
    }

    public String getToken() {
        return token;
    }

    public String getPayload() {
        return payload;
    }
}