package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.IReporter;

/* renamed from: io.appmetrica.analytics.impl.J5 */
/* loaded from: classes6.dex */
public final class C15715J5 {

    /* renamed from: a */
    public final C16517q f46310a;

    /* renamed from: b */
    public final IReporter f46311b;

    /* renamed from: c */
    public Context f46312c;

    /* renamed from: d */
    public final C15690I5 f46313d;

    public C15715J5(C16517q c16517q) {
        this(c16517q, 0);
    }

    /* renamed from: a */
    public final synchronized void m53919a(Context context) {
        if (this.f46312c == null) {
            Context applicationContext = context.getApplicationContext();
            this.f46310a.m55243a(applicationContext);
            this.f46310a.m55244a(this.f46313d, EnumC16442n.RESUMED, EnumC16442n.PAUSED);
            this.f46312c = applicationContext;
        }
    }

    public C15715J5(C16517q c16517q, IReporter iReporter) {
        this.f46310a = c16517q;
        this.f46311b = iReporter;
        this.f46313d = new C15690I5(this);
    }

    public /* synthetic */ C15715J5(C16517q c16517q, int i11) {
        this(c16517q, AbstractC16494p1.m55214a());
    }
}
