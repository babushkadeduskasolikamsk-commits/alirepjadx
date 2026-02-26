package uf0;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;
import ia0.InterfaceC15348a;
import ru.p590ok.tracer.lite.TracerLite;
import ru.p590ok.tracer.lite.crash.report.TracerCrashReportLite;

/* renamed from: uf0.k */
/* loaded from: classes6.dex */
public final class C22232k implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f65929a;

    /* renamed from: b */
    public final InterfaceC15348a f65930b;

    public C22232k(C14855c c14855c, InterfaceC15348a interfaceC15348a) {
        this.f65929a = c14855c;
        this.f65930b = interfaceC15348a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        C14855c c14855c = this.f65929a;
        TracerLite tracerLite = (TracerLite) this.f65930b.get();
        c14855c.getClass();
        return (TracerCrashReportLite) AbstractC13999e.m49569e(new TracerCrashReportLite(tracerLite));
    }
}
