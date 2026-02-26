package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage", m58029f = "TrackedEventsStorage.kt", m58030i = {0, 1}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 105}, m58032m = "persistEvents", m58033n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes.dex */
public final class TrackedEventsStorage$persistEvents$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TrackedEventsStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackedEventsStorage$persistEvents$1(TrackedEventsStorage trackedEventsStorage, Continuation<? super TrackedEventsStorage$persistEvents$1> continuation) {
        super(continuation);
        this.this$0 = trackedEventsStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m19898p(this);
    }
}
