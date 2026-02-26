package com.aliexpress.aer.login.tools.data.repositories;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.tools.data.repositories.ProcessRepositoryImpl", m58029f = "ProcessRepositoryImpl.kt", m58030i = {0}, m58031l = {23}, m58032m = UCCore.LEGACY_EVENT_INIT, m58033n = {AgooConstants.MESSAGE_BODY}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class ProcessRepositoryImpl$init$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProcessRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessRepositoryImpl$init$1(ProcessRepositoryImpl processRepositoryImpl, Continuation<? super ProcessRepositoryImpl$init$1> continuation) {
        super(continuation);
        this.this$0 = processRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo23227a(null, this);
    }
}
