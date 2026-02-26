package nf;

import kotlin.jvm.internal.Intrinsics;
import p676vh.InterfaceC22506g;

/* renamed from: nf.b */
/* loaded from: classes.dex */
public final class C19452b implements InterfaceC19457g {

    /* renamed from: a */
    public final String f57065a;

    /* renamed from: b */
    public final InterfaceC19457g f57066b;

    public C19452b(String key, InterfaceC19457g delegate) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f57065a = key;
        this.f57066b = delegate;
    }

    @Override // nf.InterfaceC19457g
    /* renamed from: a */
    public InterfaceC22506g mo62388a() {
        return this.f57066b.mo62388a();
    }

    /* renamed from: b */
    public final String m62389b() {
        return this.f57065a;
    }

    @Override // nf.InterfaceC19457g
    public String getTypeName() {
        return this.f57066b.getTypeName();
    }
}
