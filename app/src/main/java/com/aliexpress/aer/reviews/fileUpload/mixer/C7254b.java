package com.aliexpress.aer.reviews.fileUpload.mixer;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.aer.reviews.fileUpload.mixer.b */
/* loaded from: classes4.dex */
public final class C7254b implements InterfaceC0180a {

    /* renamed from: a */
    public final String f22714a;

    /* renamed from: b */
    public final String f22715b;

    /* renamed from: c */
    public final int f22716c;

    /* renamed from: d */
    public final Class f22717d;

    /* renamed from: e */
    public final Method f22718e;

    /* renamed from: f */
    public final Map f22719f;

    /* renamed from: g */
    public InterfaceC14221a f22720g;

    /* renamed from: h */
    public final AbstractC19771z f22721h;

    public C7254b(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.f22714a = uniqueId;
        this.f22715b = "review-media/v1/image/upload";
        this.f22717d = MixerFileUploadResult.class;
        this.f22718e = Method.POST;
        this.f22719f = MapsKt.emptyMap();
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC19771z getBody() {
        return this.f22721h;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f22716c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f22720g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f22719f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return "v1/image/upload" + this.f22714a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f22718e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f22717d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f22715b;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f22720g = interfaceC14221a;
    }
}
