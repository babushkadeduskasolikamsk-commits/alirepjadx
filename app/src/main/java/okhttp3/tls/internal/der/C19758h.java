package okhttp3.tls.internal.der;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: okhttp3.tls.internal.der.h */
/* loaded from: classes6.dex */
public final class C19758h {

    /* renamed from: e */
    public static final a f58258e = new a(null);

    /* renamed from: a */
    public int f58259a;

    /* renamed from: b */
    public long f58260b;

    /* renamed from: c */
    public boolean f58261c;

    /* renamed from: d */
    public long f58262d;

    /* renamed from: okhttp3.tls.internal.der.h$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19758h(int i11, long j11, boolean z11, long j12) {
        this.f58259a = i11;
        this.f58260b = j11;
        this.f58261c = z11;
        this.f58262d = j12;
    }

    /* renamed from: a */
    public final boolean m63478a() {
        return this.f58261c;
    }

    /* renamed from: b */
    public final long m63479b() {
        return this.f58262d;
    }

    /* renamed from: c */
    public final long m63480c() {
        return this.f58260b;
    }

    /* renamed from: d */
    public final int m63481d() {
        return this.f58259a;
    }

    /* renamed from: e */
    public final boolean m63482e() {
        return this.f58259a == 0 && this.f58260b == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19758h)) {
            return false;
        }
        C19758h c19758h = (C19758h) obj;
        return this.f58259a == c19758h.f58259a && this.f58260b == c19758h.f58260b && this.f58261c == c19758h.f58261c && this.f58262d == c19758h.f58262d;
    }

    public int hashCode() {
        return (((((this.f58259a * 31) + ((int) this.f58260b)) * 31) + (!this.f58261c ? 1 : 0)) * 31) + ((int) this.f58262d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f58259a);
        sb2.append('/');
        sb2.append(this.f58260b);
        return sb2.toString();
    }
}
