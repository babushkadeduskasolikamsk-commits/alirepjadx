package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.k0 */
/* loaded from: classes4.dex */
public final class C5690k0 implements InterfaceC5688j0 {

    /* renamed from: a */
    public final Context f19451a;

    public C5690k0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f19451a = context;
    }

    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5688j0
    /* renamed from: a */
    public void mo22944a(LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f19451a.getSharedPreferences("SnsTypeStorage", 0).edit().putString("lastLoginSnsType", AbstractC5773e.m23273d(method)).apply();
    }
}
