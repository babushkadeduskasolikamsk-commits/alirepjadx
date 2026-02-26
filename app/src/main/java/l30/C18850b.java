package l30;

import x20.C22896s;

/* renamed from: l30.b */
/* loaded from: classes5.dex */
public final class C18850b {

    /* renamed from: a */
    public final C18849a f54975a;

    public C18850b(C18849a c18849a) {
        this.f54975a = c18849a;
    }

    /* renamed from: a */
    public static C18850b m60577a(byte[] bArr, C22896s c22896s) {
        if (c22896s != null) {
            return new C18850b(C18849a.m60574a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    /* renamed from: b */
    public int m60578b() {
        return this.f54975a.m60576c();
    }
}
