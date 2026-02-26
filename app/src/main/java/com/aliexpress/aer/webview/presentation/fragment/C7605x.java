package com.aliexpress.aer.webview.presentation.fragment;

import android.content.Context;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.webview.data.HttpClient;
import com.aliexpress.service.app.AbstractC8160a;
import com.google.gson.C12364d;
import com.google.gson.Gson;
import io.C16834j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p248go.C14936a;
import p483p3.AbstractC20042a;

/* renamed from: com.aliexpress.aer.webview.presentation.fragment.x */
/* loaded from: classes4.dex */
public final class C7605x implements C2169q0.b {

    /* renamed from: a */
    public final Function0 f23569a;

    /* renamed from: b */
    public final C14936a f23570b;

    /* renamed from: c */
    public final Function1 f23571c;

    public C7605x(Function0 provideGeolocationService, C14936a analyticsService, Function1 onPageViewParamsUpdated) {
        Intrinsics.checkNotNullParameter(provideGeolocationService, "provideGeolocationService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(onPageViewParamsUpdated, "onPageViewParamsUpdated");
        this.f23569a = provideGeolocationService;
        this.f23570b = analyticsService;
        this.f23571c = onPageViewParamsUpdated;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Gson gson = new Gson();
        Gson gsonM44618c = new C12364d().m44619d().m44618c();
        Context applicationContext = AbstractC8160a.m30717b().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        HttpClient httpClient = new HttpClient(applicationContext, gson, this.f23570b);
        Intrinsics.checkNotNull(gsonM44618c);
        return new AerInAppBrowserViewModel(httpClient, gsonM44618c, this.f23569a, this.f23570b, new C16834j(), this.f23571c);
    }
}
