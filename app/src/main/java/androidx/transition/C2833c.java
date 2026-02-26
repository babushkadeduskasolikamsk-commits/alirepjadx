package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.C1587e;
import androidx.fragment.app.AbstractC2081r0;
import androidx.fragment.app.Fragment;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.transition.c */
/* loaded from: classes3.dex */
public class C2833c extends AbstractC2081r0 {

    /* renamed from: androidx.transition.c$a */
    public class a extends Transition.AbstractC2826e {

        /* renamed from: a */
        public final /* synthetic */ Rect f10240a;

        public a(Rect rect) {
            this.f10240a = rect;
        }
    }

    /* renamed from: androidx.transition.c$b */
    public class b implements Transition.InterfaceC2827f {

        /* renamed from: a */
        public final /* synthetic */ View f10242a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f10243b;

        public b(View view, ArrayList arrayList) {
            this.f10242a = view;
            this.f10243b = arrayList;
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: a */
        public void mo13326a(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: b */
        public void mo13327b(Transition transition) {
            transition.mo13292T(this);
            transition.mo13299a(this);
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: c */
        public void mo13328c(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) {
            transition.mo13292T(this);
            this.f10242a.setVisibility(8);
            int size = this.f10243b.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((View) this.f10243b.get(i11)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: e */
        public void mo13330e(Transition transition) {
        }
    }

    /* renamed from: androidx.transition.c$c */
    public class c extends AbstractC2834d {

        /* renamed from: a */
        public final /* synthetic */ Object f10245a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f10246b;

        /* renamed from: c */
        public final /* synthetic */ Object f10247c;

        /* renamed from: d */
        public final /* synthetic */ ArrayList f10248d;

        /* renamed from: e */
        public final /* synthetic */ Object f10249e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList f10250f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f10245a = obj;
            this.f10246b = arrayList;
            this.f10247c = obj2;
            this.f10248d = arrayList2;
            this.f10249e = obj3;
            this.f10250f = arrayList3;
        }

        @Override // androidx.transition.AbstractC2834d, androidx.transition.Transition.InterfaceC2827f
        /* renamed from: b */
        public void mo13327b(Transition transition) {
            Object obj = this.f10245a;
            if (obj != null) {
                C2833c.this.m13360D(obj, this.f10246b, null);
            }
            Object obj2 = this.f10247c;
            if (obj2 != null) {
                C2833c.this.m13360D(obj2, this.f10248d, null);
            }
            Object obj3 = this.f10249e;
            if (obj3 != null) {
                C2833c.this.m13360D(obj3, this.f10250f, null);
            }
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) {
            transition.mo13292T(this);
        }
    }

    /* renamed from: androidx.transition.c$d */
    public class d implements C1587e.b {

        /* renamed from: a */
        public final /* synthetic */ Transition f10252a;

        public d(Transition transition) {
            this.f10252a = transition;
        }

        @Override // androidx.core.os.C1587e.b
        public void onCancel() {
            this.f10252a.cancel();
        }
    }

    /* renamed from: androidx.transition.c$e */
    public class e implements Transition.InterfaceC2827f {

        /* renamed from: a */
        public final /* synthetic */ Runnable f10254a;

        public e(Runnable runnable) {
            this.f10254a = runnable;
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: a */
        public void mo13326a(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: b */
        public void mo13327b(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: c */
        public void mo13328c(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) {
            this.f10254a.run();
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: e */
        public void mo13330e(Transition transition) {
        }
    }

    /* renamed from: androidx.transition.c$f */
    public class f extends Transition.AbstractC2826e {

        /* renamed from: a */
        public final /* synthetic */ Rect f10256a;

        public f(Rect rect) {
            this.f10256a = rect;
        }
    }

    /* renamed from: C */
    public static boolean m13359C(Transition transition) {
        return (AbstractC2081r0.m10059l(transition.m13277D()) && AbstractC2081r0.m10059l(transition.m13278E()) && AbstractC2081r0.m10059l(transition.m13279F())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: A */
    public void mo10038A(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C2836f c2836f = (C2836f) obj;
        if (c2836f != null) {
            c2836f.m13280G().clear();
            c2836f.m13280G().addAll(arrayList2);
            m13360D(c2836f, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: B */
    public Object mo10039B(Object obj) {
        if (obj == null) {
            return null;
        }
        C2836f c2836f = new C2836f();
        c2836f.m13369j0((Transition) obj);
        return c2836f;
    }

    /* renamed from: D */
    public void m13360D(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Transition transition = (Transition) obj;
        int i11 = 0;
        if (transition instanceof C2836f) {
            C2836f c2836f = (C2836f) transition;
            int iM13372m0 = c2836f.m13372m0();
            while (i11 < iM13372m0) {
                m13360D(c2836f.m13371l0(i11), arrayList, arrayList2);
                i11++;
            }
            return;
        }
        if (m13359C(transition)) {
            return;
        }
        List listM13280G = transition.m13280G();
        if (listM13280G.size() == arrayList.size() && listM13280G.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i11 < size) {
                transition.mo13302c((View) arrayList2.get(i11));
                i11++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.mo13293U((View) arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: a */
    public void mo10041a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo13302c(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: b */
    public void mo10042b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i11 = 0;
        if (transition instanceof C2836f) {
            C2836f c2836f = (C2836f) transition;
            int iM13372m0 = c2836f.m13372m0();
            while (i11 < iM13372m0) {
                mo10042b(c2836f.m13371l0(i11), arrayList);
                i11++;
            }
            return;
        }
        if (m13359C(transition) || !AbstractC2081r0.m10059l(transition.m13280G())) {
            return;
        }
        int size = arrayList.size();
        while (i11 < size) {
            transition.mo13302c((View) arrayList.get(i11));
            i11++;
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: e */
    public void mo10043e(ViewGroup viewGroup, Object obj) {
        AbstractC2835e.m13362b(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: g */
    public boolean mo10044g(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: h */
    public Object mo10045h(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: o */
    public Object mo10048o(Object obj, Object obj2, Object obj3) {
        Transition transitionM13377r0 = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (transitionM13377r0 != null && transition != null) {
            transitionM13377r0 = new C2836f().m13369j0(transitionM13377r0).m13369j0(transition).m13377r0(1);
        } else if (transitionM13377r0 == null) {
            transitionM13377r0 = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return transitionM13377r0;
        }
        C2836f c2836f = new C2836f();
        if (transitionM13377r0 != null) {
            c2836f.m13369j0(transitionM13377r0);
        }
        c2836f.m13369j0(transition2);
        return c2836f;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: p */
    public Object mo10049p(Object obj, Object obj2, Object obj3) {
        C2836f c2836f = new C2836f();
        if (obj != null) {
            c2836f.m13369j0((Transition) obj);
        }
        if (obj2 != null) {
            c2836f.m13369j0((Transition) obj2);
        }
        if (obj3 != null) {
            c2836f.m13369j0((Transition) obj3);
        }
        return c2836f;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: r */
    public void mo10050r(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).mo13299a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: s */
    public void mo10051s(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).mo13299a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: u */
    public void mo10052u(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).mo13298Z(new f(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: v */
    public void mo10053v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m10063k(view, rect);
            ((Transition) obj).mo13298Z(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: w */
    public void mo10054w(Fragment fragment, Object obj, C1587e c1587e, Runnable runnable) {
        Transition transition = (Transition) obj;
        c1587e.m7071c(new d(transition));
        transition.mo13299a(new e(runnable));
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: z */
    public void mo10055z(Object obj, View view, ArrayList arrayList) {
        C2836f c2836f = (C2836f) obj;
        List listM13280G = c2836f.m13280G();
        listM13280G.clear();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC2081r0.m10057f(listM13280G, (View) arrayList.get(i11));
        }
        listM13280G.add(view);
        arrayList.add(view);
        mo10042b(c2836f, arrayList);
    }
}
