package p202f;

import android.taobao.windvane.config.WVConfigUpdateCallback;

/* renamed from: f.g */
/* loaded from: classes.dex */
public abstract class AbstractC14325g {

    /* renamed from: a */
    public boolean f42394a = false;

    /* renamed from: b */
    public String f42395b = "0";

    public String getSnapshotN() {
        return this.f42395b;
    }

    public boolean getUpdateStatus() {
        return this.f42394a;
    }

    public void setSnapshotN(String str) {
        this.f42395b = str;
    }

    public void setUpdateStatus(boolean z11) {
        this.f42394a = z11;
    }

    public abstract void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback);
}
