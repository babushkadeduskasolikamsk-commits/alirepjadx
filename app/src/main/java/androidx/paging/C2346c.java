package androidx.paging;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.InterfaceC18221r;
import kotlinx.coroutines.flow.InterfaceC18297e;

/* renamed from: androidx.paging.c */
/* loaded from: classes3.dex */
public final class C2346c implements InterfaceC18297e {

    /* renamed from: a */
    public final InterfaceC18221r f8483a;

    public C2346c(InterfaceC18221r channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.f8483a = channel;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18297e
    public Object emit(Object obj, Continuation continuation) {
        Object objMo11151B = this.f8483a.mo11151B(obj, continuation);
        return objMo11151B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo11151B : Unit.INSTANCE;
    }
}
