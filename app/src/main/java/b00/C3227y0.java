package b00;

import b00.ComponentCallbacks2C3138c;
import p315j$.util.Objects;

/* renamed from: b00.y0 */
/* loaded from: classes5.dex */
public final class C3227y0 implements ComponentCallbacks2C3138c.a {

    /* renamed from: a */
    public final /* synthetic */ C3150f f11619a;

    public C3227y0(C3150f c3150f) {
        Objects.requireNonNull(c3150f);
        this.f11619a = c3150f;
    }

    @Override // b00.ComponentCallbacks2C3138c.a
    /* renamed from: a */
    public final void mo14610a(boolean z11) {
        Boolean boolValueOf = Boolean.valueOf(z11);
        C3150f c3150f = this.f11619a;
        c3150f.m14685g().sendMessage(c3150f.m14685g().obtainMessage(1, boolValueOf));
    }
}
