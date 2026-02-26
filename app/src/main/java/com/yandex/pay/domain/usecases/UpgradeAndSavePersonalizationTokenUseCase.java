package com.yandex.pay.domain.usecases;

import android.content.Context;
import android.content.SharedPreferences;
import com.yandex.pay.data.network.pay.PayApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import p70.C20095c;
import q70.InterfaceC20393a;
import q70.InterfaceC20394b;

/* loaded from: classes4.dex */
public final class UpgradeAndSavePersonalizationTokenUseCase {

    /* renamed from: a */
    public final InterfaceC20394b f40995a;

    /* renamed from: b */
    public final InterfaceC20393a f40996b;

    /* renamed from: c */
    public final PayApi f40997c;

    /* renamed from: d */
    public final SharedPreferences f40998d;

    /* renamed from: e */
    public InterfaceC18512v1 f40999e;

    /* renamed from: com.yandex.pay.domain.usecases.UpgradeAndSavePersonalizationTokenUseCase$a */
    public interface InterfaceC13741a {
        /* renamed from: a */
        UpgradeAndSavePersonalizationTokenUseCase mo48885a(Context context);
    }

    public UpgradeAndSavePersonalizationTokenUseCase(Context appContext, InterfaceC20394b scopes, InterfaceC20393a dispatchers, PayApi payApi) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(payApi, "payApi");
        this.f40995a = scopes;
        this.f40996b = dispatchers;
        this.f40997c = payApi;
        this.f40998d = C20095c.f59003a.m64447b(appContext);
    }

    /* renamed from: c */
    public final void m48884c(String params) {
        InterfaceC18512v1 interfaceC18512v1;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC18512v1 interfaceC18512v12 = this.f40999e;
        if (interfaceC18512v12 != null && interfaceC18512v12.isActive() && (interfaceC18512v1 = this.f40999e) != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f40999e = AbstractC18431j.m59116d(this.f40995a.mo65289a(), this.f40996b.mo65288a(), null, new UpgradeAndSavePersonalizationTokenUseCase$run$1(this, params, null), 2, null);
    }
}
