package com.yandex.pay.data.rum;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.data.rum.RumReporterImpl", m58029f = "RumReporterImpl.kt", m58030i = {}, m58031l = {32}, m58032m = "sendEvent-0E7RQCE", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RumReporterImpl$sendEvent$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RumReporterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RumReporterImpl$sendEvent$1(RumReporterImpl rumReporterImpl, Continuation<? super RumReporterImpl$sendEvent$1> continuation) {
        super(continuation);
        this.this$0 = rumReporterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo48841a = this.this$0.mo48841a(null, null, this);
        return objMo48841a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo48841a : Result.m74316boximpl(objMo48841a);
    }
}
