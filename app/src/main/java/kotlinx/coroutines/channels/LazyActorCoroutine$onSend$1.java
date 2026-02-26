package kotlinx.coroutines.channels;

import android.support.v4.media.AbstractC0272a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.selects.InterfaceC18485j;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
final /* synthetic */ class LazyActorCoroutine$onSend$1 extends FunctionReferenceImpl implements Function3<AbstractC18217n, InterfaceC18485j, Object, Unit> {
    public static final LazyActorCoroutine$onSend$1 INSTANCE = new LazyActorCoroutine$onSend$1();

    public LazyActorCoroutine$onSend$1() {
        super(3, AbstractC18217n.class, "onSendRegFunction", "onSendRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC18217n abstractC18217n, InterfaceC18485j interfaceC18485j, Object obj) {
        AbstractC0272a.m854a(abstractC18217n);
        invoke2((AbstractC18217n) null, interfaceC18485j, obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC18217n abstractC18217n, InterfaceC18485j interfaceC18485j, Object obj) {
        AbstractC18217n.m58600g1(abstractC18217n, interfaceC18485j, obj);
    }
}
