package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.AbstractC2602i;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: classes3.dex */
public class C2597d {

    /* renamed from: h */
    public static final Executor f9340h = new c();

    /* renamed from: a */
    public final InterfaceC2609p f9341a;

    /* renamed from: b */
    public final C2596c f9342b;

    /* renamed from: c */
    public Executor f9343c;

    /* renamed from: e */
    public List f9345e;

    /* renamed from: g */
    public int f9347g;

    /* renamed from: d */
    public final List f9344d = new CopyOnWriteArrayList();

    /* renamed from: f */
    public List f9346f = Collections.EMPTY_LIST;

    /* renamed from: androidx.recyclerview.widget.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f9348a;

        /* renamed from: b */
        public final /* synthetic */ List f9349b;

        /* renamed from: c */
        public final /* synthetic */ int f9350c;

        /* renamed from: d */
        public final /* synthetic */ Runnable f9351d;

        /* renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        public class C23508a extends AbstractC2602i.b {
            public C23508a() {
            }

            @Override // androidx.recyclerview.widget.AbstractC2602i.b
            /* renamed from: a */
            public boolean mo11343a(int i11, int i12) {
                Object obj = a.this.f9348a.get(i11);
                Object obj2 = a.this.f9349b.get(i12);
                if (obj != null && obj2 != null) {
                    return C2597d.this.f9342b.m12270b().mo12371a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.AbstractC2602i.b
            /* renamed from: b */
            public boolean mo11344b(int i11, int i12) {
                Object obj = a.this.f9348a.get(i11);
                Object obj2 = a.this.f9349b.get(i12);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : C2597d.this.f9342b.m12270b().mo12372b(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.AbstractC2602i.b
            /* renamed from: c */
            public Object mo11345c(int i11, int i12) {
                Object obj = a.this.f9348a.get(i11);
                Object obj2 = a.this.f9349b.get(i12);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return C2597d.this.f9342b.m12270b().m12373c(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.AbstractC2602i.b
            /* renamed from: d */
            public int mo11346d() {
                return a.this.f9349b.size();
            }

            @Override // androidx.recyclerview.widget.AbstractC2602i.b
            /* renamed from: e */
            public int mo11347e() {
                return a.this.f9348a.size();
            }
        }

        /* renamed from: androidx.recyclerview.widget.d$a$b */
        public class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ AbstractC2602i.e f9354a;

            public b(AbstractC2602i.e eVar) {
                this.f9354a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                C2597d c2597d = C2597d.this;
                if (c2597d.f9347g == aVar.f9350c) {
                    c2597d.m12275c(aVar.f9349b, this.f9354a, aVar.f9351d);
                }
            }
        }

        public a(List list, List list2, int i11, Runnable runnable) {
            this.f9348a = list;
            this.f9349b = list2;
            this.f9350c = i11;
            this.f9351d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2597d.this.f9343c.execute(new b(AbstractC2602i.m12354b(new C23508a())));
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$b */
    public interface b {
        /* renamed from: a */
        void mo12279a(List list, List list2);
    }

    /* renamed from: androidx.recyclerview.widget.d$c */
    public static class c implements Executor {

        /* renamed from: a */
        public final Handler f9356a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f9356a.post(runnable);
        }
    }

    public C2597d(InterfaceC2609p interfaceC2609p, C2596c c2596c) {
        this.f9341a = interfaceC2609p;
        this.f9342b = c2596c;
        if (c2596c.m12271c() != null) {
            this.f9343c = c2596c.m12271c();
        } else {
            this.f9343c = f9340h;
        }
    }

    /* renamed from: a */
    public void m12273a(b bVar) {
        this.f9344d.add(bVar);
    }

    /* renamed from: b */
    public List m12274b() {
        return this.f9346f;
    }

    /* renamed from: c */
    public void m12275c(List list, AbstractC2602i.e eVar, Runnable runnable) {
        List list2 = this.f9346f;
        this.f9345e = list;
        this.f9346f = Collections.unmodifiableList(list);
        eVar.m12367c(this.f9341a);
        m12276d(list2, runnable);
    }

    /* renamed from: d */
    public final void m12276d(List list, Runnable runnable) {
        Iterator it = this.f9344d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo12279a(list, this.f9346f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: e */
    public void m12277e(List list) {
        m12278f(list, null);
    }

    /* renamed from: f */
    public void m12278f(List list, Runnable runnable) {
        int i11 = this.f9347g + 1;
        this.f9347g = i11;
        List list2 = this.f9345e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List list3 = this.f9346f;
        if (list == null) {
            int size = list2.size();
            this.f9345e = null;
            this.f9346f = Collections.EMPTY_LIST;
            this.f9341a.mo11351b(0, size);
            m12276d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f9342b.m12269a().execute(new a(list2, list, i11, runnable));
            return;
        }
        this.f9345e = list;
        this.f9346f = Collections.unmodifiableList(list);
        this.f9341a.mo11350a(0, list.size());
        m12276d(list3, runnable);
    }
}
