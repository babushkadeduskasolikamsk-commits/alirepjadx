package androidx.paging.multicast;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18520x1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public final class SharedFlowProducer {

    /* renamed from: a */
    public final InterfaceC18512v1 f8565a;

    /* renamed from: b */
    public final InterfaceC18448n0 f8566b;

    /* renamed from: c */
    public final InterfaceC18294d f8567c;

    /* renamed from: d */
    public final Function2 f8568d;

    public SharedFlowProducer(InterfaceC18448n0 scope, InterfaceC18294d src, Function2 sendUpsteamMessage) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(sendUpsteamMessage, "sendUpsteamMessage");
        this.f8566b = scope;
        this.f8567c = src;
        this.f8568d = sendUpsteamMessage;
        this.f8565a = AbstractC18431j.m59116d(scope, null, CoroutineStart.LAZY, new SharedFlowProducer$collectionJob$1(this, null), 1, null);
    }

    /* renamed from: d */
    public final void m11272d() {
        InterfaceC18512v1.a.m59396a(this.f8565a, null, 1, null);
    }

    /* renamed from: e */
    public final Object m11273e(Continuation continuation) {
        Object objM59418e = AbstractC18520x1.m59418e(this.f8565a, continuation);
        return objM59418e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59418e : Unit.INSTANCE;
    }

    /* renamed from: f */
    public final void m11274f() {
        AbstractC18431j.m59116d(this.f8566b, null, null, new SharedFlowProducer$start$1(this, null), 3, null);
    }
}
