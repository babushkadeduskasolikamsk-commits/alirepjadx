package com.aliexpress.aer.core.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.security.SecureCacheRepositoryImpl", m58029f = "SecureCacheRepositoryImpl.kt", m58030i = {}, m58031l = {43}, m58032m = "getCacheData", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class SecureCacheRepositoryImpl$getCacheData$3 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SecureCacheRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureCacheRepositoryImpl$getCacheData$3(SecureCacheRepositoryImpl secureCacheRepositoryImpl, Continuation<? super SecureCacheRepositoryImpl$getCacheData$3> continuation) {
        super(continuation);
        this.this$0 = secureCacheRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo21443a(null, this);
    }
}
