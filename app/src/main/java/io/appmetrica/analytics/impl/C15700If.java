package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import java.util.HashMap;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.If */
/* loaded from: classes6.dex */
public final class C15700If implements InterfaceC15550Cf {

    /* renamed from: a */
    public final boolean f46245a;

    /* renamed from: b */
    public final C15990Uh f46246b;

    /* renamed from: c */
    public final C16557re f46247c;

    /* renamed from: d */
    public final C15717J7 f46248d;

    /* renamed from: e */
    public final C15893Qf f46249e;

    /* renamed from: f */
    public final Handler f46250f;

    public C15700If(C15990Uh c15990Uh, C16557re c16557re, @NonNull Handler handler) {
        this(c15990Uh, c16557re, handler, c16557re.m55352r());
    }

    /* renamed from: a */
    public final void m53895a() {
        if (this.f46245a) {
            return;
        }
        C15990Uh c15990Uh = this.f46246b;
        ResultReceiverC15940Sf resultReceiverC15940Sf = new ResultReceiverC15940Sf(this.f46250f, this);
        c15990Uh.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver", resultReceiverC15940Sf);
        HashMap map = AbstractC15793Mb.f46502a;
        C16408lf c16408lf = C16408lf.f48101e;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4("", "", 4098, 0, c16408lf);
        c16347j4.f46879m = bundle;
        C16025W4 c16025w4 = c15990Uh.f46936a;
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16025w4), c16025w4, 1, null);
    }

    public C15700If(C15990Uh c15990Uh, C16557re c16557re, Handler handler, boolean z11) {
        this(c15990Uh, c16557re, handler, z11, new C15717J7(z11), new C15893Qf());
    }

    public C15700If(C15990Uh c15990Uh, C16557re c16557re, Handler handler, boolean z11, C15717J7 c15717j7, C15893Qf c15893Qf) {
        this.f46246b = c15990Uh;
        this.f46247c = c16557re;
        this.f46245a = z11;
        this.f46248d = c15717j7;
        this.f46249e = c15893Qf;
        this.f46250f = handler;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15550Cf
    /* renamed from: a */
    public final void mo53712a(@Nullable C15797Mf c15797Mf) {
        String str = c15797Mf == null ? null : c15797Mf.f46517a;
        if (this.f46245a) {
            return;
        }
        synchronized (this) {
            C15717J7 c15717j7 = this.f46248d;
            this.f46249e.getClass();
            c15717j7.f46317d = C15893Qf.m54149a(str);
            c15717j7.m53921a();
        }
    }

    /* renamed from: a */
    public final synchronized void m53897a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        try {
            C15717J7 c15717j7 = this.f46248d;
            c15717j7.f46316c = deferredDeeplinkParametersListener;
            if (c15717j7.f46314a) {
                c15717j7.m53922a(1);
            } else {
                c15717j7.m53921a();
            }
            this.f46247c.m55354t();
        } catch (Throwable th2) {
            this.f46247c.m55354t();
            throw th2;
        }
    }

    /* renamed from: a */
    public final synchronized void m53896a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        try {
            C15717J7 c15717j7 = this.f46248d;
            c15717j7.f46315b = deferredDeeplinkListener;
            if (c15717j7.f46314a) {
                c15717j7.m53922a(1);
            } else {
                c15717j7.m53921a();
            }
            this.f46247c.m55354t();
        } catch (Throwable th2) {
            this.f46247c.m55354t();
            throw th2;
        }
    }
}
