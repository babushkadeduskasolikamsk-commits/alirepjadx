package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;

/* renamed from: io.appmetrica.analytics.impl.V */
/* loaded from: classes6.dex */
public final class C15996V implements InterfaceC16603ta {

    /* renamed from: b */
    public static final String f46948b = "Device user is in locked state";

    /* renamed from: a */
    public final AdvertisingIdsHolder f46949a;

    public C15996V() {
        IdentifierStatus identifierStatus = IdentifierStatus.UNKNOWN;
        this.f46949a = new AdvertisingIdsHolder(new AdTrackingInfoResult(null, identifierStatus, f46948b), new AdTrackingInfoResult(null, identifierStatus, f46948b), new AdTrackingInfoResult(null, identifierStatus, f46948b));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    /* renamed from: a */
    public final void mo54305a(@NonNull Context context, @Nullable C16539ql c16539ql) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    /* renamed from: b */
    public final void mo54307b(@NonNull Context context) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    /* renamed from: c */
    public final void mo54309c(@NonNull Context context) {
    }

    @Override // io.appmetrica.analytics.coreapi.internal.identifiers.SimpleAdvertisingIdGetter
    @NonNull
    public final AdvertisingIdsHolder getIdentifiers(@NonNull Context context) {
        return this.f46949a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta, io.appmetrica.analytics.impl.InterfaceC16664vl
    /* renamed from: a */
    public final void mo53935a(@NonNull C16539ql c16539ql) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    @NonNull
    /* renamed from: a */
    public final AdvertisingIdsHolder mo54303a(@NonNull Context context) {
        return this.f46949a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16603ta
    @NonNull
    /* renamed from: a */
    public final AdvertisingIdsHolder mo54304a(@NonNull Context context, @NonNull InterfaceC16211di interfaceC16211di) {
        return this.f46949a;
    }
}
