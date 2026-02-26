package androidx.fragment.app;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.C1587e;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC1710x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.fragment.app.r0 */
/* loaded from: classes3.dex */
public abstract class AbstractC2081r0 {

    /* renamed from: androidx.fragment.app.r0$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f7582a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f7583b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f7584c;

        /* renamed from: d */
        public final /* synthetic */ ArrayList f7585d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList f7586e;

        public a(int i11, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f7582a = i11;
            this.f7583b = arrayList;
            this.f7584c = arrayList2;
            this.f7585d = arrayList3;
            this.f7586e = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i11 = 0; i11 < this.f7582a; i11++) {
                ViewCompat.m7244Y0((View) this.f7583b.get(i11), (String) this.f7584c.get(i11));
                ViewCompat.m7244Y0((View) this.f7585d.get(i11), (String) this.f7586e.get(i11));
            }
        }
    }

    /* renamed from: f */
    public static void m10057f(List list, View view) {
        int size = list.size();
        if (m10058i(list, view, size)) {
            return;
        }
        if (ViewCompat.m7229R(view) != null) {
            list.add(view);
        }
        for (int i11 = size; i11 < list.size(); i11++) {
            View view2 = (View) list.get(i11);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = viewGroup.getChildAt(i12);
                    if (!m10058i(list, childAt, size) && ViewCompat.m7229R(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public static boolean m10058i(List list, View view, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (list.get(i12) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m10059l(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: A */
    public abstract void mo10038A(Object obj, ArrayList arrayList, ArrayList arrayList2);

    /* renamed from: B */
    public abstract Object mo10039B(Object obj);

    /* renamed from: a */
    public abstract void mo10041a(Object obj, View view);

    /* renamed from: b */
    public abstract void mo10042b(Object obj, ArrayList arrayList);

    /* renamed from: c */
    public void m10060c(Object obj) {
    }

    /* renamed from: d */
    public void m10061d(Object obj, Runnable runnable) {
    }

    /* renamed from: e */
    public abstract void mo10043e(ViewGroup viewGroup, Object obj);

    /* renamed from: g */
    public abstract boolean mo10044g(Object obj);

    /* renamed from: h */
    public abstract Object mo10045h(Object obj);

    /* renamed from: j */
    public Object m10062j(ViewGroup viewGroup, Object obj) {
        return null;
    }

    /* renamed from: k */
    public void m10063k(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* renamed from: m */
    public boolean mo10046m() {
        FragmentManager.m9674T0(4);
        return false;
    }

    /* renamed from: n */
    public boolean mo10047n(Object obj) {
        return false;
    }

    /* renamed from: o */
    public abstract Object mo10048o(Object obj, Object obj2, Object obj3);

    /* renamed from: p */
    public abstract Object mo10049p(Object obj, Object obj2, Object obj3);

    /* renamed from: q */
    public ArrayList m10064q(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) arrayList.get(i11);
            arrayList2.add(ViewCompat.m7229R(view));
            ViewCompat.m7244Y0(view, null);
        }
        return arrayList2;
    }

    /* renamed from: r */
    public abstract void mo10050r(Object obj, View view, ArrayList arrayList);

    /* renamed from: s */
    public abstract void mo10051s(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3);

    /* renamed from: t */
    public void m10065t(Object obj, float f11) {
    }

    /* renamed from: u */
    public abstract void mo10052u(Object obj, Rect rect);

    /* renamed from: v */
    public abstract void mo10053v(Object obj, View view);

    /* renamed from: w */
    public abstract void mo10054w(Fragment fragment, Object obj, C1587e c1587e, Runnable runnable);

    /* renamed from: x */
    public void m10066x(Fragment fragment, Object obj, C1587e c1587e, Runnable runnable, Runnable runnable2) {
        runnable2.run();
    }

    /* renamed from: y */
    public void m10067y(View view, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Map map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = (View) arrayList.get(i11);
            String strM7229R = ViewCompat.m7229R(view2);
            arrayList4.add(strM7229R);
            if (strM7229R != null) {
                ViewCompat.m7244Y0(view2, null);
                String str = (String) map.get(strM7229R);
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i12))) {
                        ViewCompat.m7244Y0((View) arrayList2.get(i12), strM7229R);
                        break;
                    }
                    i12++;
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC1710x.m7729a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* renamed from: z */
    public abstract void mo10055z(Object obj, View view, ArrayList arrayList);
}
