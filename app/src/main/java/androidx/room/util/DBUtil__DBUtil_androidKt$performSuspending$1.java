package androidx.room.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.room.util.DBUtil__DBUtil_androidKt", m58029f = "DBUtil.android.kt", m58030i = {1, 1, 1, 1}, m58031l = {249, 251, 251}, m58032m = "performSuspending", m58033n = {"db", "block", "isReadOnly", "inTransaction"}, m58034s = {"L$0", "L$1", "Z$0", "Z$1"})
/* loaded from: classes3.dex */
public final class DBUtil__DBUtil_androidKt$performSuspending$1<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;

    public DBUtil__DBUtil_androidKt$performSuspending$1(Continuation<? super DBUtil__DBUtil_androidKt$performSuspending$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC2744b.m13023f(null, false, false, null, this);
    }
}
