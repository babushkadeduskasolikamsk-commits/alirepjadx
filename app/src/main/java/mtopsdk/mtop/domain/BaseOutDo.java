package mtopsdk.mtop.domain;

import java.util.Arrays;
import mb0.InterfaceC19086a;

/* loaded from: classes6.dex */
public abstract class BaseOutDo implements InterfaceC19086a {
    private String api;
    private String[] ret;

    /* renamed from: v */
    private String f56124v;

    public String getApi() {
        return this.api;
    }

    public abstract Object getData();

    public String[] getRet() {
        return this.ret;
    }

    public String getV() {
        return this.f56124v;
    }

    public void setApi(String str) {
        this.api = str;
    }

    public void setRet(String[] strArr) {
        this.ret = strArr;
    }

    public void setV(String str) {
        this.f56124v = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("BaseOutDo [api=");
        sb2.append(this.api);
        sb2.append(", v=");
        sb2.append(this.f56124v);
        sb2.append(", ret=");
        sb2.append(Arrays.toString(this.ret));
        sb2.append("]");
        return sb2.toString();
    }
}
