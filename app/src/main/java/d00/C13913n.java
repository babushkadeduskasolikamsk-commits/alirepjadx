package d00;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* renamed from: d00.n */
/* loaded from: classes.dex */
public final class C13913n {

    /* renamed from: b */
    public static C13913n f41339b;

    /* renamed from: c */
    public static final RootTelemetryConfiguration f41340c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* renamed from: a */
    public RootTelemetryConfiguration f41341a;

    /* renamed from: b */
    public static synchronized C13913n m49345b() {
        try {
            if (f41339b == null) {
                f41339b = new C13913n();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f41339b;
    }

    /* renamed from: a */
    public RootTelemetryConfiguration m49346a() {
        return this.f41341a;
    }

    /* renamed from: c */
    public final synchronized void m49347c(RootTelemetryConfiguration rootTelemetryConfiguration) {
        if (rootTelemetryConfiguration == null) {
            this.f41341a = f41340c;
            return;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f41341a;
        if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.getVersion() < rootTelemetryConfiguration.getVersion()) {
            this.f41341a = rootTelemetryConfiguration;
        }
    }
}
