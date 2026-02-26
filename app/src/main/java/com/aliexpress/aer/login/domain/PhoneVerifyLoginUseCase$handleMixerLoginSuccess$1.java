package com.aliexpress.aer.login.domain;

import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase", m58029f = "PhoneVerifyLoginUseCase.kt", m58030i = {0, 0, 1, 1, 1, 2, 2, 2}, m58031l = {219, Constants.SDK_VERSION_CODE, 224}, m58032m = "handleMixerLoginSuccess", m58033n = {"global", "trackerContext", "global", "trackerContext", "userData", "global", "trackerContext", "userData"}, m58034s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
public final class PhoneVerifyLoginUseCase$handleMixerLoginSuccess$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhoneVerifyLoginUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneVerifyLoginUseCase$handleMixerLoginSuccess$1(PhoneVerifyLoginUseCase phoneVerifyLoginUseCase, Continuation<? super PhoneVerifyLoginUseCase$handleMixerLoginSuccess$1> continuation) {
        super(continuation);
        this.this$0 = phoneVerifyLoginUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23104o(null, this);
    }
}
