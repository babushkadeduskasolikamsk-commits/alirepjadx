package com.p130vk.api.sdk;

import com.p130vk.api.sdk.InterfaceC13329k;
import com.p130vk.api.sdk.chain.AbstractC13308b;
import com.p130vk.api.sdk.chain.ApiMethodPriorityChainCall;
import com.p130vk.api.sdk.chain.C13307a;
import com.p130vk.api.sdk.chain.C13309c;
import com.p130vk.api.sdk.chain.C13310d;
import com.p130vk.api.sdk.chain.C13311e;
import com.p130vk.api.sdk.chain.C13312f;
import com.p130vk.api.sdk.chain.C13314h;
import com.p130vk.api.sdk.chain.ValidationHandlerChainCall;
import com.p130vk.api.sdk.okhttp.C13346d;
import com.p130vk.api.sdk.okhttp.C13347e;
import com.p130vk.api.sdk.okhttp.OkHttpExecutor;
import com.p130vk.api.sdk.utils.RateLimitTokenBackoff;
import i60.C15324a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public class VKApiManager {

    /* renamed from: a */
    public final VKApiConfig f39626a;

    /* renamed from: b */
    public final Lazy f39627b;

    /* renamed from: c */
    public final InterfaceC13329k.d f39628c;

    /* renamed from: d */
    public final InterfaceC13329k f39629d;

    /* renamed from: e */
    public final Lazy f39630e;

    public VKApiManager(VKApiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f39626a = config;
        this.f39627b = LazyKt.lazy(new Function0<RateLimitTokenBackoff>() { // from class: com.vk.api.sdk.VKApiManager$rateLimitBackoff$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RateLimitTokenBackoff invoke() {
                return new RateLimitTokenBackoff(new RateLimitTokenBackoff.TokenPrefStore(this.this$0.m47500f().m47472e()), this.this$0.m47500f().m47483p(), 0L, 0.0f, null, 28, null);
            }
        });
        this.f39628c = new InterfaceC13329k.d();
        this.f39629d = config.m47487t();
        this.f39630e = LazyKt.lazy(new Function0<OkHttpExecutor>() { // from class: com.vk.api.sdk.VKApiManager$executor$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final OkHttpExecutor invoke() {
                return new OkHttpExecutor(new C13346d(this.this$0.m47500f()));
            }
        });
    }

    /* renamed from: a */
    public AbstractC13308b m47495a(C13333o call, InterfaceC13328j interfaceC13328j) {
        Intrinsics.checkNotNullParameter(call, "call");
        return new C13311e(this, m47501g(), new C13347e.a().m47667f(call), (String) this.f39626a.m47475h().getValue(), this.f39626a.m47478k(), interfaceC13328j);
    }

    /* renamed from: b */
    public C13314h m47496b(C13333o call, AbstractC13308b chainCall) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(chainCall, "chainCall");
        return new C13314h(this, call.m47580e(), C15324a.f45330a, chainCall);
    }

    /* renamed from: c */
    public ValidationHandlerChainCall m47497c(int i11, AbstractC13308b chainCall) {
        Intrinsics.checkNotNullParameter(chainCall, "chainCall");
        return new ValidationHandlerChainCall(this, i11, chainCall, this.f39628c);
    }

    /* renamed from: d */
    public final Object m47498d(C13333o call, InterfaceC13328j interfaceC13328j) {
        Intrinsics.checkNotNullParameter(call, "call");
        return m47499e(m47507m(call, m47495a(call, interfaceC13328j)));
    }

    /* renamed from: e */
    public Object m47499e(AbstractC13308b cc2) {
        Intrinsics.checkNotNullParameter(cc2, "cc");
        Object objMo47515a = cc2.mo47515a(new C13307a());
        Intrinsics.checkNotNull(objMo47515a);
        return objMo47515a;
    }

    /* renamed from: f */
    public final VKApiConfig m47500f() {
        return this.f39626a;
    }

    /* renamed from: g */
    public OkHttpExecutor m47501g() {
        return (OkHttpExecutor) this.f39630e.getValue();
    }

    /* renamed from: h */
    public final InterfaceC13324i m47502h() {
        return null;
    }

    /* renamed from: i */
    public final RateLimitTokenBackoff m47503i() {
        return (RateLimitTokenBackoff) this.f39627b.getValue();
    }

    /* renamed from: j */
    public final InterfaceC13329k m47504j() {
        return this.f39629d;
    }

    /* renamed from: k */
    public final void m47505k(String accessToken, String str) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        m47501g().m47635q(accessToken, str);
    }

    /* renamed from: l */
    public final void m47506l(Lazy credentialsProvider) {
        Intrinsics.checkNotNullParameter(credentialsProvider, "credentialsProvider");
        m47501g().m47636r(credentialsProvider);
    }

    /* renamed from: m */
    public AbstractC13308b m47507m(C13333o call, AbstractC13308b chainCall) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(chainCall, "chainCall");
        if (!call.m47581f()) {
            chainCall = m47497c(call.m47580e(), chainCall);
        }
        C13312f c13312f = new C13312f(this, call.m47578c(), m47503i(), m47496b(call, new C13310d(this, new ApiMethodPriorityChainCall(this, chainCall, call, this.f39626a.m47470c()), 1)));
        return call.m47580e() > 0 ? new C13309c(this, call.m47580e(), c13312f) : c13312f;
    }
}
