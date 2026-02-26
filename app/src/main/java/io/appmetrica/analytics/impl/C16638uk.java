package io.appmetrica.analytics.impl;

import android.telephony.TelephonyManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;

/* renamed from: io.appmetrica.analytics.impl.uk */
/* loaded from: classes6.dex */
public final class C16638uk implements FunctionWithThrowable {

    /* renamed from: a */
    public final /* synthetic */ C16663vk f48711a;

    public C16638uk(C16663vk c16663vk) {
        this.f48711a = c16663vk;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        TelephonyManager telephonyManager = (TelephonyManager) obj;
        C16663vk c16663vk = this.f48711a;
        if (c16663vk.f48794b.hasPermission(c16663vk.f48793a, "android.permission.READ_PHONE_STATE")) {
            return Boolean.valueOf(telephonyManager.isNetworkRoaming());
        }
        return null;
    }
}
