package androidx.datastore.core;

import androidx.datastore.core.DataStoreImpl.InitDataStore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.datastore.core.DataStoreImpl$InitDataStore", m58029f = "DataStoreImpl.kt", m58030i = {0, 1}, m58031l = {430, 434}, m58032m = "doRun", m58033n = {"this", "this"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes.dex */
public final class DataStoreImpl$InitDataStore$doRun$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InitDataStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$InitDataStore$doRun$1(InitDataStore initDataStore, Continuation<? super DataStoreImpl$InitDataStore$doRun$1> continuation) {
        super(continuation);
        this.this$0 = initDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo7950b(this);
    }
}
