package androidx.paging;

import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.InterfaceC2609p;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes3.dex */
public final class AsyncPagingDataDiffer {

    /* renamed from: a */
    public final InterfaceC2352e f8278a;

    /* renamed from: b */
    public boolean f8279b;

    /* renamed from: c */
    public final AsyncPagingDataDiffer$differBase$1 f8280c;

    /* renamed from: d */
    public final AtomicInteger f8281d;

    /* renamed from: e */
    public final InterfaceC18294d f8282e;

    /* renamed from: f */
    public final AbstractC2602i.f f8283f;

    /* renamed from: g */
    public final InterfaceC2609p f8284g;

    /* renamed from: h */
    public final AbstractC18385i0 f8285h;

    /* renamed from: i */
    public final AbstractC18385i0 f8286i;

    /* renamed from: androidx.paging.AsyncPagingDataDiffer$a */
    public static final class C2270a implements InterfaceC2352e {
        public C2270a() {
        }

        @Override // androidx.paging.InterfaceC2352e
        /* renamed from: a */
        public void mo10948a(int i11, int i12) {
            if (i12 > 0) {
                AsyncPagingDataDiffer.this.f8284g.mo11350a(i11, i12);
            }
        }

        @Override // androidx.paging.InterfaceC2352e
        /* renamed from: b */
        public void mo10949b(int i11, int i12) {
            if (i12 > 0) {
                AsyncPagingDataDiffer.this.f8284g.mo11351b(i11, i12);
            }
        }

        @Override // androidx.paging.InterfaceC2352e
        /* renamed from: c */
        public void mo10950c(int i11, int i12) {
            if (i12 > 0) {
                AsyncPagingDataDiffer.this.f8284g.mo11352c(i11, i12, null);
            }
        }
    }

    public AsyncPagingDataDiffer(AbstractC2602i.f diffCallback, InterfaceC2609p updateCallback, AbstractC18385i0 mainDispatcher, AbstractC18385i0 workerDispatcher) {
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(workerDispatcher, "workerDispatcher");
        this.f8283f = diffCallback;
        this.f8284g = updateCallback;
        this.f8285h = mainDispatcher;
        this.f8286i = workerDispatcher;
        C2270a c2270a = new C2270a();
        this.f8278a = c2270a;
        AsyncPagingDataDiffer$differBase$1 asyncPagingDataDiffer$differBase$1 = new AsyncPagingDataDiffer$differBase$1(this, c2270a, mainDispatcher);
        this.f8280c = asyncPagingDataDiffer$differBase$1;
        this.f8281d = new AtomicInteger(0);
        this.f8282e = asyncPagingDataDiffer$differBase$1.m11145t();
    }

    /* renamed from: f */
    public final void m10939f(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8280c.m11141p(listener);
    }

    /* renamed from: g */
    public final InterfaceC2352e m10940g() {
        return this.f8278a;
    }

    /* renamed from: h */
    public final boolean m10941h() {
        return this.f8279b;
    }

    /* renamed from: i */
    public final Object m10942i(int i11) {
        try {
            this.f8279b = true;
            return this.f8280c.m11144s(i11);
        } finally {
            this.f8279b = false;
        }
    }

    /* renamed from: j */
    public final int m10943j() {
        return this.f8280c.m11146u();
    }

    /* renamed from: k */
    public final InterfaceC18294d m10944k() {
        return this.f8282e;
    }

    /* renamed from: l */
    public final void m10945l(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f8280c.m11147x(listener);
    }

    /* renamed from: m */
    public final void m10946m() {
        this.f8280c.m11148y();
    }

    /* renamed from: n */
    public final Object m10947n(C2359g0 c2359g0, Continuation continuation) {
        this.f8281d.incrementAndGet();
        Object objM11142q = this.f8280c.m11142q(c2359g0, continuation);
        return objM11142q == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11142q : Unit.INSTANCE;
    }
}
