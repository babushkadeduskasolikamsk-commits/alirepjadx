package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import androidx.collection.C1377a;
import androidx.collection.C1399m;
import androidx.core.view.ViewCompat;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;
import p239g4.AbstractC14717a;
import p239g4.AbstractC14720d;
import p239g4.AbstractC14725i;
import p239g4.AbstractC14734r;
import p239g4.C14727k;
import p239g4.C14728l;
import p239g4.InterfaceC14742z;

/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: G */
    public static final int[] f10138G = {2, 1, 3, 4};

    /* renamed from: H */
    public static final AbstractC14720d f10139H = new C2822a();

    /* renamed from: I */
    public static ThreadLocal f10140I = new ThreadLocal();

    /* renamed from: D */
    public AbstractC2826e f10144D;

    /* renamed from: E */
    public C1377a f10145E;

    /* renamed from: t */
    public ArrayList f10166t;

    /* renamed from: u */
    public ArrayList f10167u;

    /* renamed from: a */
    public String f10147a = getClass().getName();

    /* renamed from: b */
    public long f10148b = -1;

    /* renamed from: c */
    public long f10149c = -1;

    /* renamed from: d */
    public TimeInterpolator f10150d = null;

    /* renamed from: e */
    public ArrayList f10151e = new ArrayList();

    /* renamed from: f */
    public ArrayList f10152f = new ArrayList();

    /* renamed from: g */
    public ArrayList f10153g = null;

    /* renamed from: h */
    public ArrayList f10154h = null;

    /* renamed from: i */
    public ArrayList f10155i = null;

    /* renamed from: j */
    public ArrayList f10156j = null;

    /* renamed from: k */
    public ArrayList f10157k = null;

    /* renamed from: l */
    public ArrayList f10158l = null;

    /* renamed from: m */
    public ArrayList f10159m = null;

    /* renamed from: n */
    public ArrayList f10160n = null;

    /* renamed from: o */
    public ArrayList f10161o = null;

    /* renamed from: p */
    public C14728l f10162p = new C14728l();

    /* renamed from: q */
    public C14728l f10163q = new C14728l();

    /* renamed from: r */
    public C2836f f10164r = null;

    /* renamed from: s */
    public int[] f10165s = f10138G;

    /* renamed from: v */
    public ViewGroup f10168v = null;

    /* renamed from: w */
    public boolean f10169w = false;

    /* renamed from: x */
    public ArrayList f10170x = new ArrayList();

    /* renamed from: y */
    public int f10171y = 0;

    /* renamed from: z */
    public boolean f10172z = false;

    /* renamed from: A */
    public boolean f10141A = false;

    /* renamed from: B */
    public ArrayList f10142B = null;

    /* renamed from: C */
    public ArrayList f10143C = new ArrayList();

    /* renamed from: F */
    public AbstractC14720d f10146F = f10139H;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface MatchOrder {
    }

    /* renamed from: androidx.transition.Transition$a */
    public static class C2822a extends AbstractC14720d {
        @Override // p239g4.AbstractC14720d
        /* renamed from: a */
        public Path mo13325a(float f11, float f12, float f13, float f14) {
            Path path = new Path();
            path.moveTo(f11, f12);
            path.lineTo(f13, f14);
            return path;
        }
    }

    /* renamed from: androidx.transition.Transition$b */
    /* loaded from: classes3.dex */
    public class C2823b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ C1377a f10173a;

        public C2823b(C1377a c1377a) {
            this.f10173a = c1377a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f10173a.remove(animator);
            Transition.this.f10170x.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.f10170x.add(animator);
        }
    }

    /* renamed from: androidx.transition.Transition$c */
    /* loaded from: classes3.dex */
    public class C2824c extends AnimatorListenerAdapter {
        public C2824c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.m13318s();
            animator.removeListener(this);
        }
    }

    /* renamed from: androidx.transition.Transition$d */
    /* loaded from: classes3.dex */
    public static class C2825d {

        /* renamed from: a */
        public View f10176a;

        /* renamed from: b */
        public String f10177b;

        /* renamed from: c */
        public C14727k f10178c;

        /* renamed from: d */
        public InterfaceC14742z f10179d;

        /* renamed from: e */
        public Transition f10180e;

        public C2825d(View view, String str, Transition transition, InterfaceC14742z interfaceC14742z, C14727k c14727k) {
            this.f10176a = view;
            this.f10177b = str;
            this.f10178c = c14727k;
            this.f10179d = interfaceC14742z;
            this.f10180e = transition;
        }
    }

    /* renamed from: androidx.transition.Transition$e */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC2826e {
    }

    /* renamed from: androidx.transition.Transition$f */
    /* loaded from: classes3.dex */
    public interface InterfaceC2827f {
        /* renamed from: a */
        void mo13326a(Transition transition);

        /* renamed from: b */
        void mo13327b(Transition transition);

        /* renamed from: c */
        void mo13328c(Transition transition);

        /* renamed from: d */
        void mo13329d(Transition transition);

        /* renamed from: e */
        void mo13330e(Transition transition);
    }

    /* renamed from: B */
    public static C1377a m13272B() {
        C1377a c1377a = (C1377a) f10140I.get();
        if (c1377a != null) {
            return c1377a;
        }
        C1377a c1377a2 = new C1377a();
        f10140I.set(c1377a2);
        return c1377a2;
    }

    /* renamed from: L */
    public static boolean m13273L(C14727k c14727k, C14727k c14727k2, String str) {
        Object obj = c14727k.f43592a.get(str);
        Object obj2 = c14727k2.f43592a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: e */
    public static void m13274e(C14728l c14728l, View view, C14727k c14727k) {
        c14728l.f43595a.put(view, c14727k);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (c14728l.f43596b.indexOfKey(id2) >= 0) {
                c14728l.f43596b.put(id2, null);
            } else {
                c14728l.f43596b.put(id2, view);
            }
        }
        String strM7229R = ViewCompat.m7229R(view);
        if (strM7229R != null) {
            if (c14728l.f43598d.containsKey(strM7229R)) {
                c14728l.f43598d.put(strM7229R, null);
            } else {
                c14728l.f43598d.put(strM7229R, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c14728l.f43597c.m5564j(itemIdAtPosition) < 0) {
                    ViewCompat.m7218L0(view, true);
                    c14728l.f43597c.mo5566m(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c14728l.f43597c.m5562f(itemIdAtPosition);
                if (view2 != null) {
                    ViewCompat.m7218L0(view2, false);
                    c14728l.f43597c.mo5566m(itemIdAtPosition, null);
                }
            }
        }
    }

    /* renamed from: A */
    public AbstractC14725i m13275A() {
        return null;
    }

    /* renamed from: C */
    public long m13276C() {
        return this.f10148b;
    }

    /* renamed from: D */
    public List m13277D() {
        return this.f10151e;
    }

    /* renamed from: E */
    public List m13278E() {
        return this.f10153g;
    }

    /* renamed from: F */
    public List m13279F() {
        return this.f10154h;
    }

    /* renamed from: G */
    public List m13280G() {
        return this.f10152f;
    }

    /* renamed from: H */
    public String[] mo13281H() {
        return null;
    }

    /* renamed from: I */
    public C14727k m13282I(View view, boolean z11) {
        C2836f c2836f = this.f10164r;
        if (c2836f != null) {
            return c2836f.m13282I(view, z11);
        }
        return (C14727k) (z11 ? this.f10162p : this.f10163q).f43595a.get(view);
    }

    /* renamed from: J */
    public boolean mo13283J(C14727k c14727k, C14727k c14727k2) {
        if (c14727k != null && c14727k2 != null) {
            String[] strArrMo13281H = mo13281H();
            if (strArrMo13281H != null) {
                for (String str : strArrMo13281H) {
                    if (m13273L(c14727k, c14727k2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = c14727k.f43592a.keySet().iterator();
                while (it.hasNext()) {
                    if (m13273L(c14727k, c14727k2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: K */
    public boolean m13284K(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id2 = view.getId();
        ArrayList arrayList3 = this.f10155i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList arrayList4 = this.f10156j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f10157k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((Class) this.f10157k.get(i11)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f10158l != null && ViewCompat.m7229R(view) != null && this.f10158l.contains(ViewCompat.m7229R(view))) {
            return false;
        }
        if ((this.f10151e.size() == 0 && this.f10152f.size() == 0 && (((arrayList = this.f10154h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f10153g) == null || arrayList2.isEmpty()))) || this.f10151e.contains(Integer.valueOf(id2)) || this.f10152f.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f10153g;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.m7229R(view))) {
            return true;
        }
        if (this.f10154h != null) {
            for (int i12 = 0; i12 < this.f10154h.size(); i12++) {
                if (((Class) this.f10154h.get(i12)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: M */
    public final void m13285M(C1377a c1377a, C1377a c1377a2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = (View) sparseArray.valueAt(i11);
            if (view2 != null && m13284K(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i11))) != null && m13284K(view)) {
                C14727k c14727k = (C14727k) c1377a.get(view2);
                C14727k c14727k2 = (C14727k) c1377a2.get(view);
                if (c14727k != null && c14727k2 != null) {
                    this.f10166t.add(c14727k);
                    this.f10167u.add(c14727k2);
                    c1377a.remove(view2);
                    c1377a2.remove(view);
                }
            }
        }
    }

    /* renamed from: N */
    public final void m13286N(C1377a c1377a, C1377a c1377a2) {
        C14727k c14727k;
        for (int size = c1377a.size() - 1; size >= 0; size--) {
            View view = (View) c1377a.m5518f(size);
            if (view != null && m13284K(view) && (c14727k = (C14727k) c1377a2.remove(view)) != null && m13284K(c14727k.f43593b)) {
                this.f10166t.add((C14727k) c1377a.mo5520h(size));
                this.f10167u.add(c14727k);
            }
        }
    }

    /* renamed from: O */
    public final void m13287O(C1377a c1377a, C1377a c1377a2, C1399m c1399m, C1399m c1399m2) {
        View view;
        int iM5569p = c1399m.m5569p();
        for (int i11 = 0; i11 < iM5569p; i11++) {
            View view2 = (View) c1399m.m5570q(i11);
            if (view2 != null && m13284K(view2) && (view = (View) c1399m2.m5562f(c1399m.m5565l(i11))) != null && m13284K(view)) {
                C14727k c14727k = (C14727k) c1377a.get(view2);
                C14727k c14727k2 = (C14727k) c1377a2.get(view);
                if (c14727k != null && c14727k2 != null) {
                    this.f10166t.add(c14727k);
                    this.f10167u.add(c14727k2);
                    c1377a.remove(view2);
                    c1377a2.remove(view);
                }
            }
        }
    }

    /* renamed from: P */
    public final void m13288P(C1377a c1377a, C1377a c1377a2, C1377a c1377a3, C1377a c1377a4) {
        View view;
        int size = c1377a3.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = (View) c1377a3.m5522j(i11);
            if (view2 != null && m13284K(view2) && (view = (View) c1377a4.get(c1377a3.m5518f(i11))) != null && m13284K(view)) {
                C14727k c14727k = (C14727k) c1377a.get(view2);
                C14727k c14727k2 = (C14727k) c1377a2.get(view);
                if (c14727k != null && c14727k2 != null) {
                    this.f10166t.add(c14727k);
                    this.f10167u.add(c14727k2);
                    c1377a.remove(view2);
                    c1377a2.remove(view);
                }
            }
        }
    }

    /* renamed from: Q */
    public final void m13289Q(C14728l c14728l, C14728l c14728l2) {
        C1377a c1377a = new C1377a(c14728l.f43595a);
        C1377a c1377a2 = new C1377a(c14728l2.f43595a);
        int i11 = 0;
        while (true) {
            int[] iArr = this.f10165s;
            if (i11 >= iArr.length) {
                m13304d(c1377a, c1377a2);
                return;
            }
            int i12 = iArr[i11];
            if (i12 == 1) {
                m13286N(c1377a, c1377a2);
            } else if (i12 == 2) {
                m13288P(c1377a, c1377a2, c14728l.f43598d, c14728l2.f43598d);
            } else if (i12 == 3) {
                m13285M(c1377a, c1377a2, c14728l.f43596b, c14728l2.f43596b);
            } else if (i12 == 4) {
                m13287O(c1377a, c1377a2, c14728l.f43597c, c14728l2.f43597c);
            }
            i11++;
        }
    }

    /* renamed from: R */
    public void mo13290R(View view) {
        if (this.f10141A) {
            return;
        }
        C1377a c1377aM13272B = m13272B();
        int size = c1377aM13272B.size();
        InterfaceC14742z interfaceC14742zM51853d = AbstractC14734r.m51853d(view);
        for (int i11 = size - 1; i11 >= 0; i11--) {
            C2825d c2825d = (C2825d) c1377aM13272B.m5522j(i11);
            if (c2825d.f10176a != null && interfaceC14742zM51853d.equals(c2825d.f10179d)) {
                AbstractC14717a.m51832b((Animator) c1377aM13272B.m5518f(i11));
            }
        }
        ArrayList arrayList = this.f10142B;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f10142B.clone();
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                ((InterfaceC2827f) arrayList2.get(i12)).mo13328c(this);
            }
        }
        this.f10172z = true;
    }

    /* renamed from: S */
    public void m13291S(ViewGroup viewGroup) {
        C2825d c2825d;
        this.f10166t = new ArrayList();
        this.f10167u = new ArrayList();
        m13289Q(this.f10162p, this.f10163q);
        C1377a c1377aM13272B = m13272B();
        int size = c1377aM13272B.size();
        InterfaceC14742z interfaceC14742zM51853d = AbstractC14734r.m51853d(viewGroup);
        for (int i11 = size - 1; i11 >= 0; i11--) {
            Animator animator = (Animator) c1377aM13272B.m5518f(i11);
            if (animator != null && (c2825d = (C2825d) c1377aM13272B.get(animator)) != null && c2825d.f10176a != null && interfaceC14742zM51853d.equals(c2825d.f10179d)) {
                C14727k c14727k = c2825d.f10178c;
                View view = c2825d.f10176a;
                C14727k c14727kM13282I = m13282I(view, true);
                C14727k c14727kM13322x = m13322x(view, true);
                if (c14727kM13282I == null && c14727kM13322x == null) {
                    c14727kM13322x = (C14727k) this.f10163q.f43595a.get(view);
                }
                if ((c14727kM13282I != null || c14727kM13322x != null) && c2825d.f10180e.mo13283J(c14727k, c14727kM13322x)) {
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        c1377aM13272B.remove(animator);
                    }
                }
            }
        }
        mo13317r(viewGroup, this.f10162p, this.f10163q, this.f10166t, this.f10167u);
        mo13296X();
    }

    /* renamed from: T */
    public Transition mo13292T(InterfaceC2827f interfaceC2827f) {
        ArrayList arrayList = this.f10142B;
        if (arrayList != null) {
            arrayList.remove(interfaceC2827f);
            if (this.f10142B.size() == 0) {
                this.f10142B = null;
            }
        }
        return this;
    }

    /* renamed from: U */
    public Transition mo13293U(View view) {
        this.f10152f.remove(view);
        return this;
    }

    /* renamed from: V */
    public void mo13294V(View view) {
        if (this.f10172z) {
            if (!this.f10141A) {
                C1377a c1377aM13272B = m13272B();
                int size = c1377aM13272B.size();
                InterfaceC14742z interfaceC14742zM51853d = AbstractC14734r.m51853d(view);
                for (int i11 = size - 1; i11 >= 0; i11--) {
                    C2825d c2825d = (C2825d) c1377aM13272B.m5522j(i11);
                    if (c2825d.f10176a != null && interfaceC14742zM51853d.equals(c2825d.f10179d)) {
                        AbstractC14717a.m51833c((Animator) c1377aM13272B.m5518f(i11));
                    }
                }
                ArrayList arrayList = this.f10142B;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f10142B.clone();
                    int size2 = arrayList2.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        ((InterfaceC2827f) arrayList2.get(i12)).mo13326a(this);
                    }
                }
            }
            this.f10172z = false;
        }
    }

    /* renamed from: W */
    public final void m13295W(Animator animator, C1377a c1377a) {
        if (animator != null) {
            animator.addListener(new C2823b(c1377a));
            m13306f(animator);
        }
    }

    /* renamed from: X */
    public void mo13296X() {
        m13307f0();
        C1377a c1377aM13272B = m13272B();
        Iterator it = this.f10143C.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (c1377aM13272B.containsKey(animator)) {
                m13307f0();
                m13295W(animator, c1377aM13272B);
            }
        }
        this.f10143C.clear();
        m13318s();
    }

    /* renamed from: Y */
    public Transition mo13297Y(long j11) {
        this.f10149c = j11;
        return this;
    }

    /* renamed from: Z */
    public void mo13298Z(AbstractC2826e abstractC2826e) {
        this.f10144D = abstractC2826e;
    }

    /* renamed from: a */
    public Transition mo13299a(InterfaceC2827f interfaceC2827f) {
        if (this.f10142B == null) {
            this.f10142B = new ArrayList();
        }
        this.f10142B.add(interfaceC2827f);
        return this;
    }

    /* renamed from: a0 */
    public Transition mo13300a0(TimeInterpolator timeInterpolator) {
        this.f10150d = timeInterpolator;
        return this;
    }

    /* renamed from: b0 */
    public void mo13301b0(AbstractC14720d abstractC14720d) {
        if (abstractC14720d == null) {
            this.f10146F = f10139H;
        } else {
            this.f10146F = abstractC14720d;
        }
    }

    /* renamed from: c */
    public Transition mo13302c(View view) {
        this.f10152f.add(view);
        return this;
    }

    public void cancel() {
        for (int size = this.f10170x.size() - 1; size >= 0; size--) {
            ((Animator) this.f10170x.get(size)).cancel();
        }
        ArrayList arrayList = this.f10142B;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f10142B.clone();
        int size2 = arrayList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((InterfaceC2827f) arrayList2.get(i11)).mo13330e(this);
        }
    }

    /* renamed from: d */
    public final void m13304d(C1377a c1377a, C1377a c1377a2) {
        for (int i11 = 0; i11 < c1377a.size(); i11++) {
            C14727k c14727k = (C14727k) c1377a.m5522j(i11);
            if (m13284K(c14727k.f43593b)) {
                this.f10166t.add(c14727k);
                this.f10167u.add(null);
            }
        }
        for (int i12 = 0; i12 < c1377a2.size(); i12++) {
            C14727k c14727k2 = (C14727k) c1377a2.m5522j(i12);
            if (m13284K(c14727k2.f43593b)) {
                this.f10167u.add(c14727k2);
                this.f10166t.add(null);
            }
        }
    }

    /* renamed from: e0 */
    public Transition mo13305e0(long j11) {
        this.f10148b = j11;
        return this;
    }

    /* renamed from: f */
    public void m13306f(Animator animator) {
        if (animator == null) {
            m13318s();
            return;
        }
        if (m13319u() >= 0) {
            animator.setDuration(m13319u());
        }
        if (m13276C() >= 0) {
            animator.setStartDelay(m13276C() + animator.getStartDelay());
        }
        if (m13321w() != null) {
            animator.setInterpolator(m13321w());
        }
        animator.addListener(new C2824c());
        animator.start();
    }

    /* renamed from: f0 */
    public void m13307f0() {
        if (this.f10171y == 0) {
            ArrayList arrayList = this.f10142B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f10142B.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((InterfaceC2827f) arrayList2.get(i11)).mo13327b(this);
                }
            }
            this.f10141A = false;
        }
        this.f10171y++;
    }

    /* renamed from: g0 */
    public String mo13308g0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f10149c != -1) {
            str2 = str2 + "dur(" + this.f10149c + ") ";
        }
        if (this.f10148b != -1) {
            str2 = str2 + "dly(" + this.f10148b + ") ";
        }
        if (this.f10150d != null) {
            str2 = str2 + "interp(" + this.f10150d + ") ";
        }
        if (this.f10151e.size() <= 0 && this.f10152f.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f10151e.size() > 0) {
            for (int i11 = 0; i11 < this.f10151e.size(); i11++) {
                if (i11 > 0) {
                    str3 = str3 + AVFSCacheConstants.COMMA_SEP;
                }
                str3 = str3 + this.f10151e.get(i11);
            }
        }
        if (this.f10152f.size() > 0) {
            for (int i12 = 0; i12 < this.f10152f.size(); i12++) {
                if (i12 > 0) {
                    str3 = str3 + AVFSCacheConstants.COMMA_SEP;
                }
                str3 = str3 + this.f10152f.get(i12);
            }
        }
        return str3 + ")";
    }

    /* renamed from: h */
    public abstract void mo13309h(C14727k c14727k);

    /* renamed from: j */
    public final void m13310j(View view, boolean z11) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList arrayList = this.f10155i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList arrayList2 = this.f10156j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f10157k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        if (((Class) this.f10157k.get(i11)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C14727k c14727k = new C14727k(view);
                    if (z11) {
                        mo13312m(c14727k);
                    } else {
                        mo13309h(c14727k);
                    }
                    c14727k.f43594c.add(this);
                    mo13311l(c14727k);
                    if (z11) {
                        m13274e(this.f10162p, view, c14727k);
                    } else {
                        m13274e(this.f10163q, view, c14727k);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f10159m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList arrayList5 = this.f10160n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f10161o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i12 = 0; i12 < size2; i12++) {
                                    if (((Class) this.f10161o.get(i12)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i13 = 0; i13 < viewGroup.getChildCount(); i13++) {
                                m13310j(viewGroup.getChildAt(i13), z11);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: m */
    public abstract void mo13312m(C14727k c14727k);

    /* renamed from: n */
    public void m13313n(ViewGroup viewGroup, boolean z11) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C1377a c1377a;
        m13314o(z11);
        if ((this.f10151e.size() > 0 || this.f10152f.size() > 0) && (((arrayList = this.f10153g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f10154h) == null || arrayList2.isEmpty()))) {
            for (int i11 = 0; i11 < this.f10151e.size(); i11++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f10151e.get(i11)).intValue());
                if (viewFindViewById != null) {
                    C14727k c14727k = new C14727k(viewFindViewById);
                    if (z11) {
                        mo13312m(c14727k);
                    } else {
                        mo13309h(c14727k);
                    }
                    c14727k.f43594c.add(this);
                    mo13311l(c14727k);
                    if (z11) {
                        m13274e(this.f10162p, viewFindViewById, c14727k);
                    } else {
                        m13274e(this.f10163q, viewFindViewById, c14727k);
                    }
                }
            }
            for (int i12 = 0; i12 < this.f10152f.size(); i12++) {
                View view = (View) this.f10152f.get(i12);
                C14727k c14727k2 = new C14727k(view);
                if (z11) {
                    mo13312m(c14727k2);
                } else {
                    mo13309h(c14727k2);
                }
                c14727k2.f43594c.add(this);
                mo13311l(c14727k2);
                if (z11) {
                    m13274e(this.f10162p, view, c14727k2);
                } else {
                    m13274e(this.f10163q, view, c14727k2);
                }
            }
        } else {
            m13310j(viewGroup, z11);
        }
        if (z11 || (c1377a = this.f10145E) == null) {
            return;
        }
        int size = c1377a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i13 = 0; i13 < size; i13++) {
            arrayList3.add(this.f10162p.f43598d.remove((String) this.f10145E.m5518f(i13)));
        }
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = (View) arrayList3.get(i14);
            if (view2 != null) {
                this.f10162p.f43598d.put((String) this.f10145E.m5522j(i14), view2);
            }
        }
    }

    /* renamed from: o */
    public void m13314o(boolean z11) {
        if (z11) {
            this.f10162p.f43595a.clear();
            this.f10162p.f43596b.clear();
            this.f10162p.f43597c.m5559c();
        } else {
            this.f10163q.f43595a.clear();
            this.f10163q.f43596b.clear();
            this.f10163q.f43597c.m5559c();
        }
    }

    @Override // 
    /* renamed from: p */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f10143C = new ArrayList();
            transition.f10162p = new C14728l();
            transition.f10163q = new C14728l();
            transition.f10166t = null;
            transition.f10167u = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: q */
    public Animator mo13316q(ViewGroup viewGroup, C14727k c14727k, C14727k c14727k2) {
        return null;
    }

    /* renamed from: r */
    public void mo13317r(ViewGroup viewGroup, C14728l c14728l, C14728l c14728l2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        C14727k c14727k;
        View view2;
        Animator animator2;
        C1377a c1377aM13272B = m13272B();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C14727k c14727k2 = (C14727k) arrayList.get(i11);
            C14727k c14727k3 = (C14727k) arrayList2.get(i11);
            if (c14727k2 != null && !c14727k2.f43594c.contains(this)) {
                c14727k2 = null;
            }
            if (c14727k3 != null && !c14727k3.f43594c.contains(this)) {
                c14727k3 = null;
            }
            if ((c14727k2 != null || c14727k3 != null) && (c14727k2 == null || c14727k3 == null || mo13283J(c14727k2, c14727k3))) {
                Animator animatorMo13316q = mo13316q(viewGroup, c14727k2, c14727k3);
                if (animatorMo13316q != null) {
                    if (c14727k3 != null) {
                        View view3 = c14727k3.f43593b;
                        String[] strArrMo13281H = mo13281H();
                        if (strArrMo13281H != null && strArrMo13281H.length > 0) {
                            c14727k = new C14727k(view3);
                            C14727k c14727k4 = (C14727k) c14728l2.f43595a.get(view3);
                            if (c14727k4 != null) {
                                int i12 = 0;
                                while (i12 < strArrMo13281H.length) {
                                    Map map = c14727k.f43592a;
                                    String[] strArr = strArrMo13281H;
                                    String str = strArr[i12];
                                    map.put(str, c14727k4.f43592a.get(str));
                                    i12++;
                                    strArrMo13281H = strArr;
                                }
                            }
                            int size2 = c1377aM13272B.size();
                            int i13 = 0;
                            while (true) {
                                if (i13 >= size2) {
                                    view2 = view3;
                                    animator2 = animatorMo13316q;
                                    break;
                                }
                                C2825d c2825d = (C2825d) c1377aM13272B.get((Animator) c1377aM13272B.m5518f(i13));
                                if (c2825d.f10178c != null && c2825d.f10176a == view3) {
                                    view2 = view3;
                                    if (c2825d.f10177b.equals(m13323y()) && c2825d.f10178c.equals(c14727k)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i13++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = animatorMo13316q;
                            c14727k = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = c14727k2.f43593b;
                        animator = animatorMo13316q;
                        c14727k = null;
                    }
                    if (animator != null) {
                        c1377aM13272B.put(animator, new C2825d(view, m13323y(), this, AbstractC14734r.m51853d(viewGroup), c14727k));
                        this.f10143C.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                Animator animator3 = (Animator) this.f10143C.get(sparseIntArray.keyAt(i14));
                animator3.setStartDelay((sparseIntArray.valueAt(i14) - LongCompanionObject.MAX_VALUE) + animator3.getStartDelay());
            }
        }
    }

    /* renamed from: s */
    public void m13318s() {
        int i11 = this.f10171y - 1;
        this.f10171y = i11;
        if (i11 == 0) {
            ArrayList arrayList = this.f10142B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f10142B.clone();
                int size = arrayList2.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((InterfaceC2827f) arrayList2.get(i12)).mo13329d(this);
                }
            }
            for (int i13 = 0; i13 < this.f10162p.f43597c.m5569p(); i13++) {
                View view = (View) this.f10162p.f43597c.m5570q(i13);
                if (view != null) {
                    ViewCompat.m7218L0(view, false);
                }
            }
            for (int i14 = 0; i14 < this.f10163q.f43597c.m5569p(); i14++) {
                View view2 = (View) this.f10163q.f43597c.m5570q(i14);
                if (view2 != null) {
                    ViewCompat.m7218L0(view2, false);
                }
            }
            this.f10141A = true;
        }
    }

    public String toString() {
        return mo13308g0("");
    }

    /* renamed from: u */
    public long m13319u() {
        return this.f10149c;
    }

    /* renamed from: v */
    public AbstractC2826e m13320v() {
        return this.f10144D;
    }

    /* renamed from: w */
    public TimeInterpolator m13321w() {
        return this.f10150d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.f10167u;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.f10166t;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return (p239g4.C14727k) r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        return null;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p239g4.C14727k m13322x(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            androidx.transition.f r0 = r5.f10164r
            if (r0 == 0) goto L9
            g4.k r6 = r0.m13322x(r6, r7)
            return r6
        L9:
            if (r7 == 0) goto Le
            java.util.ArrayList r0 = r5.f10166t
            goto L10
        Le:
            java.util.ArrayList r0 = r5.f10167u
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = 0
        L19:
            if (r3 >= r2) goto L2c
            java.lang.Object r4 = r0.get(r3)
            g4.k r4 = (p239g4.C14727k) r4
            if (r4 != 0) goto L24
            return r1
        L24:
            android.view.View r4 = r4.f43593b
            if (r4 != r6) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            r3 = -1
        L2d:
            if (r3 < 0) goto L3d
            if (r7 == 0) goto L34
            java.util.ArrayList r6 = r5.f10167u
            goto L36
        L34:
            java.util.ArrayList r6 = r5.f10166t
        L36:
            java.lang.Object r6 = r6.get(r3)
            g4.k r6 = (p239g4.C14727k) r6
            return r6
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.m13322x(android.view.View, boolean):g4.k");
    }

    /* renamed from: y */
    public String m13323y() {
        return this.f10147a;
    }

    /* renamed from: z */
    public AbstractC14720d m13324z() {
        return this.f10146F;
    }

    /* renamed from: c0 */
    public void mo13303c0(AbstractC14725i abstractC14725i) {
    }

    /* renamed from: l */
    public void mo13311l(C14727k c14727k) {
    }
}
