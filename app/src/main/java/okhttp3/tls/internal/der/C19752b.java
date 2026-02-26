package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: okhttp3.tls.internal.der.b */
/* loaded from: classes6.dex */
public final class C19752b {

    /* renamed from: a */
    public int f58241a;

    /* renamed from: b */
    public long f58242b;

    /* renamed from: c */
    public boolean f58243c;

    /* renamed from: d */
    public long f58244d;

    /* renamed from: e */
    public final ByteString f58245e;

    public C19752b(int i11, long j11, boolean z11, long j12, ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f58241a = i11;
        this.f58242b = j11;
        this.f58243c = z11;
        this.f58244d = j12;
        this.f58245e = bytes;
    }

    /* renamed from: a */
    public final ByteString m63455a() {
        return this.f58245e;
    }

    /* renamed from: b */
    public final boolean m63456b() {
        return this.f58243c;
    }

    /* renamed from: c */
    public final long m63457c() {
        return this.f58242b;
    }

    /* renamed from: d */
    public final int m63458d() {
        return this.f58241a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19752b)) {
            return false;
        }
        C19752b c19752b = (C19752b) obj;
        return this.f58241a == c19752b.f58241a && this.f58242b == c19752b.f58242b && this.f58243c == c19752b.f58243c && this.f58244d == c19752b.f58244d && Intrinsics.areEqual(this.f58245e, c19752b.f58245e);
    }

    public int hashCode() {
        return (((((((this.f58241a * 31) + ((int) this.f58242b)) * 31) + (!this.f58243c ? 1 : 0)) * 31) + ((int) this.f58244d)) * 31) + this.f58245e.hashCode();
    }

    public String toString() {
        return "AnyValue(tagClass=" + this.f58241a + ", tag=" + this.f58242b + ", constructed=" + this.f58243c + ", length=" + this.f58244d + ", bytes=" + this.f58245e + ")";
    }
}
