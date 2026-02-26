package com.aliexpress.app.main;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import androidx.view.FlowLiveDataConversions;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import p548r9.AbstractC20694c;

/* renamed from: com.aliexpress.app.main.g */
/* loaded from: classes4.dex */
public final class C7786g extends AbstractC2165o0 {

    /* renamed from: d */
    public final AerShopcartService f23899d;

    /* renamed from: e */
    public final InterfaceC18308h1 f23900e;

    public C7786g() {
        AerShopcartService aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
        this.f23899d = aerShopcartService;
        this.f23900e = AbstractC18300f.m58812e0(FlowLiveDataConversions.m10251a(aerShopcartService.getShopcartCount()), AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), 0);
    }

    /* renamed from: R */
    public final InterfaceC18308h1 m29329R() {
        return this.f23900e;
    }
}
