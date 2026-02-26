package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* renamed from: io.appmetrica.analytics.impl.O5 */
/* loaded from: classes6.dex */
public final class C15835O5 extends BaseRequestConfig.DataSource {

    /* renamed from: a */
    @NonNull
    public final C16539ql f46628a;

    /* renamed from: b */
    @NonNull
    public final SdkEnvironmentProvider f46629b;

    public C15835O5(@NonNull C16539ql c16539ql, @NonNull SdkEnvironmentProvider sdkEnvironmentProvider, @NonNull PlatformIdentifiers platformIdentifiers, Object obj) {
        super(new SdkIdentifiers(c16539ql.m55274f(), c16539ql.m55270b(), c16539ql.m55271c()), sdkEnvironmentProvider, platformIdentifiers, obj);
        this.f46628a = c16539ql;
        this.f46629b = sdkEnvironmentProvider;
    }
}
