package io.appmetrica.analytics.impl;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;

/* renamed from: io.appmetrica.analytics.impl.Uf */
/* loaded from: classes6.dex */
public final class C15988Uf {
    public C15988Uf(InterfaceC15670Ha interfaceC15670Ha) {
    }

    /* renamed from: a */
    public static InterfaceC15670Ha m54320a(Context context, IHandlerExecutor iHandlerExecutor) {
        C15675Hf c15675Hf;
        if (ReflectionUtils.detectClassExists("com.android.installreferrer.api.InstallReferrerClient")) {
            try {
                c15675Hf = new C15675Hf(InstallReferrerClient.newBuilder(context).build(), iHandlerExecutor);
            } catch (Throwable unused) {
            }
        } else {
            c15675Hf = null;
        }
        return c15675Hf == null ? new C15964Tf() : c15675Hf;
    }
}
