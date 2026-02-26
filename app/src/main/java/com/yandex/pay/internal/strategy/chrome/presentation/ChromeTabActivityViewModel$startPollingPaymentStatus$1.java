package com.yandex.pay.internal.strategy.chrome.presentation;

import com.aliexpress.module.share.service.interf.GetShortUrlCallback;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel", m58029f = "ChromeTabActivityViewModel.kt", m58030i = {0}, m58031l = {GetShortUrlCallback.OTHER_ERROR}, m58032m = "startPollingPaymentStatus", m58033n = {"this"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class ChromeTabActivityViewModel$startPollingPaymentStatus$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChromeTabActivityViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChromeTabActivityViewModel$startPollingPaymentStatus$1(ChromeTabActivityViewModel chromeTabActivityViewModel, Continuation<? super ChromeTabActivityViewModel$startPollingPaymentStatus$1> continuation) {
        super(continuation);
        this.this$0 = chromeTabActivityViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m48930l0(this);
    }
}
