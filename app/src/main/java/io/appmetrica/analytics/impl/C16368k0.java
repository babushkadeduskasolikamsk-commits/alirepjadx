package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.regex.Pattern;

/* renamed from: io.appmetrica.analytics.impl.k0 */
/* loaded from: classes6.dex */
public final class C16368k0 {

    /* renamed from: a */
    public final C16067Xm f48024a;

    /* renamed from: b */
    public Boolean f48025b;

    /* renamed from: c */
    public InterfaceC16628ua f48026c;

    /* renamed from: d */
    public InterfaceC16653va f48027d;

    public C16368k0() {
        this(new C16067Xm());
    }

    /* renamed from: a */
    public final synchronized InterfaceC16628ua m55034a(Context context, C16472o4 c16472o4) {
        try {
            if (this.f48026c == null) {
                if (m55035a(context)) {
                    this.f48026c = new C16418m0(c16472o4);
                } else {
                    this.f48026c = new C16343j0(context.getApplicationContext(), c16472o4.m55176b(), c16472o4.m55175a());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f48026c;
    }

    public C16368k0(C16067Xm c16067Xm) {
        this.f48024a = c16067Xm;
    }

    /* renamed from: a */
    public final synchronized boolean m55035a(Context context) {
        try {
            if (this.f48025b == null) {
                this.f48024a.getClass();
                boolean zM54476a = C16067Xm.m54476a(context);
                this.f48025b = Boolean.valueOf(!zM54476a);
                if (!zM54476a) {
                    Pattern pattern = AbstractC15603Ei.f46066a;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f48025b.booleanValue();
    }
}
