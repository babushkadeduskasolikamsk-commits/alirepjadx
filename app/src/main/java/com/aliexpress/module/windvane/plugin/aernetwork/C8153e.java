package com.aliexpress.module.windvane.plugin.aernetwork;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.module.windvane.plugin.aernetwork.pojo.AerRequestDTO;
import com.aliexpress.module.windvane.plugin.aernetwork.pojo.AerResponseDTO;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p167du.AbstractC14084b;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.e */
/* loaded from: classes4.dex */
public final class C8153e implements InterfaceC8150b {

    /* renamed from: b */
    public static final a f25126b = new a(null);

    /* renamed from: a */
    public final ExecutorService f25127a;

    /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.e$b */
    public static final class b implements InterfaceC14221a {

        /* renamed from: b */
        public final /* synthetic */ WVCallBackContext f25129b;

        /* renamed from: c */
        public final /* synthetic */ WeakReference f25130c;

        /* renamed from: d */
        public final /* synthetic */ String f25131d;

        public b(WVCallBackContext wVCallBackContext, WeakReference weakReference, String str) {
            this.f25129b = wVCallBackContext;
            this.f25130c = weakReference;
            this.f25131d = str;
        }

        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C8153e.this.m30679j(result, this.f25129b, this.f25130c, this.f25131d);
        }
    }

    public C8153e(ExecutorService executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f25127a = executor;
    }

    /* renamed from: e */
    public static final void m30673e(C8153e c8153e, WVCallBackContext wVCallBackContext, WeakReference weakReference, AerRequestDTO aerRequestDTO, AERNetworkClient aERNetworkClient) {
        b bVarM30676g = c8153e.m30676g(wVCallBackContext, weakReference, aerRequestDTO.getPath());
        String token = wVCallBackContext.getToken();
        Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
        AERNetworkClient.m19198p(aERNetworkClient, AbstractC14084b.m49770f(aerRequestDTO, token, bVarM30676g), false, 2, null);
    }

    /* renamed from: l */
    public static final void m30674l(Runnable runnable, WeakReference weakReference, WVCallBackContext wVCallBackContext) {
        try {
            runnable.run();
        } catch (Throwable th2) {
            AbstractC14084b.m49769e(th2, "AerNetworkExecutorImpl");
            InterfaceC8149a interfaceC8149a = (InterfaceC8149a) weakReference.get();
            if (interfaceC8149a != null) {
                interfaceC8149a.success(wVCallBackContext, AbstractC14084b.m49768d(th2));
            }
        }
    }

    @Override // com.aliexpress.module.windvane.plugin.aernetwork.InterfaceC8150b
    /* renamed from: a */
    public void mo30669a(final AERNetworkClient aerNetworkClient, final AerRequestDTO aerRequestDTO, final WVCallBackContext callback, final WeakReference aerNetworkCallbackRef) {
        Intrinsics.checkNotNullParameter(aerNetworkClient, "aerNetworkClient");
        Intrinsics.checkNotNullParameter(aerRequestDTO, "aerRequestDTO");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(aerNetworkCallbackRef, "aerNetworkCallbackRef");
        m30680k(this.f25127a, callback, aerNetworkCallbackRef, new Runnable() { // from class: com.aliexpress.module.windvane.plugin.aernetwork.c
            @Override // java.lang.Runnable
            public final void run() {
                C8153e.m30673e(this.f25118a, callback, aerNetworkCallbackRef, aerRequestDTO, aerNetworkClient);
            }
        });
    }

    /* renamed from: f */
    public final AerResponseDTO m30675f(AERBusinessResult aERBusinessResult, String str) {
        return aERBusinessResult.getData() instanceof Throwable ? m30677h(aERBusinessResult, str) : m30678i(aERBusinessResult, str);
    }

    /* renamed from: g */
    public final b m30676g(WVCallBackContext wVCallBackContext, WeakReference weakReference, String str) {
        return new b(wVCallBackContext, weakReference, str);
    }

    /* renamed from: h */
    public final AerResponseDTO m30677h(AERBusinessResult aERBusinessResult, String str) {
        int responseCode = aERBusinessResult.getResponseCode();
        return new AerResponseDTO(new AerResponseDTO.Data(str, aERBusinessResult.getResponseHeaders(), null, Integer.valueOf(responseCode), aERBusinessResult.getData(), 4, null));
    }

    /* renamed from: i */
    public final AerResponseDTO m30678i(AERBusinessResult aERBusinessResult, String str) {
        return new AerResponseDTO(new AerResponseDTO.Data(str, aERBusinessResult.getResponseHeaders(), aERBusinessResult.getData(), Integer.valueOf(aERBusinessResult.getResponseCode()), null, 16, null));
    }

    /* renamed from: j */
    public final void m30679j(AERBusinessResult aERBusinessResult, WVCallBackContext wVCallBackContext, WeakReference weakReference, String str) {
        try {
            String strM44593w = new Gson().m44593w(m30675f(aERBusinessResult, str));
            InterfaceC8149a interfaceC8149a = (InterfaceC8149a) weakReference.get();
            if (interfaceC8149a != null) {
                Intrinsics.checkNotNull(strM44593w);
                interfaceC8149a.success(wVCallBackContext, strM44593w);
            }
        } catch (Throwable th2) {
            AbstractC14084b.m49769e(th2, "AerNetworkExecutorImpl");
            InterfaceC8149a interfaceC8149a2 = (InterfaceC8149a) weakReference.get();
            if (interfaceC8149a2 != null) {
                interfaceC8149a2.success(wVCallBackContext, AbstractC14084b.m49768d(th2));
            }
        }
    }

    /* renamed from: k */
    public final Future m30680k(ExecutorService executorService, final WVCallBackContext wVCallBackContext, final WeakReference weakReference, final Runnable runnable) {
        return executorService.submit(new Runnable() { // from class: com.aliexpress.module.windvane.plugin.aernetwork.d
            @Override // java.lang.Runnable
            public final void run() {
                C8153e.m30674l(runnable, weakReference, wVCallBackContext);
            }
        });
    }

    public /* synthetic */ C8153e(ExecutorService executorService, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Executors.newSingleThreadExecutor() : executorService);
    }
}
