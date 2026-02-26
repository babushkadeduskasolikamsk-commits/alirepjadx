package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.h */
/* loaded from: classes.dex */
public class C2601h extends AbstractC2616w {

    /* renamed from: s */
    public static TimeInterpolator f9378s;

    /* renamed from: h */
    public ArrayList f9379h = new ArrayList();

    /* renamed from: i */
    public ArrayList f9380i = new ArrayList();

    /* renamed from: j */
    public ArrayList f9381j = new ArrayList();

    /* renamed from: k */
    public ArrayList f9382k = new ArrayList();

    /* renamed from: l */
    public ArrayList f9383l = new ArrayList();

    /* renamed from: m */
    public ArrayList f9384m = new ArrayList();

    /* renamed from: n */
    public ArrayList f9385n = new ArrayList();

    /* renamed from: o */
    public ArrayList f9386o = new ArrayList();

    /* renamed from: p */
    public ArrayList f9387p = new ArrayList();

    /* renamed from: q */
    public ArrayList f9388q = new ArrayList();

    /* renamed from: r */
    public ArrayList f9389r = new ArrayList();

    /* renamed from: androidx.recyclerview.widget.h$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f9390a;

        public a(ArrayList arrayList) {
            this.f9390a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f9390a.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                C2601h.this.m12341T(jVar.f9424a, jVar.f9425b, jVar.f9426c, jVar.f9427d, jVar.f9428e);
            }
            this.f9390a.clear();
            C2601h.this.f9384m.remove(this.f9390a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$b */
    /* loaded from: classes3.dex */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f9392a;

        public b(ArrayList arrayList) {
            this.f9392a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f9392a.iterator();
            while (it.hasNext()) {
                C2601h.this.m12340S((i) it.next());
            }
            this.f9392a.clear();
            C2601h.this.f9385n.remove(this.f9392a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$c */
    /* loaded from: classes3.dex */
    public class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f9394a;

        public c(ArrayList arrayList) {
            this.f9394a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f9394a.iterator();
            while (it.hasNext()) {
                C2601h.this.m12339R((RecyclerView.AbstractC2584z) it.next());
            }
            this.f9394a.clear();
            C2601h.this.f9383l.remove(this.f9394a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$d */
    /* loaded from: classes3.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC2584z f9396a;

        /* renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f9397b;

        /* renamed from: c */
        public final /* synthetic */ View f9398c;

        public d(RecyclerView.AbstractC2584z abstractC2584z, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f9396a = abstractC2584z;
            this.f9397b = viewPropertyAnimator;
            this.f9398c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f9397b.setListener(null);
            this.f9398c.setAlpha(1.0f);
            C2601h.this.m12492G(this.f9396a);
            C2601h.this.f9388q.remove(this.f9396a);
            C2601h.this.m12344W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C2601h.this.m12493H(this.f9396a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$e */
    /* loaded from: classes3.dex */
    public class e extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC2584z f9400a;

        /* renamed from: b */
        public final /* synthetic */ View f9401b;

        /* renamed from: c */
        public final /* synthetic */ ViewPropertyAnimator f9402c;

        public e(RecyclerView.AbstractC2584z abstractC2584z, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f9400a = abstractC2584z;
            this.f9401b = view;
            this.f9402c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f9401b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f9402c.setListener(null);
            C2601h.this.m12486A(this.f9400a);
            C2601h.this.f9386o.remove(this.f9400a);
            C2601h.this.m12344W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C2601h.this.m12487B(this.f9400a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$f */
    public class f extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC2584z f9404a;

        /* renamed from: b */
        public final /* synthetic */ int f9405b;

        /* renamed from: c */
        public final /* synthetic */ View f9406c;

        /* renamed from: d */
        public final /* synthetic */ int f9407d;

        /* renamed from: e */
        public final /* synthetic */ ViewPropertyAnimator f9408e;

        public f(RecyclerView.AbstractC2584z abstractC2584z, int i11, View view, int i12, ViewPropertyAnimator viewPropertyAnimator) {
            this.f9404a = abstractC2584z;
            this.f9405b = i11;
            this.f9406c = view;
            this.f9407d = i12;
            this.f9408e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f9405b != 0) {
                this.f9406c.setTranslationX(0.0f);
            }
            if (this.f9407d != 0) {
                this.f9406c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f9408e.setListener(null);
            C2601h.this.m12490E(this.f9404a);
            C2601h.this.f9387p.remove(this.f9404a);
            C2601h.this.m12344W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C2601h.this.m12491F(this.f9404a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$g */
    /* loaded from: classes3.dex */
    public class g extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ i f9410a;

        /* renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f9411b;

        /* renamed from: c */
        public final /* synthetic */ View f9412c;

        public g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f9410a = iVar;
            this.f9411b = viewPropertyAnimator;
            this.f9412c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f9411b.setListener(null);
            this.f9412c.setAlpha(1.0f);
            this.f9412c.setTranslationX(0.0f);
            this.f9412c.setTranslationY(0.0f);
            C2601h.this.m12488C(this.f9410a.f9418a, true);
            C2601h.this.f9389r.remove(this.f9410a.f9418a);
            C2601h.this.m12344W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C2601h.this.m12489D(this.f9410a.f9418a, true);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$h */
    /* loaded from: classes3.dex */
    public class h extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ i f9414a;

        /* renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f9415b;

        /* renamed from: c */
        public final /* synthetic */ View f9416c;

        public h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f9414a = iVar;
            this.f9415b = viewPropertyAnimator;
            this.f9416c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f9415b.setListener(null);
            this.f9416c.setAlpha(1.0f);
            this.f9416c.setTranslationX(0.0f);
            this.f9416c.setTranslationY(0.0f);
            C2601h.this.m12488C(this.f9414a.f9419b, false);
            C2601h.this.f9389r.remove(this.f9414a.f9419b);
            C2601h.this.m12344W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C2601h.this.m12489D(this.f9414a.f9419b, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$j */
    public static class j {

        /* renamed from: a */
        public RecyclerView.AbstractC2584z f9424a;

        /* renamed from: b */
        public int f9425b;

        /* renamed from: c */
        public int f9426c;

        /* renamed from: d */
        public int f9427d;

        /* renamed from: e */
        public int f9428e;

        public j(RecyclerView.AbstractC2584z abstractC2584z, int i11, int i12, int i13, int i14) {
            this.f9424a = abstractC2584z;
            this.f9425b = i11;
            this.f9426c = i12;
            this.f9427d = i13;
            this.f9428e = i14;
        }
    }

    /* renamed from: R */
    public void m12339R(RecyclerView.AbstractC2584z abstractC2584z) {
        View view = abstractC2584z.f9228a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f9386o.add(abstractC2584z);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m11910l()).setListener(new e(abstractC2584z, view, viewPropertyAnimatorAnimate)).start();
    }

    /* renamed from: S */
    public void m12340S(i iVar) {
        RecyclerView.AbstractC2584z abstractC2584z = iVar.f9418a;
        View view = abstractC2584z == null ? null : abstractC2584z.f9228a;
        RecyclerView.AbstractC2584z abstractC2584z2 = iVar.f9419b;
        View view2 = abstractC2584z2 != null ? abstractC2584z2.f9228a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m11911m());
            this.f9389r.add(iVar.f9418a);
            duration.translationX(iVar.f9422e - iVar.f9420c);
            duration.translationY(iVar.f9423f - iVar.f9421d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f9389r.add(iVar.f9419b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m11911m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    /* renamed from: T */
    public void m12341T(RecyclerView.AbstractC2584z abstractC2584z, int i11, int i12, int i13, int i14) {
        View view = abstractC2584z.f9228a;
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        if (i15 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i16 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f9387p.add(abstractC2584z);
        viewPropertyAnimatorAnimate.setDuration(m11912n()).setListener(new f(abstractC2584z, i15, view, i16, viewPropertyAnimatorAnimate)).start();
    }

    /* renamed from: U */
    public final void m12342U(RecyclerView.AbstractC2584z abstractC2584z) {
        View view = abstractC2584z.f9228a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f9388q.add(abstractC2584z);
        viewPropertyAnimatorAnimate.setDuration(m11913o()).alpha(0.0f).setListener(new d(abstractC2584z, viewPropertyAnimatorAnimate, view)).start();
    }

    /* renamed from: V */
    public void m12343V(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.AbstractC2584z) list.get(size)).f9228a.animate().cancel();
        }
    }

    /* renamed from: W */
    public void m12344W() {
        if (mo11914p()) {
            return;
        }
        m11907i();
    }

    /* renamed from: X */
    public final void m12345X(List list, RecyclerView.AbstractC2584z abstractC2584z) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (m12347Z(iVar, abstractC2584z) && iVar.f9418a == null && iVar.f9419b == null) {
                list.remove(iVar);
            }
        }
    }

    /* renamed from: Y */
    public final void m12346Y(i iVar) {
        RecyclerView.AbstractC2584z abstractC2584z = iVar.f9418a;
        if (abstractC2584z != null) {
            m12347Z(iVar, abstractC2584z);
        }
        RecyclerView.AbstractC2584z abstractC2584z2 = iVar.f9419b;
        if (abstractC2584z2 != null) {
            m12347Z(iVar, abstractC2584z2);
        }
    }

    /* renamed from: Z */
    public final boolean m12347Z(i iVar, RecyclerView.AbstractC2584z abstractC2584z) {
        boolean z11 = false;
        if (iVar.f9419b == abstractC2584z) {
            iVar.f9419b = null;
        } else {
            if (iVar.f9418a != abstractC2584z) {
                return false;
            }
            iVar.f9418a = null;
            z11 = true;
        }
        abstractC2584z.f9228a.setAlpha(1.0f);
        abstractC2584z.f9228a.setTranslationX(0.0f);
        abstractC2584z.f9228a.setTranslationY(0.0f);
        m12488C(abstractC2584z, z11);
        return true;
    }

    /* renamed from: a0 */
    public final void m12348a0(RecyclerView.AbstractC2584z abstractC2584z) {
        if (f9378s == null) {
            f9378s = new ValueAnimator().getInterpolator();
        }
        abstractC2584z.f9228a.animate().setInterpolator(f9378s);
        mo11908j(abstractC2584z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: g */
    public boolean mo11905g(RecyclerView.AbstractC2584z abstractC2584z, List list) {
        return !list.isEmpty() || super.mo11905g(abstractC2584z, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: j */
    public void mo11908j(RecyclerView.AbstractC2584z abstractC2584z) {
        View view = abstractC2584z.f9228a;
        view.animate().cancel();
        int size = this.f9381j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f9381j.get(size)).f9424a == abstractC2584z) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m12490E(abstractC2584z);
                this.f9381j.remove(size);
            }
        }
        m12345X(this.f9382k, abstractC2584z);
        if (this.f9379h.remove(abstractC2584z)) {
            view.setAlpha(1.0f);
            m12492G(abstractC2584z);
        }
        if (this.f9380i.remove(abstractC2584z)) {
            view.setAlpha(1.0f);
            m12486A(abstractC2584z);
        }
        for (int size2 = this.f9385n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f9385n.get(size2);
            m12345X(arrayList, abstractC2584z);
            if (arrayList.isEmpty()) {
                this.f9385n.remove(size2);
            }
        }
        for (int size3 = this.f9384m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f9384m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((j) arrayList2.get(size4)).f9424a == abstractC2584z) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m12490E(abstractC2584z);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f9384m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f9383l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f9383l.get(size5);
            if (arrayList3.remove(abstractC2584z)) {
                view.setAlpha(1.0f);
                m12486A(abstractC2584z);
                if (arrayList3.isEmpty()) {
                    this.f9383l.remove(size5);
                }
            }
        }
        this.f9388q.remove(abstractC2584z);
        this.f9386o.remove(abstractC2584z);
        this.f9389r.remove(abstractC2584z);
        this.f9387p.remove(abstractC2584z);
        m12344W();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: k */
    public void mo11909k() {
        int size = this.f9381j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f9381j.get(size);
            View view = jVar.f9424a.f9228a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m12490E(jVar.f9424a);
            this.f9381j.remove(size);
        }
        for (int size2 = this.f9379h.size() - 1; size2 >= 0; size2--) {
            m12492G((RecyclerView.AbstractC2584z) this.f9379h.get(size2));
            this.f9379h.remove(size2);
        }
        int size3 = this.f9380i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC2584z abstractC2584z = (RecyclerView.AbstractC2584z) this.f9380i.get(size3);
            abstractC2584z.f9228a.setAlpha(1.0f);
            m12486A(abstractC2584z);
            this.f9380i.remove(size3);
        }
        for (int size4 = this.f9382k.size() - 1; size4 >= 0; size4--) {
            m12346Y((i) this.f9382k.get(size4));
        }
        this.f9382k.clear();
        if (mo11914p()) {
            for (int size5 = this.f9384m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f9384m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f9424a.f9228a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m12490E(jVar2.f9424a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f9384m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f9383l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f9383l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC2584z abstractC2584z2 = (RecyclerView.AbstractC2584z) arrayList2.get(size8);
                    abstractC2584z2.f9228a.setAlpha(1.0f);
                    m12486A(abstractC2584z2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f9383l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f9385n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f9385n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m12346Y((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f9385n.remove(arrayList3);
                    }
                }
            }
            m12343V(this.f9388q);
            m12343V(this.f9387p);
            m12343V(this.f9386o);
            m12343V(this.f9389r);
            m11907i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: p */
    public boolean mo11914p() {
        return (this.f9380i.isEmpty() && this.f9382k.isEmpty() && this.f9381j.isEmpty() && this.f9379h.isEmpty() && this.f9387p.isEmpty() && this.f9388q.isEmpty() && this.f9386o.isEmpty() && this.f9389r.isEmpty() && this.f9384m.isEmpty() && this.f9383l.isEmpty() && this.f9385n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: u */
    public void mo11919u() {
        boolean zIsEmpty = this.f9379h.isEmpty();
        boolean zIsEmpty2 = this.f9381j.isEmpty();
        boolean zIsEmpty3 = this.f9382k.isEmpty();
        boolean zIsEmpty4 = this.f9380i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it = this.f9379h.iterator();
        while (it.hasNext()) {
            m12342U((RecyclerView.AbstractC2584z) it.next());
        }
        this.f9379h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f9381j);
            this.f9384m.add(arrayList);
            this.f9381j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                ViewCompat.m7288r0(((j) arrayList.get(0)).f9424a.f9228a, aVar, m11913o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f9382k);
            this.f9385n.add(arrayList2);
            this.f9382k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                ViewCompat.m7288r0(((i) arrayList2.get(0)).f9418a.f9228a, bVar, m11913o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.f9380i);
        this.f9383l.add(arrayList3);
        this.f9380i.clear();
        c cVar = new c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            ViewCompat.m7288r0(((RecyclerView.AbstractC2584z) arrayList3.get(0)).f9228a, cVar, (!zIsEmpty ? m11913o() : 0L) + Math.max(!zIsEmpty2 ? m11912n() : 0L, zIsEmpty3 ? 0L : m11911m()));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2616w
    /* renamed from: w */
    public boolean mo12349w(RecyclerView.AbstractC2584z abstractC2584z) {
        m12348a0(abstractC2584z);
        abstractC2584z.f9228a.setAlpha(0.0f);
        this.f9380i.add(abstractC2584z);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC2616w
    /* renamed from: x */
    public boolean mo12350x(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.AbstractC2584z abstractC2584z2, int i11, int i12, int i13, int i14) {
        if (abstractC2584z == abstractC2584z2) {
            return mo12351y(abstractC2584z, i11, i12, i13, i14);
        }
        float translationX = abstractC2584z.f9228a.getTranslationX();
        float translationY = abstractC2584z.f9228a.getTranslationY();
        float alpha = abstractC2584z.f9228a.getAlpha();
        m12348a0(abstractC2584z);
        int i15 = (int) ((i13 - i11) - translationX);
        int i16 = (int) ((i14 - i12) - translationY);
        abstractC2584z.f9228a.setTranslationX(translationX);
        abstractC2584z.f9228a.setTranslationY(translationY);
        abstractC2584z.f9228a.setAlpha(alpha);
        if (abstractC2584z2 != null) {
            m12348a0(abstractC2584z2);
            abstractC2584z2.f9228a.setTranslationX(-i15);
            abstractC2584z2.f9228a.setTranslationY(-i16);
            abstractC2584z2.f9228a.setAlpha(0.0f);
        }
        this.f9382k.add(new i(abstractC2584z, abstractC2584z2, i11, i12, i13, i14));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC2616w
    /* renamed from: y */
    public boolean mo12351y(RecyclerView.AbstractC2584z abstractC2584z, int i11, int i12, int i13, int i14) {
        View view = abstractC2584z.f9228a;
        int translationX = i11 + ((int) view.getTranslationX());
        int translationY = i12 + ((int) abstractC2584z.f9228a.getTranslationY());
        m12348a0(abstractC2584z);
        int i15 = i13 - translationX;
        int i16 = i14 - translationY;
        if (i15 == 0 && i16 == 0) {
            m12490E(abstractC2584z);
            return false;
        }
        if (i15 != 0) {
            view.setTranslationX(-i15);
        }
        if (i16 != 0) {
            view.setTranslationY(-i16);
        }
        this.f9381j.add(new j(abstractC2584z, translationX, translationY, i13, i14));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC2616w
    /* renamed from: z */
    public boolean mo12352z(RecyclerView.AbstractC2584z abstractC2584z) {
        m12348a0(abstractC2584z);
        this.f9379h.add(abstractC2584z);
        return true;
    }

    /* renamed from: androidx.recyclerview.widget.h$i */
    /* loaded from: classes3.dex */
    public static class i {

        /* renamed from: a */
        public RecyclerView.AbstractC2584z f9418a;

        /* renamed from: b */
        public RecyclerView.AbstractC2584z f9419b;

        /* renamed from: c */
        public int f9420c;

        /* renamed from: d */
        public int f9421d;

        /* renamed from: e */
        public int f9422e;

        /* renamed from: f */
        public int f9423f;

        public i(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.AbstractC2584z abstractC2584z2) {
            this.f9418a = abstractC2584z;
            this.f9419b = abstractC2584z2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f9418a + ", newHolder=" + this.f9419b + ", fromX=" + this.f9420c + ", fromY=" + this.f9421d + ", toX=" + this.f9422e + ", toY=" + this.f9423f + '}';
        }

        public i(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.AbstractC2584z abstractC2584z2, int i11, int i12, int i13, int i14) {
            this(abstractC2584z, abstractC2584z2);
            this.f9420c = i11;
            this.f9421d = i12;
            this.f9422e = i13;
            this.f9423f = i14;
        }
    }
}
