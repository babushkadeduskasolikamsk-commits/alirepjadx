package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithRegistrationDelegateImpl", m58029f = "BindPhoneWithRegistrationDelegateImpl.kt", m58030i = {0}, m58031l = {86}, m58032m = "withLoading", m58033n = {"view"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class BindPhoneWithRegistrationDelegateImpl$withLoading$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BindPhoneWithRegistrationDelegateImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithRegistrationDelegateImpl$withLoading$1(BindPhoneWithRegistrationDelegateImpl bindPhoneWithRegistrationDelegateImpl, Continuation<? super BindPhoneWithRegistrationDelegateImpl$withLoading$1> continuation) {
        super(continuation);
        this.this$0 = bindPhoneWithRegistrationDelegateImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m24490h(null, null, this);
    }
}
