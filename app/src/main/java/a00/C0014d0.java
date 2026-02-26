package a00;

/* renamed from: a00.d0 */
/* loaded from: classes5.dex */
public final class C0014d0 {

    /* renamed from: a */
    public String f17a = null;

    /* renamed from: b */
    public Boolean f18b = null;

    /* renamed from: c */
    public Boolean f19c = null;

    public /* synthetic */ C0014d0(byte[] bArr) {
    }

    /* renamed from: a */
    public final C0014d0 m27a(String str) {
        this.f17a = str;
        return this;
    }

    /* renamed from: b */
    public final C0014d0 m28b(boolean z11) {
        this.f18b = Boolean.valueOf(z11);
        return this;
    }

    /* renamed from: c */
    public final C0014d0 m29c(boolean z11) {
        this.f19c = Boolean.valueOf(z11);
        return this;
    }

    /* renamed from: d */
    public final C0016e0 m30d() {
        Boolean bool = this.f18b;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.f19c != null) {
            return new C0016e0(this.f17a, bool.booleanValue(), false, false, this.f19c.booleanValue(), false, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
