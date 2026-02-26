package android.taobao.windvane.packageapp.zipapp.data;

/* loaded from: classes3.dex */
public enum ZipUpdateTypeEnum {
    ZIP_UPDATE_TYPE_PASSIVE(0),
    ZIP_APP_TYPE_FORCE(256),
    ZIP_APP_TYPE_ONLINE(512);

    private long value;

    ZipUpdateTypeEnum(long j11) {
        this.value = j11;
    }

    public long getValue() {
        return this.value;
    }

    public void setValue(long j11) {
        this.value = j11;
    }
}
