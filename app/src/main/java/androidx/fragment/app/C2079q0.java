package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.C1587e;
import java.util.ArrayList;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: androidx.fragment.app.q0 */
/* loaded from: classes3.dex */
public class C2079q0 extends AbstractC2081r0 {

    /* renamed from: androidx.fragment.app.q0$a */
    public class a extends Transition.EpicenterCallback {

        /* renamed from: a */
        public final /* synthetic */ Rect f7566a;

        public a(Rect rect) {
            this.f7566a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f7566a;
        }
    }

    /* renamed from: androidx.fragment.app.q0$b */
    public class b implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ View f7568a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f7569b;

        public b(View view, ArrayList arrayList) {
            this.f7568a = view;
            this.f7569b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f7568a.setVisibility(8);
            int size = this.f7569b.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((View) this.f7569b.get(i11)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }
    }

    /* renamed from: androidx.fragment.app.q0$c */
    public class c implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ Object f7571a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f7572b;

        /* renamed from: c */
        public final /* synthetic */ Object f7573c;

        /* renamed from: d */
        public final /* synthetic */ ArrayList f7574d;

        /* renamed from: e */
        public final /* synthetic */ Object f7575e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList f7576f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f7571a = obj;
            this.f7572b = arrayList;
            this.f7573c = obj2;
            this.f7574d = arrayList2;
            this.f7575e = obj3;
            this.f7576f = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f7571a;
            if (obj != null) {
                C2079q0.this.m10040D(obj, this.f7572b, null);
            }
            Object obj2 = this.f7573c;
            if (obj2 != null) {
                C2079q0.this.m10040D(obj2, this.f7574d, null);
            }
            Object obj3 = this.f7575e;
            if (obj3 != null) {
                C2079q0.this.m10040D(obj3, this.f7576f, null);
            }
        }
    }

    /* renamed from: androidx.fragment.app.q0$d */
    public class d implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ Runnable f7578a;

        public d(Runnable runnable) {
            this.f7578a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f7578a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* renamed from: androidx.fragment.app.q0$e */
    public class e extends Transition.EpicenterCallback {

        /* renamed from: a */
        public final /* synthetic */ Rect f7580a;

        public e(Rect rect) {
            this.f7580a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f7580a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f7580a;
        }
    }

    /* renamed from: C */
    public static boolean m10037C(Transition transition) {
        return (AbstractC2081r0.m10059l(transition.getTargetIds()) && AbstractC2081r0.m10059l(transition.getTargetNames()) && AbstractC2081r0.m10059l(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: A */
    public void mo10038A(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m10040D(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: B */
    public Object mo10039B(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* renamed from: D */
    public void m10040D(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i11 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i11 < transitionCount) {
                m10040D(transitionSet.getTransitionAt(i11), arrayList, arrayList2);
                i11++;
            }
            return;
        }
        if (m10037C(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i11 < size) {
            transition.addTarget((View) arrayList2.get(i11));
            i11++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget((View) arrayList.get(size2));
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: a */
    public void mo10041a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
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
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i11 < transitionCount) {
                mo10042b(transitionSet.getTransitionAt(i11), arrayList);
                i11++;
            }
            return;
        }
        if (m10037C(transition) || !AbstractC2081r0.m10059l(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i11 < size) {
            transition.addTarget((View) arrayList.get(i11));
            i11++;
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: e */
    public void mo10043e(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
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
    /* renamed from: m */
    public boolean mo10046m() {
        FragmentManager.m9674T0(4);
        return false;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: n */
    public boolean mo10047n(Object obj) {
        if (!FragmentManager.m9674T0(2)) {
            return false;
        }
        Objects.toString(obj);
        return false;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: o */
    public Object mo10048o(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: p */
    public Object mo10049p(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: r */
    public void mo10050r(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: s */
    public void mo10051s(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: u */
    public void mo10052u(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: v */
    public void mo10053v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m10063k(view, rect);
            ((Transition) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: w */
    public void mo10054w(Fragment fragment, Object obj, C1587e c1587e, Runnable runnable) {
        ((Transition) obj).addListener(new d(runnable));
    }

    @Override // androidx.fragment.app.AbstractC2081r0
    /* renamed from: z */
    public void mo10055z(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC2081r0.m10057f(targets, (View) arrayList.get(i11));
        }
        targets.add(view);
        arrayList.add(view);
        mo10042b(transitionSet, arrayList);
    }
}
