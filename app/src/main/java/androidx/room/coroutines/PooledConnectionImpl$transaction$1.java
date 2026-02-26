package androidx.room.coroutines;

import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "androidx.room.coroutines.PooledConnectionImpl", m58029f = "ConnectionPoolImpl.kt", m58030i = {0, 0, 1, 1, 4}, m58031l = {395, SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR, 412, 412, 412}, m58032m = "transaction", m58033n = {"this", "block", "this", "success", UCCore.EVENT_EXCEPTION}, m58034s = {"L$0", "L$1", "L$0", "I$0", "L$0"})
/* loaded from: classes3.dex */
public final class PooledConnectionImpl$transaction$1<R> extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PooledConnectionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PooledConnectionImpl$transaction$1(PooledConnectionImpl pooledConnectionImpl, Continuation<? super PooledConnectionImpl$transaction$1> continuation) {
        super(continuation);
        this.this$0 = pooledConnectionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m12795p(null, null, this);
    }
}
