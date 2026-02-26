package com.aliexpress.module.windvane.plugin.aernetwork;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.f */
/* loaded from: classes4.dex */
public final class C8154f implements InterfaceC0180a {

    /* renamed from: i */
    public static final a f25132i = new a(null);

    /* renamed from: a */
    public InterfaceC14221a f25133a;

    /* renamed from: b */
    public final Object f25134b;

    /* renamed from: c */
    public final Map f25135c;

    /* renamed from: d */
    public final Method f25136d;

    /* renamed from: e */
    public final String f25137e;

    /* renamed from: f */
    public final String f25138f;

    /* renamed from: g */
    public final int f25139g;

    /* renamed from: h */
    public final Class f25140h;

    /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C8154f(InterfaceC14221a interfaceC14221a, Object obj, Map headers, Method method, String url, String key) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(key, "key");
        this.f25133a = interfaceC14221a;
        this.f25134b = obj;
        this.f25135c = headers;
        this.f25136d = method;
        this.f25137e = url;
        this.f25138f = key;
        this.f25139g = 81527;
        this.f25140h = Object.class;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Object getBody() {
        return this.f25134b;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f25139g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f25133a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f25135c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f25138f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f25136d;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f25140h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f25137e;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f25133a = interfaceC14221a;
    }
}
