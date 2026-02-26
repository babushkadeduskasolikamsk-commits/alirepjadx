package com.yandex.pay.internal.strategy.chrome.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity", m58029f = "ChromeTabPaymentActivity.kt", m58030i = {}, m58031l = {108}, m58032m = "collectStates", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChromeTabPaymentActivity$collectStates$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChromeTabPaymentActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChromeTabPaymentActivity$collectStates$1(ChromeTabPaymentActivity chromeTabPaymentActivity, Continuation<? super ChromeTabPaymentActivity$collectStates$1> continuation) {
        super(continuation);
        this.this$0 = chromeTabPaymentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m48962x2(this);
    }
}
