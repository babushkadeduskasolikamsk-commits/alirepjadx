package com.aliexpress.aer.login.p077ui.loginByEmail;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p764y.C23082f;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.BaseLoginByEmailViewModel", m58029f = "BaseLoginByEmailViewModel.kt", m58030i = {}, m58031l = {68, C23082f.MEDIUM_LIMITED_MAX_APP_NUM}, m58032m = "login", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class BaseLoginByEmailViewModel$login$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseLoginByEmailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoginByEmailViewModel$login$1(BaseLoginByEmailViewModel baseLoginByEmailViewModel, Continuation<? super BaseLoginByEmailViewModel$login$1> continuation) {
        super(continuation);
        this.this$0 = baseLoginByEmailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23548p0(this);
    }
}
