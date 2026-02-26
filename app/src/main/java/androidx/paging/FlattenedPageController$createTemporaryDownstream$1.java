package androidx.paging;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\u0086@"}, m57991d2 = {"createTemporaryDownstream", "", "T", "continuation", "Lkotlin/coroutines/Continuation;", "Landroidx/paging/TemporaryDownstream;"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.FlattenedPageController", m58029f = "CachedPageEventFlow.kt", m58030i = {0, 0, 1, 1, 1}, m58031l = {SecExceptionCode.SEC_ERROR_STA_INVALID_ENCRYPTED_DATA, 188}, m58032m = "createTemporaryDownstream", m58033n = {"this", "$this$withLock$iv", "$this$withLock$iv", "snap", "index$iv"}, m58034s = {"L$0", "L$1", "L$0", "L$2", "I$0"})
/* loaded from: classes3.dex */
public final class FlattenedPageController$createTemporaryDownstream$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlattenedPageController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlattenedPageController$createTemporaryDownstream$1(FlattenedPageController flattenedPageController, Continuation continuation) {
        super(continuation);
        this.this$0 = flattenedPageController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m10977a(this);
    }
}
