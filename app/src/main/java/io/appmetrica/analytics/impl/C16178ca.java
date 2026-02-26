package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.ca */
/* loaded from: classes6.dex */
public final class C16178ca implements InterfaceC15671Hb {
    @Override // io.appmetrica.analytics.impl.InterfaceC15671Hb
    @Nullable
    /* renamed from: a */
    public final C16053X8 mo53851a(@Nullable C16350j7 c16350j7) {
        C16053X8 c16053x8 = null;
        if ((c16350j7 != null ? c16350j7.f47976b : null) != null && c16350j7.f47977c != null) {
            c16053x8 = new C16053X8();
            c16053x8.f47070b = c16350j7.f47976b.doubleValue();
            c16053x8.f47069a = c16350j7.f47977c.doubleValue();
            Integer num = c16350j7.f47978d;
            if (num != null) {
                c16053x8.f47075g = num.intValue();
            }
            Integer num2 = c16350j7.f47979e;
            if (num2 != null) {
                c16053x8.f47073e = num2.intValue();
            }
            Integer num3 = c16350j7.f47980f;
            if (num3 != null) {
                c16053x8.f47072d = num3.intValue();
            }
            Integer num4 = c16350j7.f47981g;
            if (num4 != null) {
                c16053x8.f47074f = num4.intValue();
            }
            Long l11 = c16350j7.f47982h;
            if (l11 != null) {
                c16053x8.f47071c = TimeUnit.MILLISECONDS.toSeconds(l11.longValue());
            }
            String str = c16350j7.f47983i;
            if (str != null) {
                if (Intrinsics.areEqual(str, "gps")) {
                    c16053x8.f47076h = 1;
                } else if (Intrinsics.areEqual(str, "network")) {
                    c16053x8.f47076h = 2;
                }
            }
            String str2 = c16350j7.f47984j;
            if (str2 != null) {
                c16053x8.f47077i = str2;
            }
        }
        return c16053x8;
    }
}
