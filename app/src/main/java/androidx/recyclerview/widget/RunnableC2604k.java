package androidx.recyclerview.widget;

import androidx.core.os.AbstractC1597o;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: classes.dex */
public final class RunnableC2604k implements Runnable {

    /* renamed from: e */
    public static final ThreadLocal f9490e = new ThreadLocal();

    /* renamed from: f */
    public static Comparator f9491f = new a();

    /* renamed from: b */
    public long f9493b;

    /* renamed from: c */
    public long f9494c;

    /* renamed from: a */
    public ArrayList f9492a = new ArrayList();

    /* renamed from: d */
    public ArrayList f9495d = new ArrayList();

    /* renamed from: androidx.recyclerview.widget.k$a */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f9503d;
            if ((recyclerView == null) != (cVar2.f9503d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z11 = cVar.f9500a;
            if (z11 != cVar2.f9500a) {
                return z11 ? -1 : 1;
            }
            int i11 = cVar2.f9501b - cVar.f9501b;
            if (i11 != 0) {
                return i11;
            }
            int i12 = cVar.f9502c - cVar2.f9502c;
            if (i12 != 0) {
                return i12;
            }
            return 0;
        }
    }

    /* renamed from: androidx.recyclerview.widget.k$b */
    public static class b implements RecyclerView.LayoutManager.InterfaceC2557c {

        /* renamed from: a */
        public int f9496a;

        /* renamed from: b */
        public int f9497b;

        /* renamed from: c */
        public int[] f9498c;

        /* renamed from: d */
        public int f9499d;

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.InterfaceC2557c
        /* renamed from: a */
        public void mo11935a(int i11, int i12) {
            if (i11 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i12 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i13 = this.f9499d;
            int i14 = i13 * 2;
            int[] iArr = this.f9498c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f9498c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i14 >= iArr.length) {
                int[] iArr3 = new int[i13 * 4];
                this.f9498c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f9498c;
            iArr4[i14] = i11;
            iArr4[i14 + 1] = i12;
            this.f9499d++;
        }

        /* renamed from: b */
        public void m12411b() {
            int[] iArr = this.f9498c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f9499d = 0;
        }

        /* renamed from: c */
        public void m12412c(RecyclerView recyclerView, boolean z11) {
            this.f9499d = 0;
            int[] iArr = this.f9498c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.f9117m;
            if (recyclerView.f9116l == null || layoutManager == null || !layoutManager.isItemPrefetchEnabled()) {
                return;
            }
            if (z11) {
                if (!recyclerView.f9107d.m12252p()) {
                    layoutManager.collectInitialPrefetchPositions(recyclerView.f9116l.mo11122g(), this);
                }
            } else if (!recyclerView.m11865v0()) {
                layoutManager.collectAdjacentPrefetchPositions(this.f9496a, this.f9497b, recyclerView.f9135w0, this);
            }
            int i11 = this.f9499d;
            if (i11 > layoutManager.mPrefetchMaxCountObserved) {
                layoutManager.mPrefetchMaxCountObserved = i11;
                layoutManager.mPrefetchMaxObservedInInitialPrefetch = z11;
                recyclerView.f9104b.m12019K();
            }
        }

        /* renamed from: d */
        public boolean m12413d(int i11) {
            if (this.f9498c != null) {
                int i12 = this.f9499d * 2;
                for (int i13 = 0; i13 < i12; i13 += 2) {
                    if (this.f9498c[i13] == i11) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m12414e(int i11, int i12) {
            this.f9496a = i11;
            this.f9497b = i12;
        }
    }

    /* renamed from: androidx.recyclerview.widget.k$c */
    /* loaded from: classes3.dex */
    public static class c {

        /* renamed from: a */
        public boolean f9500a;

        /* renamed from: b */
        public int f9501b;

        /* renamed from: c */
        public int f9502c;

        /* renamed from: d */
        public RecyclerView f9503d;

        /* renamed from: e */
        public int f9504e;

        /* renamed from: a */
        public void m12415a() {
            this.f9500a = false;
            this.f9501b = 0;
            this.f9502c = 0;
            this.f9503d = null;
            this.f9504e = 0;
        }
    }

    /* renamed from: e */
    public static boolean m12400e(RecyclerView recyclerView, int i11) {
        int iM12290j = recyclerView.f9108e.m12290j();
        for (int i12 = 0; i12 < iM12290j; i12++) {
            RecyclerView.AbstractC2584z abstractC2584zM11750o0 = RecyclerView.m11750o0(recyclerView.f9108e.m12289i(i12));
            if (abstractC2584zM11750o0.f9230c == i11 && !abstractC2584zM11750o0.m12122v()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m12401a(RecyclerView recyclerView) {
        this.f9492a.add(recyclerView);
    }

    /* renamed from: b */
    public final void m12402b() {
        c cVar;
        int size = this.f9492a.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView recyclerView = (RecyclerView) this.f9492a.get(i12);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f9133v0.m12412c(recyclerView, false);
                i11 += recyclerView.f9133v0.f9499d;
            }
        }
        this.f9495d.ensureCapacity(i11);
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f9492a.get(i14);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f9133v0;
                int iAbs = Math.abs(bVar.f9496a) + Math.abs(bVar.f9497b);
                for (int i15 = 0; i15 < bVar.f9499d * 2; i15 += 2) {
                    if (i13 >= this.f9495d.size()) {
                        cVar = new c();
                        this.f9495d.add(cVar);
                    } else {
                        cVar = (c) this.f9495d.get(i13);
                    }
                    int[] iArr = bVar.f9498c;
                    int i16 = iArr[i15 + 1];
                    cVar.f9500a = i16 <= iAbs;
                    cVar.f9501b = iAbs;
                    cVar.f9502c = i16;
                    cVar.f9503d = recyclerView2;
                    cVar.f9504e = iArr[i15];
                    i13++;
                }
            }
        }
        Collections.sort(this.f9495d, f9491f);
    }

    /* renamed from: c */
    public final void m12403c(c cVar, long j11) {
        RecyclerView.AbstractC2584z abstractC2584zM12408i = m12408i(cVar.f9503d, cVar.f9504e, cVar.f9500a ? LongCompanionObject.MAX_VALUE : j11);
        if (abstractC2584zM12408i == null || abstractC2584zM12408i.f9229b == null || !abstractC2584zM12408i.m12121u() || abstractC2584zM12408i.m12122v()) {
            return;
        }
        m12407h((RecyclerView) abstractC2584zM12408i.f9229b.get(), j11);
    }

    /* renamed from: d */
    public final void m12404d(long j11) {
        for (int i11 = 0; i11 < this.f9495d.size(); i11++) {
            c cVar = (c) this.f9495d.get(i11);
            if (cVar.f9503d == null) {
                return;
            }
            m12403c(cVar, j11);
            cVar.m12415a();
        }
    }

    /* renamed from: f */
    public void m12405f(RecyclerView recyclerView, int i11, int i12) {
        if (recyclerView.isAttachedToWindow() && this.f9493b == 0) {
            this.f9493b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f9133v0.m12414e(i11, i12);
    }

    /* renamed from: g */
    public void m12406g(long j11) {
        m12402b();
        m12404d(j11);
    }

    /* renamed from: h */
    public final void m12407h(RecyclerView recyclerView, long j11) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f9073D && recyclerView.f9108e.m12290j() != 0) {
            recyclerView.m11825f1();
        }
        b bVar = recyclerView.f9133v0;
        bVar.m12412c(recyclerView, true);
        if (bVar.f9499d != 0) {
            try {
                AbstractC1597o.m7098a("RV Nested Prefetch");
                recyclerView.f9135w0.m12078g(recyclerView.f9116l);
                for (int i11 = 0; i11 < bVar.f9499d * 2; i11 += 2) {
                    m12408i(recyclerView, bVar.f9498c[i11], j11);
                }
            } finally {
                AbstractC1597o.m7099b();
            }
        }
    }

    /* renamed from: i */
    public final RecyclerView.AbstractC2584z m12408i(RecyclerView recyclerView, int i11, long j11) {
        if (m12400e(recyclerView, i11)) {
            return null;
        }
        RecyclerView.C2577s c2577s = recyclerView.f9104b;
        try {
            recyclerView.m11797R0();
            RecyclerView.AbstractC2584z abstractC2584zM12017I = c2577s.m12017I(i11, false, j11);
            if (abstractC2584zM12017I != null) {
                if (!abstractC2584zM12017I.m12121u() || abstractC2584zM12017I.m12122v()) {
                    c2577s.m12022a(abstractC2584zM12017I, false);
                } else {
                    c2577s.m12010B(abstractC2584zM12017I.f9228a);
                }
            }
            recyclerView.m11801T0(false);
            return abstractC2584zM12017I;
        } catch (Throwable th2) {
            recyclerView.m11801T0(false);
            throw th2;
        }
    }

    /* renamed from: j */
    public void m12409j(RecyclerView recyclerView) {
        this.f9492a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC1597o.m7098a("RV Prefetch");
            if (!this.f9492a.isEmpty()) {
                int size = this.f9492a.size();
                long jMax = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    RecyclerView recyclerView = (RecyclerView) this.f9492a.get(i11);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m12406g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f9494c);
                }
            }
        } finally {
            this.f9493b = 0L;
            AbstractC1597o.m7099b();
        }
    }
}
