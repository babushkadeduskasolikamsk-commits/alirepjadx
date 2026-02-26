package com.alibaba.aliexpresshd.firebase.repositories;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker", m58029f = "SaveLastOpenV2Worker.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT}, m58032m = "sendWithOldNetworkLayer", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SaveLastOpenV2Worker$sendWithOldNetworkLayer$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveLastOpenV2Worker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveLastOpenV2Worker$sendWithOldNetworkLayer$1(SaveLastOpenV2Worker saveLastOpenV2Worker, Continuation<? super SaveLastOpenV2Worker$sendWithOldNetworkLayer$1> continuation) {
        super(continuation);
        this.this$0 = saveLastOpenV2Worker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m17485s(null, 0L, null, null, null, this);
    }
}
