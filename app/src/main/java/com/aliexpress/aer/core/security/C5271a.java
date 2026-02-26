package com.aliexpress.aer.core.security;

import android.content.Context;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.security.a */
/* loaded from: classes.dex */
public final class C5271a {

    /* renamed from: a */
    public static final C5271a f18243a = new C5271a();

    /* renamed from: b */
    public static InterfaceC5281k f18244b;

    /* renamed from: b */
    public static final InterfaceC5281k m21475b() {
        InterfaceC5281k interfaceC5281k = f18244b;
        if (interfaceC5281k != null) {
            return interfaceC5281k;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cacheWithSecurityRepository");
        return null;
    }

    /* renamed from: a */
    public final InterfaceC5272b m21476a(Context context) {
        return Build.VERSION.SDK_INT < 23 ? new C5280j(context) : new CypherRepositoryImpl(context);
    }

    /* renamed from: c */
    public final void m21477c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f18244b = new SecureCacheRepositoryAggregator(new Base64SecureCacheRepository(context, m21476a(context)), new SecureCacheRepositoryImpl(context, m21476a(context)));
    }
}
