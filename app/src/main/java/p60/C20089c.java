package p60;

import java.lang.Thread;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import o60.InterfaceC19580c;

/* renamed from: p60.c */
/* loaded from: classes4.dex */
public class C20089c {

    /* renamed from: a */
    public final InterfaceC19580c f58999a;

    /* renamed from: b */
    public volatile boolean f59000b;

    public C20089c(InterfaceC19580c metricaReporter) {
        Intrinsics.checkNotNullParameter(metricaReporter, "metricaReporter");
        this.f58999a = metricaReporter;
    }

    /* renamed from: a */
    public final void m64439a() {
        synchronized (this) {
            try {
                if (this.f59000b) {
                    return;
                }
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (!(defaultUncaughtExceptionHandler instanceof C20088b)) {
                    Thread.setDefaultUncaughtExceptionHandler(new C20088b(defaultUncaughtExceptionHandler, this.f58999a));
                }
                this.f59000b = true;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
