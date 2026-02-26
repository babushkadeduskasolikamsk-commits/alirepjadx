package com.aliexpress.aer.core.redirect;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.ShopRedirectHandler", m58029f = "RedirectHandler.kt", m58030i = {}, m58031l = {191}, m58032m = "processLink", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ShopRedirectHandler$processLink$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShopRedirectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopRedirectHandler$processLink$1(ShopRedirectHandler shopRedirectHandler, Continuation<? super ShopRedirectHandler$processLink$1> continuation) {
        super(continuation);
        this.this$0 = shopRedirectHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo21335a(null, this);
    }
}
