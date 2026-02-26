package ru.aliexpress.mixer.experimental;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.MetaTemplateFetcher", m58029f = "MetaTemplateFetcher.kt", m58030i = {0}, m58031l = {159}, m58032m = "prepareWidget", m58033n = {"name"}, m58034s = {"L$0"})
/* loaded from: classes3.dex */
public final class MetaTemplateFetcher$prepareWidget$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MetaTemplateFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaTemplateFetcher$prepareWidget$1(MetaTemplateFetcher metaTemplateFetcher, Continuation<? super MetaTemplateFetcher$prepareWidget$1> continuation) {
        super(continuation);
        this.this$0 = metaTemplateFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m66921o(null, null, null, this);
    }
}
