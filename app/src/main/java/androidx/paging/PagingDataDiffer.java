package androidx.paging;

import androidx.paging.PagePresenter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public abstract class PagingDataDiffer {

    /* renamed from: a */
    public PagePresenter f8435a;

    /* renamed from: b */
    public InterfaceC2393n1 f8436b;

    /* renamed from: c */
    public final C2406t f8437c;

    /* renamed from: d */
    public final CopyOnWriteArrayList f8438d;

    /* renamed from: e */
    public final SingleRunner f8439e;

    /* renamed from: f */
    public volatile boolean f8440f;

    /* renamed from: g */
    public volatile int f8441g;

    /* renamed from: h */
    public final C2329a f8442h;

    /* renamed from: i */
    public final InterfaceC18369w0 f8443i;

    /* renamed from: j */
    public final InterfaceC2352e f8444j;

    /* renamed from: k */
    public final AbstractC18385i0 f8445k;

    /* renamed from: androidx.paging.PagingDataDiffer$a */
    public static final class C2329a implements PagePresenter.InterfaceC2318b {
        public C2329a() {
        }

        @Override // androidx.paging.PagePresenter.InterfaceC2318b
        /* renamed from: a */
        public void mo11102a(int i11, int i12) {
            PagingDataDiffer.this.f8444j.mo10948a(i11, i12);
        }

        @Override // androidx.paging.PagePresenter.InterfaceC2318b
        /* renamed from: b */
        public void mo11103b(int i11, int i12) {
            PagingDataDiffer.this.f8444j.mo10949b(i11, i12);
        }

        @Override // androidx.paging.PagePresenter.InterfaceC2318b
        /* renamed from: c */
        public void mo11104c(int i11, int i12) {
            PagingDataDiffer.this.f8444j.mo10950c(i11, i12);
        }

        @Override // androidx.paging.PagePresenter.InterfaceC2318b
        /* renamed from: d */
        public void mo11105d(LoadType loadType, boolean z11, AbstractC2397p loadState) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(loadState, "loadState");
            if (Intrinsics.areEqual(PagingDataDiffer.this.f8437c.m11332d(loadType, z11), loadState)) {
                return;
            }
            PagingDataDiffer.this.f8437c.m11335g(loadType, z11, loadState);
            C2349d c2349dM11336h = PagingDataDiffer.this.f8437c.m11336h();
            Iterator it = PagingDataDiffer.this.f8438d.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(c2349dM11336h);
            }
        }
    }

    public PagingDataDiffer(InterfaceC2352e differCallback, AbstractC18385i0 mainDispatcher) {
        Intrinsics.checkNotNullParameter(differCallback, "differCallback");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.f8444j = differCallback;
        this.f8445k = mainDispatcher;
        this.f8435a = PagePresenter.f8415f.m11101a();
        C2406t c2406t = new C2406t();
        this.f8437c = c2406t;
        this.f8438d = new CopyOnWriteArrayList();
        this.f8439e = new SingleRunner(false, 1, null);
        this.f8442h = new C2329a();
        this.f8443i = AbstractC18311i1.m58842a(c2406t.m11336h());
        m11141p(new Function1<C2349d, Unit>() { // from class: androidx.paging.PagingDataDiffer.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2349d c2349d) {
                invoke2(c2349d);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C2349d it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PagingDataDiffer.this.f8443i.setValue(it);
            }
        });
    }

    /* renamed from: p */
    public final void m11141p(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8438d.add(listener);
        listener.invoke(this.f8437c.m11336h());
    }

    /* renamed from: q */
    public final Object m11142q(C2359g0 c2359g0, Continuation continuation) {
        Object objM11156c = SingleRunner.m11156c(this.f8439e, 0, new PagingDataDiffer$collectFrom$2(this, c2359g0, null), continuation, 1, null);
        return objM11156c == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11156c : Unit.INSTANCE;
    }

    /* renamed from: r */
    public final void m11143r(C2349d c2349d) {
        if (Intrinsics.areEqual(this.f8437c.m11336h(), c2349d)) {
            return;
        }
        this.f8437c.m11333e(c2349d);
        Iterator it = this.f8438d.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(c2349d);
        }
    }

    /* renamed from: s */
    public final Object m11144s(int i11) {
        this.f8440f = true;
        this.f8441g = i11;
        InterfaceC2393n1 interfaceC2393n1 = this.f8436b;
        if (interfaceC2393n1 != null) {
            interfaceC2393n1.mo11033a(this.f8435a.m11087c(i11));
        }
        return this.f8435a.m11095k(i11);
    }

    /* renamed from: t */
    public final InterfaceC18294d m11145t() {
        return this.f8443i;
    }

    /* renamed from: u */
    public final int m11146u() {
        return this.f8435a.getSize();
    }

    /* renamed from: v */
    public abstract boolean mo10951v();

    /* renamed from: w */
    public abstract Object mo10952w(InterfaceC2410v interfaceC2410v, InterfaceC2410v interfaceC2410v2, C2349d c2349d, int i11, Function0 function0, Continuation continuation);

    /* renamed from: x */
    public final void m11147x(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8438d.remove(listener);
    }

    /* renamed from: y */
    public final void m11148y() {
        InterfaceC2393n1 interfaceC2393n1 = this.f8436b;
        if (interfaceC2393n1 != null) {
            interfaceC2393n1.mo11034b();
        }
    }
}
