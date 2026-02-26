package com.p130vk.api.sdk.chain;

import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.exceptions.RateLimitReachedException;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import com.p130vk.api.sdk.utils.RateLimitTokenBackoff;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.chain.f */
/* loaded from: classes5.dex */
public final class C13312f extends AbstractC13308b {

    /* renamed from: e */
    public static final a f39661e = new a(null);

    /* renamed from: b */
    public final String f39662b;

    /* renamed from: c */
    public final RateLimitTokenBackoff f39663c;

    /* renamed from: d */
    public final AbstractC13308b f39664d;

    /* renamed from: com.vk.api.sdk.chain.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13312f(VKApiManager manager, String method, RateLimitTokenBackoff backoff, AbstractC13308b chainCall) {
        super(manager);
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(backoff, "backoff");
        Intrinsics.checkNotNullParameter(chainCall, "chainCall");
        this.f39662b = method;
        this.f39663c = backoff;
        this.f39664d = chainCall;
    }

    @Override // com.p130vk.api.sdk.chain.AbstractC13308b
    /* renamed from: a */
    public Object mo47515a(C13307a args) throws VKApiExecutionException {
        Intrinsics.checkNotNullParameter(args, "args");
        if (this.f39663c.m47752d(this.f39662b)) {
            throw new RateLimitReachedException(this.f39662b, "Rate limit reached.");
        }
        this.f39663c.m47751c(this.f39662b);
        try {
            return this.f39664d.mo47515a(args);
        } catch (VKApiExecutionException e11) {
            if (e11.isRateLimitReachedError()) {
                this.f39663c.m47749a(this.f39662b);
                m47531c("Rate limit reached.", e11);
            }
            throw e11;
        }
    }
}
