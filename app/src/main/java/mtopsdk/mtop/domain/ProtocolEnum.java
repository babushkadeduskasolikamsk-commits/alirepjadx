package mtopsdk.mtop.domain;

/* loaded from: classes3.dex */
public enum ProtocolEnum {
    HTTP("http://"),
    HTTPSECURE("https://");

    private String protocol;

    ProtocolEnum(String str) {
        this.protocol = str;
    }

    public String getProtocol() {
        return this.protocol;
    }
}
