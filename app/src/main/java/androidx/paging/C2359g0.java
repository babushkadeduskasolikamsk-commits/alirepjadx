package androidx.paging;

import androidx.paging.PageEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* renamed from: androidx.paging.g0 */
/* loaded from: classes3.dex */
public final class C2359g0 {

    /* renamed from: c */
    public static final InterfaceC2393n1 f8516c;

    /* renamed from: d */
    public static final C2359g0 f8517d;

    /* renamed from: e */
    public static final b f8518e = new b(null);

    /* renamed from: a */
    public final InterfaceC18294d f8519a;

    /* renamed from: b */
    public final InterfaceC2393n1 f8520b;

    /* renamed from: androidx.paging.g0$a */
    public static final class a implements InterfaceC2393n1 {
        @Override // androidx.paging.InterfaceC2393n1
        /* renamed from: a */
        public void mo11033a(AbstractC2396o1 viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        }

        @Override // androidx.paging.InterfaceC2393n1
        /* renamed from: b */
        public void mo11034b() {
        }
    }

    /* renamed from: androidx.paging.g0$b */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a aVar = new a();
        f8516c = aVar;
        f8517d = new C2359g0(AbstractC18300f.m58787K(PageEvent.Insert.f8339g.m11009d()), aVar);
    }

    public C2359g0(InterfaceC18294d flow, InterfaceC2393n1 receiver) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.f8519a = flow;
        this.f8520b = receiver;
    }

    /* renamed from: a */
    public final InterfaceC18294d m11204a() {
        return this.f8519a;
    }

    /* renamed from: b */
    public final InterfaceC2393n1 m11205b() {
        return this.f8520b;
    }
}
