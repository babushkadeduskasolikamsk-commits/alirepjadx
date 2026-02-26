package kf0;

import dagger.internal.InterfaceC13997c;
import gh0.C14865m;
import ia0.InterfaceC15348a;
import ru.p590ok.tracer.lite.crash.report.TracerCrashReportLite;

/* renamed from: kf0.b */
/* loaded from: classes6.dex */
public final class C17763b implements InterfaceC13997c {

    /* renamed from: a */
    public final C14865m f52750a;

    /* renamed from: b */
    public final InterfaceC15348a f52751b;

    public C17763b(InterfaceC15348a interfaceC15348a, C14865m c14865m) {
        this.f52750a = c14865m;
        this.f52751b = interfaceC15348a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        this.f52750a.get();
        return new C17762a((TracerCrashReportLite) this.f52751b.get());
    }
}
