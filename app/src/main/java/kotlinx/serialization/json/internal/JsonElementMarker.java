package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import sa0.InterfaceC21492f;
import ua0.C22092d0;

/* loaded from: classes3.dex */
public final class JsonElementMarker {

    /* renamed from: a */
    public final C22092d0 f54178a;

    /* renamed from: b */
    public boolean f54179b;

    public JsonElementMarker(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f54178a = new C22092d0(descriptor, new JsonElementMarker$origin$1(this));
    }

    /* renamed from: b */
    public final boolean m59974b() {
        return this.f54179b;
    }

    /* renamed from: c */
    public final void m59975c(int i11) {
        this.f54178a.m70459a(i11);
    }

    /* renamed from: d */
    public final int m59976d() {
        return this.f54178a.m70462d();
    }

    /* renamed from: e */
    public final boolean m59977e(InterfaceC21492f interfaceC21492f, int i11) {
        boolean z11 = !interfaceC21492f.mo68987i(i11) && interfaceC21492f.mo68985g(i11).mo68980b();
        this.f54179b = z11;
        return z11;
    }
}
