package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage", m58029f = "TrackedEventsStorage.kt", m58030i = {0, 0}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 61}, m58032m = "saveEvents", m58033n = {"list", "$this$withLock_u24default$iv"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes.dex */
public final class TrackedEventsStorage$saveEvents$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TrackedEventsStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackedEventsStorage$saveEvents$1(TrackedEventsStorage trackedEventsStorage, Continuation<? super TrackedEventsStorage$saveEvents$1> continuation) {
        super(continuation);
        this.this$0 = trackedEventsStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m19900r(null, this);
    }
}
