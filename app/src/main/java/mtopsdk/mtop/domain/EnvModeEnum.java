package mtopsdk.mtop.domain;

/* loaded from: classes3.dex */
public enum EnvModeEnum {
    ONLINE(0),
    PREPARE(1),
    TEST(2),
    TEST_SANDBOX(3);

    private int envMode;

    EnvModeEnum(int i11) {
        this.envMode = i11;
    }

    public int getEnvMode() {
        return this.envMode;
    }
}
