package androidx.datastore.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.C18213j;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.InterfaceC18210g;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes.dex */
public final class SimpleActor {

    /* renamed from: a */
    public final InterfaceC18448n0 f6559a;

    /* renamed from: b */
    public final Function2 f6560b;

    /* renamed from: c */
    public final InterfaceC18210g f6561c;

    /* renamed from: d */
    public final C1751a f6562d;

    public SimpleActor(InterfaceC18448n0 scope, final Function1 onComplete, final Function2 onUndeliveredElement, Function2 consumeMessage) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(consumeMessage, "consumeMessage");
        this.f6559a = scope;
        this.f6560b = consumeMessage;
        this.f6561c = AbstractC18212i.m58545b(Integer.MAX_VALUE, null, null, 6, null);
        this.f6562d = new C1751a(0);
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) scope.getCoroutineContext().get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 != null) {
            interfaceC18512v1.mo58278s(new Function1<Throwable, Unit>() { // from class: androidx.datastore.core.SimpleActor.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    invoke2(th2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Throwable th2) {
                    Unit unit;
                    onComplete.invoke(th2);
                    this.f6561c.mo11154z(th2);
                    do {
                        Object objM58551f = C18213j.m58551f(this.f6561c.mo58448u());
                        if (objM58551f != null) {
                            onUndeliveredElement.invoke(objM58551f, th2);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                    } while (unit != null);
                }
            });
        }
    }

    /* renamed from: e */
    public final void m7989e(Object obj) throws Throwable {
        Object objMo58426f = this.f6561c.mo58426f(obj);
        if (objMo58426f instanceof C18213j.a) {
            Throwable thM58550e = C18213j.m58550e(objMo58426f);
            if (thM58550e != null) {
                throw thM58550e;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!C18213j.m58554i(objMo58426f)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f6562d.m7993c() == 0) {
            AbstractC18431j.m59116d(this.f6559a, null, null, new SimpleActor$offer$2(this, null), 3, null);
        }
    }
}
