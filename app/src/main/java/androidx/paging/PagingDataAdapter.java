package androidx.paging;

import androidx.paging.AbstractC2397p;
import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.C2595b;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public abstract class PagingDataAdapter extends RecyclerView.Adapter {

    /* renamed from: d */
    public boolean f8427d;

    /* renamed from: e */
    public final AsyncPagingDataDiffer f8428e;

    /* renamed from: f */
    public final InterfaceC18294d f8429f;

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "T", "Landroidx/recyclerview/widget/RecyclerView$z;", "VH", "", "invoke", "()V", "considerAllowingStateRestoration"}, m57992k = 3, m57993mv = {1, 4, 2})
    /* renamed from: androidx.paging.PagingDataAdapter$1 */
    public static final class C23241 extends Lambda implements Function0<Unit> {
        public C23241() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (PagingDataAdapter.this.m11884j() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT || PagingDataAdapter.this.f8427d) {
                return;
            }
            PagingDataAdapter.this.mo11115H(RecyclerView.Adapter.StateRestorationPolicy.ALLOW);
        }
    }

    /* renamed from: androidx.paging.PagingDataAdapter$a */
    public static final class C2325a extends RecyclerView.AbstractC2567i {

        /* renamed from: b */
        public final /* synthetic */ C23241 f8431b;

        public C2325a(C23241 c23241) {
            this.f8431b = c23241;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: d */
        public void mo11124d(int i11, int i12) {
            this.f8431b.invoke2();
            PagingDataAdapter.this.mo11880I(this);
            super.mo11124d(i11, i12);
        }
    }

    /* renamed from: androidx.paging.PagingDataAdapter$b */
    public static final class C2326b implements Function1 {

        /* renamed from: a */
        public boolean f8432a = true;

        /* renamed from: c */
        public final /* synthetic */ C23241 f8434c;

        public C2326b(C23241 c23241) {
            this.f8434c = c23241;
        }

        /* renamed from: a */
        public void m11125a(C2349d loadStates) {
            Intrinsics.checkNotNullParameter(loadStates, "loadStates");
            if (this.f8432a) {
                this.f8432a = false;
            } else if (loadStates.m11184f().m11326g() instanceof AbstractC2397p.c) {
                this.f8434c.invoke2();
                PagingDataAdapter.this.m11118M(this);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11125a((C2349d) obj);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ PagingDataAdapter(AbstractC2602i.f fVar, AbstractC18385i0 abstractC18385i0, AbstractC18385i0 abstractC18385i02, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i11 & 2) != 0 ? C18527z0.m59438c() : abstractC18385i0, (i11 & 4) != 0 ? C18527z0.m59436a() : abstractC18385i02);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: H */
    public void mo11115H(RecyclerView.Adapter.StateRestorationPolicy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f8427d = true;
        super.mo11115H(strategy);
    }

    /* renamed from: K */
    public final void m11116K(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8428e.m10939f(listener);
    }

    /* renamed from: L */
    public final Object m11117L(int i11) {
        return this.f8428e.m10942i(i11);
    }

    /* renamed from: M */
    public final void m11118M(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8428e.m10945l(listener);
    }

    /* renamed from: N */
    public final void m11119N() {
        this.f8428e.m10946m();
    }

    /* renamed from: O */
    public final Object m11120O(C2359g0 c2359g0, Continuation continuation) {
        Object objM10947n = this.f8428e.m10947n(c2359g0, continuation);
        return objM10947n == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM10947n : Unit.INSTANCE;
    }

    /* renamed from: P */
    public final ConcatAdapter m11121P(final AbstractC2400q header, final AbstractC2400q footer) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(footer, "footer");
        m11116K(new Function1<C2349d, Unit>() { // from class: androidx.paging.PagingDataAdapter$withLoadStateHeaderAndFooter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2349d c2349d) {
                invoke2(c2349d);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C2349d loadStates) {
                Intrinsics.checkNotNullParameter(loadStates, "loadStates");
                header.m11316N(loadStates.m11182d());
                footer.m11316N(loadStates.m11180b());
            }
        });
        return new ConcatAdapter(header, this, footer);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f8428e.m10943j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: h */
    public final long mo11123h(int i11) {
        return super.mo11123h(i11);
    }

    public PagingDataAdapter(AbstractC2602i.f diffCallback, AbstractC18385i0 mainDispatcher, AbstractC18385i0 workerDispatcher) {
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(workerDispatcher, "workerDispatcher");
        AsyncPagingDataDiffer asyncPagingDataDiffer = new AsyncPagingDataDiffer(diffCallback, new C2595b(this), mainDispatcher, workerDispatcher);
        this.f8428e = asyncPagingDataDiffer;
        super.mo11115H(RecyclerView.Adapter.StateRestorationPolicy.PREVENT);
        C23241 c23241 = new C23241();
        mo11878F(new C2325a(c23241));
        m11116K(new C2326b(c23241));
        this.f8429f = asyncPagingDataDiffer.m10944k();
    }
}
