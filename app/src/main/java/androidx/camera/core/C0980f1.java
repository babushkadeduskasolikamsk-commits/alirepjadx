package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.AbstractC1199y;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p285i1.C15238b;

/* renamed from: androidx.camera.core.f1 */
/* loaded from: classes3.dex */
public class C0980f1 implements InterfaceC1045j1, AbstractC1199y.a {

    /* renamed from: a */
    public final Object f3485a;

    /* renamed from: b */
    public AbstractC1059n f3486b;

    /* renamed from: c */
    public int f3487c;

    /* renamed from: d */
    public InterfaceC1045j1.a f3488d;

    /* renamed from: e */
    public boolean f3489e;

    /* renamed from: f */
    public final InterfaceC1045j1 f3490f;

    /* renamed from: g */
    public InterfaceC1045j1.a f3491g;

    /* renamed from: h */
    public Executor f3492h;

    /* renamed from: i */
    public final LongSparseArray f3493i;

    /* renamed from: j */
    public final LongSparseArray f3494j;

    /* renamed from: k */
    public int f3495k;

    /* renamed from: l */
    public final List f3496l;

    /* renamed from: m */
    public final List f3497m;

    /* renamed from: androidx.camera.core.f1$a */
    public class a extends AbstractC1059n {
        public a() {
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
            super.mo3351b(i11, interfaceC1071q);
            C0980f1.this.m3857s(interfaceC1071q);
        }
    }

    public C0980f1(int i11, int i12, int i13, int i14) {
        this(m3849j(i11, i12, i13, i14));
    }

    /* renamed from: h */
    public static /* synthetic */ void m3847h(C0980f1 c0980f1, InterfaceC1045j1.a aVar) {
        c0980f1.getClass();
        aVar.mo3213a(c0980f1);
    }

    /* renamed from: i */
    public static /* synthetic */ void m3848i(C0980f1 c0980f1, InterfaceC1045j1 interfaceC1045j1) {
        synchronized (c0980f1.f3485a) {
            c0980f1.f3487c++;
        }
        c0980f1.m3854n(interfaceC1045j1);
    }

    /* renamed from: j */
    public static InterfaceC1045j1 m3849j(int i11, int i12, int i13, int i14) {
        return new C0970d(ImageReader.newInstance(i11, i12, i13, i14));
    }

    @Override // androidx.camera.core.AbstractC1199y.a
    /* renamed from: a */
    public void mo3850a(InterfaceC1197x0 interfaceC1197x0) {
        synchronized (this.f3485a) {
            m3851k(interfaceC1197x0);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: b */
    public InterfaceC1197x0 mo3826b() {
        synchronized (this.f3485a) {
            try {
                if (this.f3496l.isEmpty()) {
                    return null;
                }
                if (this.f3495k >= this.f3496l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < this.f3496l.size() - 1; i11++) {
                    if (!this.f3497m.contains(this.f3496l.get(i11))) {
                        arrayList.add((InterfaceC1197x0) this.f3496l.get(i11));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1197x0) it.next()).close();
                }
                int size = this.f3496l.size();
                List list = this.f3496l;
                this.f3495k = size;
                InterfaceC1197x0 interfaceC1197x0 = (InterfaceC1197x0) list.get(size - 1);
                this.f3497m.add(interfaceC1197x0);
                return interfaceC1197x0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: c */
    public int mo3827c() {
        int iMo3827c;
        synchronized (this.f3485a) {
            iMo3827c = this.f3490f.mo3827c();
        }
        return iMo3827c;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    public void close() {
        synchronized (this.f3485a) {
            try {
                if (this.f3489e) {
                    return;
                }
                Iterator it = new ArrayList(this.f3496l).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1197x0) it.next()).close();
                }
                this.f3496l.clear();
                this.f3490f.close();
                this.f3489e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: d */
    public void mo3828d() {
        synchronized (this.f3485a) {
            this.f3490f.mo3828d();
            this.f3491g = null;
            this.f3492h = null;
            this.f3487c = 0;
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: e */
    public int mo3829e() {
        int iMo3829e;
        synchronized (this.f3485a) {
            iMo3829e = this.f3490f.mo3829e();
        }
        return iMo3829e;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: f */
    public void mo3830f(InterfaceC1045j1.a aVar, Executor executor) {
        synchronized (this.f3485a) {
            this.f3491g = (InterfaceC1045j1.a) AbstractC1614i.m7168g(aVar);
            this.f3492h = (Executor) AbstractC1614i.m7168g(executor);
            this.f3490f.mo3830f(this.f3488d, executor);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: g */
    public InterfaceC1197x0 mo3831g() {
        synchronized (this.f3485a) {
            try {
                if (this.f3496l.isEmpty()) {
                    return null;
                }
                if (this.f3495k >= this.f3496l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List list = this.f3496l;
                int i11 = this.f3495k;
                this.f3495k = i11 + 1;
                InterfaceC1197x0 interfaceC1197x0 = (InterfaceC1197x0) list.get(i11);
                this.f3497m.add(interfaceC1197x0);
                return interfaceC1197x0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f3485a) {
            surface = this.f3490f.getSurface();
        }
        return surface;
    }

    /* renamed from: k */
    public final void m3851k(InterfaceC1197x0 interfaceC1197x0) {
        synchronized (this.f3485a) {
            try {
                int iIndexOf = this.f3496l.indexOf(interfaceC1197x0);
                if (iIndexOf >= 0) {
                    this.f3496l.remove(iIndexOf);
                    int i11 = this.f3495k;
                    if (iIndexOf <= i11) {
                        this.f3495k = i11 - 1;
                    }
                }
                this.f3497m.remove(interfaceC1197x0);
                if (this.f3487c > 0) {
                    m3854n(this.f3490f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public final void m3852l(C1179r1 c1179r1) {
        final InterfaceC1045j1.a aVar;
        Executor executor;
        synchronized (this.f3485a) {
            try {
                if (this.f3496l.size() < mo3829e()) {
                    c1179r1.m4727a(this);
                    this.f3496l.add(c1179r1);
                    aVar = this.f3491g;
                    executor = this.f3492h;
                } else {
                    AbstractC0967c1.m3806a("TAG", "Maximum image number reached.");
                    c1179r1.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.camera.core.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0980f1.m3847h(this.f3481a, aVar);
                    }
                });
            } else {
                aVar.mo3213a(this);
            }
        }
    }

    /* renamed from: m */
    public AbstractC1059n m3853m() {
        return this.f3486b;
    }

    /* renamed from: n */
    public void m3854n(InterfaceC1045j1 interfaceC1045j1) {
        InterfaceC1197x0 interfaceC1197x0Mo3831g;
        synchronized (this.f3485a) {
            try {
                if (this.f3489e) {
                    return;
                }
                int size = this.f3494j.size() + this.f3496l.size();
                if (size >= interfaceC1045j1.mo3829e()) {
                    AbstractC0967c1.m3806a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        interfaceC1197x0Mo3831g = interfaceC1045j1.mo3831g();
                        if (interfaceC1197x0Mo3831g != null) {
                            this.f3487c--;
                            size++;
                            this.f3494j.put(interfaceC1197x0Mo3831g.mo3780A1().getTimestamp(), interfaceC1197x0Mo3831g);
                            m3855o();
                        }
                    } catch (IllegalStateException e11) {
                        AbstractC0967c1.m3807b("MetadataImageReader", "Failed to acquire next image.", e11);
                        interfaceC1197x0Mo3831g = null;
                    }
                    if (interfaceC1197x0Mo3831g == null || this.f3487c <= 0) {
                        break;
                    }
                } while (size < interfaceC1045j1.mo3829e());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: o */
    public final void m3855o() {
        synchronized (this.f3485a) {
            try {
                for (int size = this.f3493i.size() - 1; size >= 0; size--) {
                    InterfaceC1182s0 interfaceC1182s0 = (InterfaceC1182s0) this.f3493i.valueAt(size);
                    long timestamp = interfaceC1182s0.getTimestamp();
                    InterfaceC1197x0 interfaceC1197x0 = (InterfaceC1197x0) this.f3494j.get(timestamp);
                    if (interfaceC1197x0 != null) {
                        this.f3494j.remove(timestamp);
                        this.f3493i.removeAt(size);
                        m3852l(new C1179r1(interfaceC1197x0, interfaceC1182s0));
                    }
                }
                m3856p();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: p */
    public final void m3856p() {
        synchronized (this.f3485a) {
            try {
                if (this.f3494j.size() != 0 && this.f3493i.size() != 0) {
                    long jKeyAt = this.f3494j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f3493i.keyAt(0);
                    AbstractC1614i.m7162a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f3494j.size() - 1; size >= 0; size--) {
                            if (this.f3494j.keyAt(size) < jKeyAt2) {
                                ((InterfaceC1197x0) this.f3494j.valueAt(size)).close();
                                this.f3494j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f3493i.size() - 1; size2 >= 0; size2--) {
                            if (this.f3493i.keyAt(size2) < jKeyAt) {
                                this.f3493i.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: q */
    public int mo3833q() {
        int iMo3833q;
        synchronized (this.f3485a) {
            iMo3833q = this.f3490f.mo3833q();
        }
        return iMo3833q;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: r */
    public int mo3834r() {
        int iMo3834r;
        synchronized (this.f3485a) {
            iMo3834r = this.f3490f.mo3834r();
        }
        return iMo3834r;
    }

    /* renamed from: s */
    public void m3857s(InterfaceC1071q interfaceC1071q) {
        synchronized (this.f3485a) {
            try {
                if (this.f3489e) {
                    return;
                }
                this.f3493i.put(interfaceC1071q.getTimestamp(), new C15238b(interfaceC1071q));
                m3855o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C0980f1(InterfaceC1045j1 interfaceC1045j1) {
        this.f3485a = new Object();
        this.f3486b = new a();
        this.f3487c = 0;
        this.f3488d = new InterfaceC1045j1.a() { // from class: androidx.camera.core.d1
            @Override // androidx.camera.core.impl.InterfaceC1045j1.a
            /* renamed from: a */
            public final void mo3213a(InterfaceC1045j1 interfaceC1045j12) {
                C0980f1.m3848i(this.f3470a, interfaceC1045j12);
            }
        };
        this.f3489e = false;
        this.f3493i = new LongSparseArray();
        this.f3494j = new LongSparseArray();
        this.f3497m = new ArrayList();
        this.f3490f = interfaceC1045j1;
        this.f3495k = 0;
        this.f3496l = new ArrayList(mo3829e());
    }
}
