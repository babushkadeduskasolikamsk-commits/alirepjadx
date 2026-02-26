package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;

/* renamed from: io.appmetrica.analytics.impl.oj */
/* loaded from: classes6.dex */
public final class C16487oj extends C16348j5 {
    public C16487oj(@NonNull Context context, @NonNull C16539ql c16539ql, @NonNull C16173c5 c16173c5, @NonNull C15614F4 c15614f4, @NonNull InterfaceC15726Jg interfaceC15726Jg, @NonNull AbstractC16298h5 abstractC16298h5) {
        this(context, c16173c5, new C16243f0(), new TimePassedChecker(), new C16473o5(context, c16173c5, c15614f4, abstractC16298h5, c16539ql, interfaceC15726Jg, C16278ga.m54855h().m54876u().m53644d(), PackageManagerUtils.getAppVersionCodeInt(context), C16278ga.m54855h().m54864i()));
    }

    @Override // io.appmetrica.analytics.impl.C16348j5, io.appmetrica.analytics.impl.InterfaceC16703xa
    @NonNull
    /* renamed from: c */
    public final EnumC15906R5 mo54118c() {
        return EnumC15906R5.f46765d;
    }

    public C16487oj(Context context, C16173c5 c16173c5, C16243f0 c16243f0, TimePassedChecker timePassedChecker, C16473o5 c16473o5) {
        super(context, c16173c5, c16243f0, timePassedChecker, c16473o5);
    }
}
