package androidx.camera.core.impl.utils;

/* renamed from: androidx.camera.core.impl.utils.j */
/* loaded from: classes3.dex */
public final class C1111j {

    /* renamed from: a */
    public final long f3924a;

    /* renamed from: b */
    public final long f3925b;

    public C1111j(long j11, long j12) {
        this.f3924a = j11;
        this.f3925b = j12;
    }

    /* renamed from: a */
    public long m4391a() {
        return this.f3925b;
    }

    /* renamed from: b */
    public long m4392b() {
        return this.f3924a;
    }

    public String toString() {
        return this.f3924a + "/" + this.f3925b;
    }

    public C1111j(double d11) {
        this((long) (d11 * 10000.0d), 10000L);
    }
}
