package com.aliexpress.aer.aernetwork.core.compatibility;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;
import p519qh.AbstractC20482e;

/* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.d */
/* loaded from: classes4.dex */
public final class C4598d implements InterfaceC0180a {

    /* renamed from: a */
    public final Request f16702a;

    /* renamed from: b */
    public InterfaceC14221a f16703b;

    /* renamed from: c */
    public final int f16704c;

    /* renamed from: d */
    public final String f16705d;

    public C4598d(Request newRequest, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(newRequest, "newRequest");
        this.f16702a = newRequest;
        this.f16703b = interfaceC14221a;
        this.f16705d = AbstractC20482e.m65484a(newRequest);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Object getBody() {
        return null;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f16704c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        com.aliexpress.aer.core.network.model.request.parts.CachePolicy cachePolicy = this.f16702a.getCachePolicy();
        if (Intrinsics.areEqual(cachePolicy, CachePolicy.CacheOrFail.INSTANCE)) {
            return com.aliexpress.aer.aernetwork.core.CachePolicy.CACHE_OR_FAIL;
        }
        if (Intrinsics.areEqual(cachePolicy, CachePolicy.CacheOrLoad.INSTANCE)) {
            return com.aliexpress.aer.aernetwork.core.CachePolicy.CACHE_OR_LOAD;
        }
        if (Intrinsics.areEqual(cachePolicy, CachePolicy.ClientDefault.INSTANCE)) {
            return com.aliexpress.aer.aernetwork.core.CachePolicy.DEFAULT;
        }
        if (Intrinsics.areEqual(cachePolicy, CachePolicy.IgnoreCache.INSTANCE)) {
            return com.aliexpress.aer.aernetwork.core.CachePolicy.IGNORE_CACHE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f16703b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f16702a.getHeaders();
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f16705d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        Task task = this.f16702a.getTask();
        if (task instanceof Task.Delete) {
            return Method.DELETE;
        }
        if (task instanceof Task.Get) {
            return Method.GET;
        }
        if (Intrinsics.areEqual(task, Task.Options.INSTANCE)) {
            return Method.OPTIONS;
        }
        if (task instanceof Task.Patch) {
            return Method.PATCH;
        }
        if (task instanceof Task.Post) {
            return Method.POST;
        }
        if (task instanceof Task.Put) {
            return Method.PUT;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f16702a.getResponseClass();
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        RetryPolicy retryPolicy = this.f16702a.getRetryPolicy();
        return new C5225a(retryPolicy.getCount(), (int) retryPolicy.getMinDelay(), (int) retryPolicy.getMaxDelay(), retryPolicy.getDelayRaiseFactor(), retryPolicy.getIgnoredHttpCodes());
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return AbstractC20482e.m65485b(this.f16702a);
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f16703b = interfaceC14221a;
    }
}
