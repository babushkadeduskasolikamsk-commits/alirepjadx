package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p160dl.InterfaceC14063c;

/* renamed from: rd.i */
/* loaded from: classes4.dex */
public final class C20753i implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61330a;

    public C20753i(C20746b c20746b) {
        this.f61330a = c20746b;
    }

    /* renamed from: a */
    public static C20753i m66464a(C20746b c20746b) {
        return new C20753i(c20746b);
    }

    /* renamed from: c */
    public static InterfaceC14063c m66465c(C20746b c20746b) {
        return (InterfaceC14063c) AbstractC13999e.m49569e(c20746b.m66440g());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC14063c get() {
        return m66465c(this.f61330a);
    }
}
