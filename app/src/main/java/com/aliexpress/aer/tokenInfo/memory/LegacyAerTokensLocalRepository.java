package com.aliexpress.aer.tokenInfo.memory;

import com.aliexpress.aer.tokenInfo.cache.C7473a;
import com.aliexpress.aer.tokenInfo.cache.PullAerTokensFromCache;
import com.aliexpress.aer.tokenInfo.cache.SaveAerTokenDataUseCase;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18384i;
import p652un.C22269a;

/* loaded from: classes.dex */
public final class LegacyAerTokensLocalRepository {

    /* renamed from: a */
    public final PullAerTokensFromCache f23234a;

    /* renamed from: b */
    public final SaveAerTokenDataUseCase f23235b;

    /* renamed from: c */
    public final C7473a f23236c;

    public LegacyAerTokensLocalRepository() {
        C22269a c22269a = C22269a.f66101a;
        this.f23234a = c22269a.m70923a();
        this.f23235b = c22269a.m70928f();
        this.f23236c = c22269a.m70927e();
    }

    /* renamed from: d */
    public void m28434d() {
        AbstractC18384i.m58950b(null, new LegacyAerTokensLocalRepository$clear$1(this, null), 1, null);
    }

    /* renamed from: e */
    public C7475a m28435e() {
        return (C7475a) AbstractC18384i.m58950b(null, new LegacyAerTokensLocalRepository$getTokens$1(this, null), 1, null);
    }

    /* renamed from: f */
    public boolean m28436f() {
        return ((Boolean) AbstractC18384i.m58950b(null, new LegacyAerTokensLocalRepository$markConfirmed$1(this, null), 1, null)).booleanValue();
    }

    /* renamed from: g */
    public boolean m28437g(C7475a tokens) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        return ((Boolean) AbstractC18384i.m58950b(null, new LegacyAerTokensLocalRepository$setTokens$1(this, tokens, null), 1, null)).booleanValue();
    }
}
