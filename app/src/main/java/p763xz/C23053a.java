package p763xz;

/* renamed from: xz.a */
/* loaded from: classes5.dex */
public class C23053a {

    /* renamed from: a */
    public int f68430a = 1;

    /* renamed from: a */
    public C23053a m73024a(Object obj) {
        this.f68430a = (this.f68430a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    /* renamed from: b */
    public int m73025b() {
        return this.f68430a;
    }

    /* renamed from: c */
    public final C23053a m73026c(boolean z11) {
        this.f68430a = (this.f68430a * 31) + (z11 ? 1 : 0);
        return this;
    }
}
