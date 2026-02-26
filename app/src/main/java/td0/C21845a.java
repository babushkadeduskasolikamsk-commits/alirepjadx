package td0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: td0.a */
/* loaded from: classes3.dex */
public final class C21845a implements InterfaceC21846b {

    /* renamed from: a */
    public final InterfaceC21846b[] f64901a;

    public C21845a(InterfaceC21846b... loggers) {
        Intrinsics.checkNotNullParameter(loggers, "loggers");
        this.f64901a = loggers;
    }

    @Override // td0.InterfaceC21846b
    /* renamed from: a */
    public void mo69819a(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        for (InterfaceC21846b interfaceC21846b : this.f64901a) {
            interfaceC21846b.mo69819a(exception);
        }
    }
}
