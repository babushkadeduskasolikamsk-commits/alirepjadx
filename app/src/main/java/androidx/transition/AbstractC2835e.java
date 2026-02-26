package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.collection.C1377a;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p239g4.AbstractC14724h;
import p239g4.C14718b;

/* renamed from: androidx.transition.e */
/* loaded from: classes.dex */
public abstract class AbstractC2835e {

    /* renamed from: a */
    public static Transition f10258a = new C14718b();

    /* renamed from: b */
    public static ThreadLocal f10259b = new ThreadLocal();

    /* renamed from: c */
    public static ArrayList f10260c = new ArrayList();

    /* renamed from: androidx.transition.e$a */
    /* loaded from: classes3.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        public Transition f10261a;

        /* renamed from: b */
        public ViewGroup f10262b;

        /* renamed from: androidx.transition.e$a$a, reason: collision with other inner class name */
        public class C23514a extends AbstractC2834d {

            /* renamed from: a */
            public final /* synthetic */ C1377a f10263a;

            public C23514a(C1377a c1377a) {
                this.f10263a = c1377a;
            }

            @Override // androidx.transition.Transition.InterfaceC2827f
            /* renamed from: d */
            public void mo13329d(Transition transition) {
                ((ArrayList) this.f10263a.get(a.this.f10262b)).remove(transition);
                transition.mo13292T(this);
            }
        }

        public a(Transition transition, ViewGroup viewGroup) {
            this.f10261a = transition;
            this.f10262b = viewGroup;
        }

        /* renamed from: a */
        public final void m13366a() {
            this.f10262b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f10262b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m13366a();
            if (!AbstractC2835e.f10260c.remove(this.f10262b)) {
                return true;
            }
            C1377a c1377aM13363c = AbstractC2835e.m13363c();
            ArrayList arrayList = (ArrayList) c1377aM13363c.get(this.f10262b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c1377aM13363c.put(this.f10262b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f10261a);
            this.f10261a.mo13299a(new C23514a(c1377aM13363c));
            this.f10261a.m13313n(this.f10262b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo13294V(this.f10262b);
                }
            }
            this.f10261a.m13291S(this.f10262b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m13366a();
            AbstractC2835e.f10260c.remove(this.f10262b);
            ArrayList arrayList = (ArrayList) AbstractC2835e.m13363c().get(this.f10262b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo13294V(this.f10262b);
                }
            }
            this.f10261a.m13314o(true);
        }
    }

    /* renamed from: a */
    public static void m13361a(ViewGroup viewGroup) {
        m13362b(viewGroup, null);
    }

    /* renamed from: b */
    public static void m13362b(ViewGroup viewGroup, Transition transition) {
        if (f10260c.contains(viewGroup) || !ViewCompat.m7257d0(viewGroup)) {
            return;
        }
        f10260c.add(viewGroup);
        if (transition == null) {
            transition = f10258a;
        }
        Transition transitionClone = transition.clone();
        m13365e(viewGroup, transitionClone);
        AbstractC14724h.m51839b(viewGroup, null);
        m13364d(viewGroup, transitionClone);
    }

    /* renamed from: c */
    public static C1377a m13363c() {
        C1377a c1377a;
        WeakReference weakReference = (WeakReference) f10259b.get();
        if (weakReference != null && (c1377a = (C1377a) weakReference.get()) != null) {
            return c1377a;
        }
        C1377a c1377a2 = new C1377a();
        f10259b.set(new WeakReference(c1377a2));
        return c1377a2;
    }

    /* renamed from: d */
    public static void m13364d(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        a aVar = new a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* renamed from: e */
    public static void m13365e(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = (ArrayList) m13363c().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Transition) it.next()).mo13290R(viewGroup);
            }
        }
        if (transition != null) {
            transition.m13313n(viewGroup, true);
        }
        AbstractC14724h.m51838a(viewGroup);
    }
}
