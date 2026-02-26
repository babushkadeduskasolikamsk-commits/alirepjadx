package anetwork.channel.monitor.speed;

/* loaded from: classes3.dex */
public enum NetworkSpeed {
    Slow("弱网络", 1),
    Fast("强网络", 5);

    private final int code;
    private final String desc;

    NetworkSpeed(String str, int i11) {
        this.desc = str;
        this.code = i11;
    }

    public static NetworkSpeed valueOfCode(int i11) {
        return i11 == 1 ? Slow : Fast;
    }

    public int getCode() {
        return this.code;
    }

    public String getDesc() {
        return this.desc;
    }
}
