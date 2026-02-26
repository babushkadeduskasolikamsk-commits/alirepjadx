package com.aliexpress.aer.core.analytics.aer.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository", m58029f = "TrackerDatabaseRepository.kt", m58030i = {0, 0, 1}, m58031l = {128, 107}, m58032m = "getEvents", m58033n = {"$this$withLock_u24default$iv", "minBucketSize", "$this$withLock_u24default$iv"}, m58034s = {"L$0", "I$0", "L$0"})
/* loaded from: classes.dex */
public final class TrackerDatabaseRepository$getEvents$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TrackerDatabaseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackerDatabaseRepository$getEvents$1(TrackerDatabaseRepository trackerDatabaseRepository, Continuation<? super TrackerDatabaseRepository$getEvents$1> continuation) {
        super(continuation);
        this.this$0 = trackerDatabaseRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo19871a(0, this);
    }
}
