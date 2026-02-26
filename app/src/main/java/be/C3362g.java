package be;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p040bl.InterfaceC3413b;

/* renamed from: be.g */
/* loaded from: classes4.dex */
public final class C3362g implements InterfaceC13997c {

    /* renamed from: a */
    public final C3357b f11884a;

    public C3362g(C3357b c3357b) {
        this.f11884a = c3357b;
    }

    /* renamed from: a */
    public static C3362g m15155a(C3357b c3357b) {
        return new C3362g(c3357b);
    }

    /* renamed from: c */
    public static InterfaceC3413b m15156c(C3357b c3357b) {
        return (InterfaceC3413b) AbstractC13999e.m49569e(c3357b.m15136e());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3413b get() {
        return m15156c(this.f11884a);
    }
}
