package com.aliexpress.aer.core.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.security.Base64SecureCacheRepository", m58029f = "Base64SecureCacheRepository.kt", m58030i = {}, m58031l = {97}, m58032m = "getCacheData", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class Base64SecureCacheRepository$getCacheData$5 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Base64SecureCacheRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Base64SecureCacheRepository$getCacheData$5(Base64SecureCacheRepository base64SecureCacheRepository, Continuation<? super Base64SecureCacheRepository$getCacheData$5> continuation) {
        super(continuation);
        this.this$0 = base64SecureCacheRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo21443a(null, this);
    }
}
