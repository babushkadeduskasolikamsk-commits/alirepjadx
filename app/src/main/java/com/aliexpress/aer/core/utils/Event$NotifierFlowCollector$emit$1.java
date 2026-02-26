package com.aliexpress.aer.core.utils;

import com.aliexpress.aer.core.utils.Event;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.utils.Event$NotifierFlowCollector", m58029f = "Event.kt", m58030i = {}, m58031l = {57}, m58032m = "emit", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class Event$NotifierFlowCollector$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Event.NotifierFlowCollector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Event$NotifierFlowCollector$emit$1(Event.NotifierFlowCollector notifierFlowCollector, Continuation<? super Event$NotifierFlowCollector$emit$1> continuation) {
        super(continuation);
        this.this$0 = notifierFlowCollector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m21513d(0, this);
    }
}
