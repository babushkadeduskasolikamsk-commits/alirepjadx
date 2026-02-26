package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;

/* renamed from: io.appmetrica.analytics.impl.fh */
/* loaded from: classes6.dex */
public final class C16260fh extends C16348j5 {

    /* renamed from: x */
    public final String f47674x;

    /* renamed from: y */
    public final C15616F6 f47675y;

    public C16260fh(@NonNull Context context, @NonNull C16173c5 c16173c5, @NonNull C15614F4 c15614f4, @NonNull C15616F6 c15616f6, @NonNull C16539ql c16539ql, @NonNull AbstractC16298h5 abstractC16298h5) {
        this(context, c16173c5, new C16243f0(), new TimePassedChecker(), new C16473o5(context, c16173c5, c15614f4, abstractC16298h5, c16539ql, new C16134ah(c15616f6), C16278ga.m54855h().m54876u().m53644d(), PackageManagerUtils.getAppVersionCodeInt(context), C16278ga.m54855h().m54864i()), c15616f6);
    }

    @Override // io.appmetrica.analytics.impl.C16348j5, io.appmetrica.analytics.impl.InterfaceC15695Ia, io.appmetrica.analytics.impl.InterfaceC16703xa
    /* renamed from: a */
    public final synchronized void mo53884a(@NonNull C15614F4 c15614f4) {
        super.mo53884a(c15614f4);
        this.f47675y.m53798a(this.f47674x, c15614f4.f46092i);
    }

    public C16260fh(Context context, C16173c5 c16173c5, C16243f0 c16243f0, TimePassedChecker timePassedChecker, C16473o5 c16473o5, C15616F6 c15616f6) {
        super(context, c16173c5, c16243f0, timePassedChecker, c16473o5);
        this.f47674x = c16173c5.m54652a();
        this.f47675y = c15616f6;
    }
}
