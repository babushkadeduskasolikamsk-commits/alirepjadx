package android.taobao.windvane.packageapp.zipapp.data;

/* loaded from: classes3.dex */
public enum ZipUpdateInfoEnum {
    ZIP_UPDATE_INFO_DELETE(4096),
    ZIP_APP_TYPE_NORMAL(0);

    private long value;

    ZipUpdateInfoEnum(long j11) {
        this.value = j11;
    }

    public long getValue() {
        return this.value;
    }

    public void setValue(long j11) {
        this.value = j11;
    }
}
