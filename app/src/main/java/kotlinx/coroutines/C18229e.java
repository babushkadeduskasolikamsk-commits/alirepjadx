package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.e */
/* loaded from: classes3.dex */
public final class C18229e {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53377b = AtomicIntegerFieldUpdater.newUpdater(C18229e.class, "notCompletedCount$volatile");

    /* renamed from: a */
    public final InterfaceC18468s0[] f53378a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* renamed from: kotlinx.coroutines.e$a */
    public final class a extends AbstractC18524y1 {

        /* renamed from: h */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f53379h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* renamed from: e */
        public final InterfaceC18443m f53380e;

        /* renamed from: f */
        public InterfaceC18193b1 f53381f;

        public a(InterfaceC18443m interfaceC18443m) {
            this.f53380e = interfaceC18443m;
        }

        /* renamed from: B */
        public final void m58611B(b bVar) {
            f53379h.set(this, bVar);
        }

        /* renamed from: C */
        public final void m58612C(InterfaceC18193b1 interfaceC18193b1) {
            this.f53381f = interfaceC18193b1;
        }

        @Override // kotlinx.coroutines.AbstractC18524y1
        /* renamed from: v */
        public boolean mo58289v() {
            return false;
        }

        @Override // kotlinx.coroutines.AbstractC18524y1
        /* renamed from: w */
        public void mo58290w(Throwable th2) {
            if (th2 != null) {
                Object objMo59130n = this.f53380e.mo59130n(th2);
                if (objMo59130n != null) {
                    this.f53380e.mo59127D(objMo59130n);
                    b bVarM58613y = m58613y();
                    if (bVarM58613y != null) {
                        bVarM58613y.m58615a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C18229e.m58608d().decrementAndGet(C18229e.this) == 0) {
                InterfaceC18443m interfaceC18443m = this.f53380e;
                InterfaceC18468s0[] interfaceC18468s0Arr = C18229e.this.f53378a;
                ArrayList arrayList = new ArrayList(interfaceC18468s0Arr.length);
                for (InterfaceC18468s0 interfaceC18468s0 : interfaceC18468s0Arr) {
                    arrayList.add(interfaceC18468s0.mo59217g());
                }
                interfaceC18443m.resumeWith(Result.m74317constructorimpl(arrayList));
            }
        }

        /* renamed from: y */
        public final b m58613y() {
            return (b) f53379h.get(this);
        }

        /* renamed from: z */
        public final InterfaceC18193b1 m58614z() {
            InterfaceC18193b1 interfaceC18193b1 = this.f53381f;
            if (interfaceC18193b1 != null) {
                return interfaceC18193b1;
            }
            Intrinsics.throwUninitializedPropertyAccessException("handle");
            return null;
        }
    }

    /* renamed from: kotlinx.coroutines.e$b */
    public final class b implements InterfaceC18439l {

        /* renamed from: a */
        public final a[] f53383a;

        public b(a[] aVarArr) {
            this.f53383a = aVarArr;
        }

        /* renamed from: a */
        public final void m58615a() {
            for (a aVar : this.f53383a) {
                aVar.m58614z().mo8036a();
            }
        }

        @Override // kotlinx.coroutines.InterfaceC18439l
        /* renamed from: c */
        public void mo58328c(Throwable th2) {
            m58615a();
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f53383a + ']';
        }
    }

    public C18229e(InterfaceC18468s0[] interfaceC18468s0Arr) {
        this.f53378a = interfaceC18468s0Arr;
        this.notCompletedCount$volatile = interfaceC18468s0Arr.length;
    }

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m58608d() {
        return f53377b;
    }

    /* renamed from: c */
    public final Object m58609c(Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        int length = this.f53378a.length;
        a[] aVarArr = new a[length];
        for (int i11 = 0; i11 < length; i11++) {
            InterfaceC18468s0 interfaceC18468s0 = this.f53378a[i11];
            interfaceC18468s0.start();
            a aVar = new a(c18451o);
            aVar.m58612C(JobKt__JobKt.m58210m(interfaceC18468s0, false, aVar, 1, null));
            Unit unit = Unit.INSTANCE;
            aVarArr[i11] = aVar;
        }
        b bVar = new b(aVarArr);
        for (int i12 = 0; i12 < length; i12++) {
            aVarArr[i12].m58611B(bVar);
        }
        if (c18451o.mo59128h()) {
            bVar.m58615a();
        } else {
            AbstractC18459q.m59200c(c18451o, bVar);
        }
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }
}
