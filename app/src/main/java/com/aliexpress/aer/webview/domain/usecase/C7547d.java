package com.aliexpress.aer.webview.domain.usecase;

import kotlin.jvm.internal.Intrinsics;
import p194eo.C14276a;
import p715wn.AbstractC22787a;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.d */
/* loaded from: classes4.dex */
public final class C7547d {

    /* renamed from: a */
    public final C7548e f23415a;

    /* renamed from: b */
    public final C7550g f23416b;

    /* renamed from: c */
    public final C7551h f23417c;

    public C7547d(C7548e getDeviceModel, C7550g getMtopDeviceId, C7551h getNetworkConnectionType) {
        Intrinsics.checkNotNullParameter(getDeviceModel, "getDeviceModel");
        Intrinsics.checkNotNullParameter(getMtopDeviceId, "getMtopDeviceId");
        Intrinsics.checkNotNullParameter(getNetworkConnectionType, "getNetworkConnectionType");
        this.f23415a = getDeviceModel;
        this.f23416b = getMtopDeviceId;
        this.f23417c = getNetworkConnectionType;
    }

    /* renamed from: a */
    public final C14276a m28596a() {
        return new C14276a(this.f23417c.m28603d(), "8.69.1.2997108", AbstractC22787a.f67660a.toString(), this.f23416b.m28599a(), this.f23415a.m28597a());
    }
}
