package com.aliexpress.aer.core.cookie;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.cookie.AerCookieManager", m58029f = "AerCookieManager.kt", m58030i = {0, 1}, m58031l = {84, 59}, m58032m = "clearUserCookies", m58033n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class AerCookieManager$clearUserCookies$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AerCookieManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerCookieManager$clearUserCookies$1(AerCookieManager aerCookieManager, Continuation<? super AerCookieManager$clearUserCookies$1> continuation) {
        super(continuation);
        this.this$0 = aerCookieManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20224e(this);
    }
}
