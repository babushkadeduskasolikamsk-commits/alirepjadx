package p015ab;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ab.b */
/* loaded from: classes.dex */
public final class C0166b implements InterfaceC0165a {

    /* renamed from: a */
    public InterfaceC0165a f410a;

    @Override // p015ab.InterfaceC0165a
    /* renamed from: a */
    public void mo547a(boolean z11) {
        InterfaceC0165a interfaceC0165a = this.f410a;
        if (interfaceC0165a != null) {
            interfaceC0165a.mo547a(z11);
        }
    }

    @Override // p015ab.InterfaceC0165a
    /* renamed from: b */
    public void mo548b(String str) {
        InterfaceC0165a interfaceC0165a = this.f410a;
        if (interfaceC0165a != null) {
            interfaceC0165a.mo548b(str);
        }
    }

    @Override // p015ab.InterfaceC0165a
    /* renamed from: c */
    public void mo549c(boolean z11, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC0165a interfaceC0165a = this.f410a;
        if (interfaceC0165a != null) {
            interfaceC0165a.mo549c(z11, reason);
        }
    }

    @Override // p015ab.InterfaceC0165a
    /* renamed from: d */
    public void mo550d(boolean z11, String reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC0165a interfaceC0165a = this.f410a;
        if (interfaceC0165a != null) {
            interfaceC0165a.mo550d(z11, reason, str);
        }
    }

    /* renamed from: e */
    public final void m551e(InterfaceC0165a interfaceC0165a) {
        this.f410a = interfaceC0165a;
    }
}
