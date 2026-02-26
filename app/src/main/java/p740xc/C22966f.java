package p740xc;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: xc.f */
/* loaded from: classes4.dex */
public class C22966f {

    /* renamed from: a */
    public Uri f68156a;

    /* renamed from: b */
    public String f68157b;

    /* renamed from: c */
    public long f68158c;

    /* renamed from: a */
    public long m72806a() {
        return this.f68158c;
    }

    /* renamed from: b */
    public void m72807b(long j11) {
        this.f68158c = j11;
    }

    /* renamed from: c */
    public void m72808c(String str) {
        this.f68157b = str;
    }

    /* renamed from: d */
    public void m72809d(Uri uri) {
        this.f68156a = uri;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22966f)) {
            return false;
        }
        C22966f c22966f = (C22966f) obj;
        if (c22966f.f68158c == this.f68158c) {
            return TextUtils.equals(this.f68157b, c22966f.f68157b);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode;
        long j11;
        String str = this.f68157b;
        if (str == null) {
            iHashCode = super.hashCode();
            j11 = this.f68158c;
        } else {
            iHashCode = str.hashCode();
            j11 = this.f68158c;
        }
        return iHashCode + ((int) j11);
    }
}
