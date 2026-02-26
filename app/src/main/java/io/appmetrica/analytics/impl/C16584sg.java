package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.sg */
/* loaded from: classes6.dex */
public final class C16584sg implements Function {

    /* renamed from: a */
    public final /* synthetic */ C16668w0 f48581a;

    public C16584sg(C16668w0 c16668w0) {
        this.f48581a = c16668w0;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Function
    public final Object apply(Object obj) {
        String str = (String) obj;
        C16668w0 c16668w0 = this.f48581a;
        String str2 = c16668w0.f48800c;
        C16408lf c16408lfM54012a = AbstractC15793Mb.m54012a(c16668w0.f48803f.f48836a);
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        Bundle bundle = new Bundle();
        bundle.putString("payload_crash_id", str2);
        C16347j4 c16347j4 = new C16347j4("", "", 5897, 0, c16408lfM54012a);
        if (str != null) {
            c16347j4.m54985f(str);
        }
        c16347j4.f46879m = bundle;
        c16347j4.f46869c = this.f48581a.f48803f.f48841f;
        return c16347j4;
    }
}
