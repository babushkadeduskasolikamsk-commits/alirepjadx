package ru.aliexpress.mixer.experimental.data.dataSources;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource", m58029f = "OnlineDataSource.kt", m58030i = {0}, m58031l = {20}, m58032m = "getTemplate", m58033n = {"this"}, m58034s = {"L$0"})
/* loaded from: classes3.dex */
public final class OnlineDataSource$getTemplate$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OnlineDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineDataSource$getTemplate$1(OnlineDataSource onlineDataSource, Continuation<? super OnlineDataSource$getTemplate$1> continuation) {
        super(continuation);
        this.this$0 = onlineDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo20538a(null, this);
    }
}
