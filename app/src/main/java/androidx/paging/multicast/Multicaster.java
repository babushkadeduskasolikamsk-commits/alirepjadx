package androidx.paging.multicast;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class Multicaster {

    /* renamed from: a */
    public final Lazy f8556a;

    /* renamed from: b */
    public final InterfaceC18294d f8557b;

    /* renamed from: c */
    public final InterfaceC18448n0 f8558c;

    /* renamed from: d */
    public final InterfaceC18294d f8559d;

    /* renamed from: e */
    public final boolean f8560e;

    /* renamed from: f */
    public final Function2 f8561f;

    /* renamed from: g */
    public final boolean f8562g;

    public Multicaster(InterfaceC18448n0 scope, final int i11, InterfaceC18294d source, boolean z11, Function2 onEach, boolean z12) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onEach, "onEach");
        this.f8558c = scope;
        this.f8559d = source;
        this.f8560e = z11;
        this.f8561f = onEach;
        this.f8562g = z12;
        this.f8556a = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ChannelManager>() { // from class: androidx.paging.multicast.Multicaster$channelManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ChannelManager invoke() {
                return new ChannelManager(this.this$0.f8558c, i11, this.this$0.f8560e, this.this$0.f8561f, this.this$0.f8562g, this.this$0.f8559d);
            }
        });
        this.f8557b = AbstractC18300f.m58786J(new Multicaster$flow$1(this, null));
    }

    /* renamed from: g */
    public final Object m11266g(Continuation continuation) {
        Object objM11235h = m11267h().m11235h(continuation);
        return objM11235h == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11235h : Unit.INSTANCE;
    }

    /* renamed from: h */
    public final ChannelManager m11267h() {
        return (ChannelManager) this.f8556a.getValue();
    }

    /* renamed from: i */
    public final InterfaceC18294d m11268i() {
        return this.f8557b;
    }

    public /* synthetic */ Multicaster(InterfaceC18448n0 interfaceC18448n0, int i11, InterfaceC18294d interfaceC18294d, boolean z11, Function2 function2, boolean z12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC18448n0, (i12 & 2) != 0 ? 0 : i11, interfaceC18294d, (i12 & 8) != 0 ? false : z11, function2, (i12 & 32) != 0 ? false : z12);
    }
}
