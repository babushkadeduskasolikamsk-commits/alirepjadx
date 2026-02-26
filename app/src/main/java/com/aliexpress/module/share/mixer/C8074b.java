package com.aliexpress.module.share.mixer;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.module.share.mixer.b */
/* loaded from: classes4.dex */
public final class C8074b implements InterfaceC0180a {

    /* renamed from: a */
    public final MixerShareContentBody f24848a;

    /* renamed from: b */
    public InterfaceC14221a f24849b;

    /* renamed from: c */
    public final int f24850c;

    /* renamed from: d */
    public final Class f24851d;

    /* renamed from: e */
    public final Method f24852e;

    /* renamed from: f */
    public final Map f24853f;

    /* renamed from: g */
    public final String f24854g;

    /* renamed from: h */
    public final String f24855h;

    public C8074b(MixerShareContentBody body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f24848a = body;
        this.f24849b = interfaceC14221a;
        this.f24851d = GetShareContentResponse.class;
        this.f24852e = Method.POST;
        this.f24853f = MapsKt.emptyMap();
        this.f24854g = "v1/sharing-content";
        this.f24855h = "v2/social/sharing/" + getKey();
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MixerShareContentBody getBody() {
        return this.f24848a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f24850c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f24849b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f24853f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f24854g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f24852e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f24851d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f24855h;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f24849b = interfaceC14221a;
    }

    public /* synthetic */ C8074b(MixerShareContentBody mixerShareContentBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mixerShareContentBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
