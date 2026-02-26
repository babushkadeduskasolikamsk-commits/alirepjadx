package com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh;

import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel", m58029f = "MergeSocialFreshViewModel.kt", m58030i = {0, 0}, m58031l = {SecExceptionCode.SEC_ERROR_STA_DECRYPT_MISMATCH_KEY_DATA, 313}, m58032m = "handleSuccess", m58033n = {"email", IWaStat.KEY_VERIFY_RESULT}, m58034s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
public final class MergeSocialFreshViewModel$handleSuccess$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MergeSocialFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSocialFreshViewModel$handleSuccess$1(MergeSocialFreshViewModel mergeSocialFreshViewModel, Continuation<? super MergeSocialFreshViewModel$handleSuccess$1> continuation) {
        super(continuation);
        this.this$0 = mergeSocialFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo23526e0(null, null, this);
    }
}
