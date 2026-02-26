package com.alibaba.aliexpresshd.firebase.repositories;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker", m58029f = "SaveLastOpenWorker.kt", m58030i = {}, m58031l = {49}, m58032m = "doWork", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SaveLastOpenWorker$doWork$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveLastOpenWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveLastOpenWorker$doWork$1(SaveLastOpenWorker saveLastOpenWorker, Continuation<? super SaveLastOpenWorker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = saveLastOpenWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo13708d(this);
    }
}
