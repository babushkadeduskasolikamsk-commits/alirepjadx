package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.g5 */
/* loaded from: classes6.dex */
public final class C16273g5 extends AbstractC16248f5 {
    public C16273g5(@NotNull C16348j5 c16348j5) {
        super(c16348j5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16248f5
    /* renamed from: b */
    public final boolean mo54788b(int i11) {
        return i11 < 113;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16248f5
    /* renamed from: c */
    public final void mo54789c() {
        C16582se c16582se = this.f47645a.f47954c;
        try {
            C16137ak c16137ak = new C16137ak(c16582se, C15856P2.f46649g);
            Long lM54383a = c16137ak.f47339c.m54383a(C16137ak.f47331d);
            if (lM54383a != null) {
                c16137ak.m54587a(C16137ak.f47331d, Long.valueOf(TimeUnit.SECONDS.toMillis(lM54383a.longValue())));
            }
            Long lM54383a2 = c16137ak.f47339c.m54383a(C16137ak.f47332e);
            if (lM54383a2 != null) {
                c16137ak.m54587a(C16137ak.f47332e, Long.valueOf(TimeUnit.SECONDS.toMillis(lM54383a2.longValue())));
            }
        } catch (Throwable unused) {
        }
        try {
            C16137ak c16137ak2 = new C16137ak(c16582se, C16127aa.f47294g);
            Long lM54383a3 = c16137ak2.f47339c.m54383a(C16137ak.f47331d);
            if (lM54383a3 != null) {
                c16137ak2.m54587a(C16137ak.f47331d, Long.valueOf(TimeUnit.SECONDS.toMillis(lM54383a3.longValue())));
            }
            Long lM54383a4 = c16137ak2.f47339c.m54383a(C16137ak.f47332e);
            if (lM54383a4 != null) {
                c16137ak2.m54587a(C16137ak.f47332e, Long.valueOf(TimeUnit.SECONDS.toMillis(lM54383a4.longValue())));
            }
        } catch (Throwable unused2) {
        }
    }
}
