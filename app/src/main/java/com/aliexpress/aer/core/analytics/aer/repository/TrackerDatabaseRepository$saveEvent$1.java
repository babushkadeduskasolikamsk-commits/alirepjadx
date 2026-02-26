package com.aliexpress.aer.core.analytics.aer.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository", m58029f = "TrackerDatabaseRepository.kt", m58030i = {}, m58031l = {44}, m58032m = "saveEvent", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class TrackerDatabaseRepository$saveEvent$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TrackerDatabaseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackerDatabaseRepository$saveEvent$1(TrackerDatabaseRepository trackerDatabaseRepository, Continuation<? super TrackerDatabaseRepository$saveEvent$1> continuation) {
        super(continuation);
        this.this$0 = trackerDatabaseRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo19872b(null, this);
    }
}
