package androidx.paging;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.flow.InterfaceC18297e;

/* loaded from: classes3.dex */
public final class PagingDataDiffer$collectFrom$2$invokeSuspend$$inlined$collect$1 implements InterfaceC18297e {

    /* renamed from: a */
    public final /* synthetic */ PagingDataDiffer$collectFrom$2 f8446a;

    public PagingDataDiffer$collectFrom$2$invokeSuspend$$inlined$collect$1(PagingDataDiffer$collectFrom$2 pagingDataDiffer$collectFrom$2) {
        this.f8446a = pagingDataDiffer$collectFrom$2;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18297e
    public Object emit(Object obj, Continuation continuation) {
        Object objM58946g = AbstractC18380h.m58946g(this.f8446a.this$0.f8445k, new C2327x36210220((PageEvent) obj, null, this), continuation);
        return objM58946g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58946g : Unit.INSTANCE;
    }
}
