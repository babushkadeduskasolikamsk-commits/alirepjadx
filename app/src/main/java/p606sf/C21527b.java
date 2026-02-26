package p606sf;

import ea0.C14207g;
import ea0.C14208h;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import s30.C21415i;

/* renamed from: sf.b */
/* loaded from: classes.dex */
public final class C21527b extends C14208h.b {

    /* renamed from: a */
    public final C21415i f63787a;

    public C21527b(C21415i crashlytics) {
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f63787a = crashlytics;
    }

    @Override // ea0.C14208h.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo50231a(int i11, String str, String message, Throwable th2, C14207g accumulator) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(accumulator, "accumulator");
        for (Map.Entry entry : accumulator.m50240a().entrySet()) {
            m69078c(entry.getValue(), (String) entry.getKey());
        }
        if (th2 != null) {
            this.f63787a.m68743e(th2);
        }
    }

    /* renamed from: c */
    public final void m69078c(Object obj, String str) {
        if (obj instanceof Boolean) {
            this.f63787a.m68751m(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            this.f63787a.m68748j(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            this.f63787a.m68749k(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            this.f63787a.m68747i(str, ((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            this.f63787a.m68746h(str, ((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            this.f63787a.m68750l(str, (String) obj);
        } else {
            this.f63787a.m68750l(str, obj.toString());
        }
    }
}
