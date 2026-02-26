package anet.channel.entity;

/* loaded from: classes.dex */
public enum ENV {
    ONLINE(0),
    PREPARE(1),
    TEST(2);

    private int envMode;

    ENV(int i11) {
        this.envMode = i11;
    }

    public int getEnvMode() {
        return this.envMode;
    }

    public void setEnvMode(int i11) {
        this.envMode = i11;
    }

    public static ENV valueOf(int i11) {
        return i11 != 1 ? i11 != 2 ? ONLINE : TEST : PREPARE;
    }
}
