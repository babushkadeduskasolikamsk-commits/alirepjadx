package p614t3;

import android.os.Build;
import android.text.TextUtils;

/* renamed from: t3.b */
/* loaded from: classes3.dex */
public final class C21723b {

    /* renamed from: a */
    public InterfaceC21724c f64133a;

    public C21723b(String str, int i11, int i12) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.f64133a = new C21726e(str, i11, i12);
        } else {
            this.f64133a = new C21727f(str, i11, i12);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21723b) {
            return this.f64133a.equals(((C21723b) obj).f64133a);
        }
        return false;
    }

    public int hashCode() {
        return this.f64133a.hashCode();
    }
}
