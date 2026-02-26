package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.Uk */
/* loaded from: classes6.dex */
public final class C15993Uk extends HashMap {
    public C15993Uk() {
        put(EnumC15945Sk.UNKNOWN, StartupParamsCallback.Reason.UNKNOWN);
        put(EnumC15945Sk.NETWORK, StartupParamsCallback.Reason.NETWORK);
        put(EnumC15945Sk.PARSE, StartupParamsCallback.Reason.INVALID_RESPONSE);
    }
}
