package com.aliexpress.aer.login.p077ui.loginByPhone;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneFreshViewModel", m58029f = "BaseLoginByPhoneFreshViewModel.kt", m58030i = {}, m58031l = {103}, m58032m = "tryToRequestCode", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class BaseLoginByPhoneFreshViewModel$tryToRequestCode$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseLoginByPhoneFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoginByPhoneFreshViewModel$tryToRequestCode$1(BaseLoginByPhoneFreshViewModel baseLoginByPhoneFreshViewModel, Continuation<? super BaseLoginByPhoneFreshViewModel$tryToRequestCode$1> continuation) {
        super(continuation);
        this.this$0 = baseLoginByPhoneFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m24199i0(null, null, this);
    }
}
