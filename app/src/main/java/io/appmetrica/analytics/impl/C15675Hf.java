package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.installreferrer.api.InstallReferrerClient;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.Hf */
/* loaded from: classes6.dex */
public final class C15675Hf implements InterfaceC15670Ha {

    /* renamed from: a */
    public final InstallReferrerClient f46207a;

    /* renamed from: b */
    public final ICommonExecutor f46208b;

    public C15675Hf(@NonNull Context context, @NonNull ICommonExecutor iCommonExecutor) throws Throwable {
        this(InstallReferrerClient.newBuilder(context).build(), iCommonExecutor);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15670Ha
    /* renamed from: a */
    public final void mo53850a(@NonNull InterfaceC15916Rf interfaceC15916Rf) throws Throwable {
        this.f46207a.startConnection(new C15625Ff(this, interfaceC15916Rf));
    }

    public C15675Hf(InstallReferrerClient installReferrerClient, ICommonExecutor iCommonExecutor) {
        this.f46207a = installReferrerClient;
        this.f46208b = iCommonExecutor;
    }
}
