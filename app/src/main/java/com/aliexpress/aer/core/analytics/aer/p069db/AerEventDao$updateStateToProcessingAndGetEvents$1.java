package com.aliexpress.aer.core.analytics.aer.p069db;

import com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.db.AerEventDao$DefaultImpls", m58029f = "AerEventDao.kt", m58030i = {0, 1}, m58031l = {56, 58}, m58032m = "updateStateToProcessingAndGetEvents", m58033n = {"$this", "items"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes.dex */
public final class AerEventDao$updateStateToProcessingAndGetEvents$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public AerEventDao$updateStateToProcessingAndGetEvents$1(Continuation<? super AerEventDao$updateStateToProcessingAndGetEvents$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AerEventDao.DefaultImpls.m19731b(null, 0, 0, this);
    }
}
