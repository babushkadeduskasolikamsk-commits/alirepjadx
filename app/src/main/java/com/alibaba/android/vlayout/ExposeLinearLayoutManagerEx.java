package com.alibaba.android.vlayout;

import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import p315j$.util.Objects;
import p387l9.C18894c;

/* loaded from: classes4.dex */
class ExposeLinearLayoutManagerEx extends LinearLayoutManager {
    private static final boolean DEBUG = false;
    static final int FLAG_INVALID = 4;
    static final int FLAG_UPDATED = 2;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33f;
    private static final String TAG = "ExposeLLManagerEx";
    public static final int VERTICAL = 1;
    private static Field vhField;
    private static Method vhSetFlags;
    private Object[] emptyArgs;
    private C18894c layoutChunkResultCache;
    private final C4245a mAnchorInfo;
    private final C4246b mChildHelperWrapper;
    protected Bundle mCurrentPendingSavedState;
    private int mCurrentPendingScrollPosition;
    private final Method mEnsureLayoutStateMethod;
    private boolean mLastStackFromEnd;
    protected C4247c mLayoutState;
    private AbstractC4256c mOrientationHelper;
    private int mPendingScrollPositionOffset;
    private RecyclerView mRecyclerView;
    private boolean mShouldReverseLayoutExpose;
    private int recycleOffset;

    /* renamed from: com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx$a */
    public class C4245a {

        /* renamed from: a */
        public int f14415a;

        /* renamed from: b */
        public int f14416b;

        /* renamed from: c */
        public boolean f14417c;

        public C4245a() {
        }

        /* renamed from: a */
        public void m17917a() {
            this.f14416b = this.f14417c ? ExposeLinearLayoutManagerEx.this.mOrientationHelper.mo17952i() : ExposeLinearLayoutManagerEx.this.mOrientationHelper.mo17954k();
        }

        /* renamed from: b */
        public void m17918b(View view) {
            if (this.f14417c) {
                this.f14416b = ExposeLinearLayoutManagerEx.this.mOrientationHelper.mo17947d(view) + ExposeLinearLayoutManagerEx.this.computeAlignOffset(view, this.f14417c, true) + ExposeLinearLayoutManagerEx.this.mOrientationHelper.m17956m();
            } else {
                this.f14416b = ExposeLinearLayoutManagerEx.this.mOrientationHelper.mo17950g(view) + ExposeLinearLayoutManagerEx.this.computeAlignOffset(view, this.f14417c, true);
            }
            this.f14415a = ExposeLinearLayoutManagerEx.this.getPosition(view);
        }

        /* renamed from: c */
        public boolean m17919c(View view, RecyclerView.C2581w c2581w) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            if (c2571m.m11987d() || c2571m.m11985b() < 0 || c2571m.m11985b() >= c2581w.m12074c()) {
                return false;
            }
            m17918b(view);
            return true;
        }

        /* renamed from: d */
        public void m17920d() {
            this.f14415a = -1;
            this.f14416b = Integer.MIN_VALUE;
            this.f14417c = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f14415a + ", mCoordinate=" + this.f14416b + ", mLayoutFromEnd=" + this.f14417c + '}';
        }
    }

    /* renamed from: com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx$b */
    public class C4246b {

        /* renamed from: a */
        public Object f14419a;

        /* renamed from: b */
        public Method f14420b;

        /* renamed from: c */
        public Method f14421c;

        /* renamed from: d */
        public Method f14422d;

        /* renamed from: e */
        public Method f14423e;

        /* renamed from: f */
        public Field f14424f;

        /* renamed from: g */
        public Object f14425g;

        /* renamed from: h */
        public Method f14426h;

        /* renamed from: i */
        public Field f14427i;

        /* renamed from: j */
        public List f14428j;

        /* renamed from: k */
        public RecyclerView.LayoutManager f14429k;

        /* renamed from: l */
        public Object[] f14430l = new Object[1];

        public C4246b(RecyclerView.LayoutManager layoutManager) throws NoSuchFieldException, SecurityException {
            this.f14429k = layoutManager;
            try {
                Field declaredField = RecyclerView.LayoutManager.class.getDeclaredField("mChildHelper");
                this.f14427i = declaredField;
                declaredField.setAccessible(true);
                m17921a();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: a */
        public void m17921a() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
            Class<?> cls = Integer.TYPE;
            try {
                if (this.f14419a == null) {
                    Object obj = this.f14427i.get(this.f14429k);
                    this.f14419a = obj;
                    if (obj == null) {
                        return;
                    }
                    Class<?> cls2 = obj.getClass();
                    Method declaredMethod = cls2.getDeclaredMethod("hide", View.class);
                    this.f14420b = declaredMethod;
                    declaredMethod.setAccessible(true);
                    try {
                        Method declaredMethod2 = cls2.getDeclaredMethod("findHiddenNonRemovedView", cls, cls);
                        this.f14421c = declaredMethod2;
                        declaredMethod2.setAccessible(true);
                    } catch (NoSuchMethodException unused) {
                        Method declaredMethod3 = cls2.getDeclaredMethod("findHiddenNonRemovedView", cls);
                        this.f14422d = declaredMethod3;
                        declaredMethod3.setAccessible(true);
                    }
                    Method declaredMethod4 = cls2.getDeclaredMethod("isHidden", View.class);
                    this.f14423e = declaredMethod4;
                    declaredMethod4.setAccessible(true);
                    Field declaredField = cls2.getDeclaredField("mBucket");
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(this.f14419a);
                    this.f14425g = obj2;
                    Method declaredMethod5 = obj2.getClass().getDeclaredMethod("clear", cls);
                    this.f14426h = declaredMethod5;
                    declaredMethod5.setAccessible(true);
                    Field declaredField2 = cls2.getDeclaredField("mHiddenViews");
                    this.f14424f = declaredField2;
                    declaredField2.setAccessible(true);
                    this.f14428j = (List) this.f14424f.get(this.f14419a);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: b */
        public View m17922b(int i11, int i12) {
            try {
                m17921a();
                Method method = this.f14421c;
                if (method != null) {
                    return (View) method.invoke(this.f14419a, Integer.valueOf(i11), -1);
                }
                Method method2 = this.f14422d;
                if (method2 != null) {
                    return (View) method2.invoke(this.f14419a, Integer.valueOf(i11));
                }
                return null;
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return null;
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
                return null;
            } catch (Exception e13) {
                e13.printStackTrace();
                return null;
            }
        }

        /* renamed from: c */
        public void m17923c(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                m17921a();
                if (this.f14428j.indexOf(view) < 0) {
                    Object[] objArr = this.f14430l;
                    objArr[0] = view;
                    this.f14420b.invoke(this.f14419a, objArr);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: d */
        public boolean m17924d(View view) {
            try {
                m17921a();
                Object[] objArr = this.f14430l;
                objArr[0] = view;
                return ((Boolean) this.f14423e.invoke(this.f14419a, objArr)).booleanValue();
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return false;
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
                return false;
            } catch (Exception e13) {
                e13.printStackTrace();
                return false;
            }
        }

        /* renamed from: e */
        public void m17925e(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                m17921a();
                this.f14430l[0] = Integer.valueOf(ExposeLinearLayoutManagerEx.this.mRecyclerView.indexOfChild(view));
                this.f14426h.invoke(this.f14425g, this.f14430l);
                List list = this.f14428j;
                if (list != null) {
                    list.remove(view);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx$c */
    public static class C4247c {

        /* renamed from: a */
        public Method f14432a;

        /* renamed from: d */
        public int f14435d;

        /* renamed from: e */
        public int f14436e;

        /* renamed from: f */
        public int f14437f;

        /* renamed from: g */
        public int f14438g;

        /* renamed from: h */
        public int f14439h;

        /* renamed from: i */
        public int f14440i;

        /* renamed from: b */
        public boolean f14433b = false;

        /* renamed from: c */
        public boolean f14434c = true;

        /* renamed from: j */
        public int f14441j = 0;

        /* renamed from: k */
        public int f14442k = 0;

        /* renamed from: l */
        public boolean f14443l = false;

        /* renamed from: m */
        public List f14444m = null;

        public C4247c() throws NoSuchMethodException, SecurityException {
            this.f14432a = null;
            try {
                Method declaredMethod = RecyclerView.AbstractC2584z.class.getDeclaredMethod("x", null);
                this.f14432a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
                throw new RuntimeException(e11);
            }
        }

        /* renamed from: a */
        public boolean m17926a(RecyclerView.C2581w c2581w) {
            int i11 = this.f14437f;
            return i11 >= 0 && i11 < c2581w.m12074c();
        }

        /* renamed from: b */
        public View m17927b(RecyclerView.C2577s c2577s) {
            if (this.f14444m != null) {
                return m17928c();
            }
            View viewM12036o = c2577s.m12036o(this.f14437f);
            this.f14437f += this.f14438g;
            return viewM12036o;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0053 A[EDGE_INSN: B:35:0x0053->B:28:0x0053 BREAK  A[LOOP:0: B:3:0x000d->B:27:0x0050], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0050 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.view.View m17928c() {
            /*
                r9 = this;
                java.util.List r0 = r9.f14444m
                int r0 = r0.size()
                r1 = 0
                r2 = 2147483647(0x7fffffff, float:NaN)
                r3 = 0
                r5 = r1
                r4 = 0
            Ld:
                if (r4 >= r0) goto L53
                java.util.List r6 = r9.f14444m
                java.lang.Object r6 = r6.get(r4)
                androidx.recyclerview.widget.RecyclerView$z r6 = (androidx.recyclerview.widget.RecyclerView.AbstractC2584z) r6
                boolean r7 = r9.f14443l
                if (r7 != 0) goto L3b
                java.lang.reflect.Method r7 = r9.f14432a     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2a
                java.lang.Object r7 = r7.invoke(r6, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2a
                java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2a
                boolean r7 = r7.booleanValue()     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2a
                goto L34
            L28:
                r7 = move-exception
                goto L2c
            L2a:
                r7 = move-exception
                goto L30
            L2c:
                r7.printStackTrace()
                goto L33
            L30:
                r7.printStackTrace()
            L33:
                r7 = 0
            L34:
                boolean r8 = r9.f14443l
                if (r8 != 0) goto L3b
                if (r7 == 0) goto L3b
                goto L50
            L3b:
                int r7 = r6.m12116p()
                int r8 = r9.f14437f
                int r7 = r7 - r8
                int r8 = r9.f14438g
                int r7 = r7 * r8
                if (r7 >= 0) goto L49
                goto L50
            L49:
                if (r7 >= r2) goto L50
                r5 = r6
                if (r7 != 0) goto L4f
                goto L53
            L4f:
                r2 = r7
            L50:
                int r4 = r4 + 1
                goto Ld
            L53:
                if (r5 == 0) goto L61
                int r0 = r5.m12116p()
                int r1 = r9.f14438g
                int r0 = r0 + r1
                r9.f14437f = r0
                android.view.View r0 = r5.f9228a
                return r0
            L61:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx.C4247c.m17928c():android.view.View");
        }
    }

    /* renamed from: com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx$d */
    public static class C4248d {

        /* renamed from: b */
        public static Method f14445b;

        /* renamed from: c */
        public static Method f14446c;

        /* renamed from: d */
        public static Method f14447d;

        /* renamed from: e */
        public static Method f14448e;

        /* renamed from: f */
        public static Method f14449f;

        /* renamed from: a */
        public RecyclerView.AbstractC2584z f14450a;

        static {
            try {
                Method declaredMethod = RecyclerView.AbstractC2584z.class.getDeclaredMethod("L", null);
                f14445b = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = RecyclerView.AbstractC2584z.class.getDeclaredMethod(MtopJSBridge.MtopJSParam.f38572V, null);
                f14446c = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = RecyclerView.AbstractC2584z.class.getDeclaredMethod("x", null);
                f14447d = declaredMethod3;
                declaredMethod3.setAccessible(true);
                Class cls = Integer.TYPE;
                Method declaredMethod4 = RecyclerView.AbstractC2584z.class.getDeclaredMethod("H", cls, cls);
                f14449f = declaredMethod4;
                declaredMethod4.setAccessible(true);
                try {
                    f14448e = RecyclerView.AbstractC2584z.class.getDeclaredMethod("isChanged", null);
                } catch (NoSuchMethodException unused) {
                    f14448e = RecyclerView.AbstractC2584z.class.getDeclaredMethod("A", null);
                }
                f14448e.setAccessible(true);
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
            }
        }

        public C4248d(RecyclerView.AbstractC2584z abstractC2584z) {
            this.f14450a = abstractC2584z;
        }

        /* renamed from: a */
        public boolean m17929a() {
            Method method = f14448e;
            if (method == null) {
                return true;
            }
            try {
                return ((Boolean) method.invoke(this.f14450a, null)).booleanValue();
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return true;
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
                return true;
            }
        }

        /* renamed from: b */
        public boolean m17930b() {
            Method method = f14446c;
            if (method == null) {
                return true;
            }
            try {
                return ((Boolean) method.invoke(this.f14450a, null)).booleanValue();
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return true;
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
                return true;
            }
        }

        /* renamed from: c */
        public boolean m17931c() {
            Method method = f14447d;
            if (method == null) {
                return true;
            }
            try {
                return ((Boolean) method.invoke(this.f14450a, null)).booleanValue();
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return true;
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
                return true;
            }
        }

        /* renamed from: d */
        public boolean m17932d() {
            return m17930b() || m17931c() || m17929a();
        }
    }

    public ExposeLinearLayoutManagerEx(Context context) {
        this(context, 1, false);
    }

    public static void attachViewHolder(RecyclerView.C2571m c2571m, RecyclerView.AbstractC2584z abstractC2584z) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            if (vhField == null) {
                vhField = RecyclerView.C2571m.class.getDeclaredField("a");
            }
            vhField.setAccessible(true);
            vhField.set(c2571m, abstractC2584z);
            if (vhSetFlags == null) {
                Class cls = Integer.TYPE;
                Method declaredMethod = RecyclerView.AbstractC2584z.class.getDeclaredMethod("H", cls, cls);
                vhSetFlags = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            vhSetFlags.invoke(abstractC2584z, 4, 4);
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
        }
    }

    private int convertFocusDirectionToLayoutDirectionExpose(int i11) {
        int orientation = getOrientation();
        if (i11 == 1) {
            return -1;
        }
        if (i11 != 2) {
            return i11 != 17 ? i11 != 33 ? i11 != 66 ? (i11 == 130 && orientation == 1) ? 1 : Integer.MIN_VALUE : orientation == 0 ? 1 : Integer.MIN_VALUE : orientation == 1 ? -1 : Integer.MIN_VALUE : orientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        return 1;
    }

    private View findReferenceChildInternal(int i11, int i12, int i13) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ensureLayoutStateExpose();
        int iMo17954k = this.mOrientationHelper.mo17954k();
        int iMo17952i = this.mOrientationHelper.mo17952i();
        int i14 = i12 > i11 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            int position = getPosition(childAt);
            if (position >= 0 && position < i13) {
                if (((RecyclerView.C2571m) childAt.getLayoutParams()).m11987d()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.mo17950g(childAt) < iMo17952i && this.mOrientationHelper.mo17947d(childAt) >= iMo17954k) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i11 += i14;
        }
        return view != null ? view : view2;
    }

    private int fixLayoutEndGapExpose(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11) {
        int iMo17952i;
        int iMo17952i2 = this.mOrientationHelper.mo17952i() - i11;
        if (iMo17952i2 <= 0) {
            return 0;
        }
        int i12 = -scrollInternalBy(-iMo17952i2, c2577s, c2581w);
        int i13 = i11 + i12;
        if (!z11 || (iMo17952i = this.mOrientationHelper.mo17952i() - i13) <= 0) {
            return i12;
        }
        this.mOrientationHelper.mo17957n(iMo17952i);
        return iMo17952i + i12;
    }

    private int fixLayoutStartGapExpose(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, boolean z11) {
        int iMo17954k;
        int iMo17954k2 = i11 - this.mOrientationHelper.mo17954k();
        if (iMo17954k2 <= 0) {
            return 0;
        }
        int i12 = -scrollInternalBy(iMo17954k2, c2577s, c2581w);
        int i13 = i11 + i12;
        if (!z11 || (iMo17954k = i13 - this.mOrientationHelper.mo17954k()) <= 0) {
            return i12;
        }
        this.mOrientationHelper.mo17957n(-iMo17954k);
        return i12 - iMo17954k;
    }

    private View getChildClosestToEndExpose() {
        return getChildAt(this.mShouldReverseLayoutExpose ? 0 : getChildCount() - 1);
    }

    private View getChildClosestToStartExpose() {
        return getChildAt(this.mShouldReverseLayoutExpose ? getChildCount() - 1 : 0);
    }

    public static boolean isViewHolderUpdated(RecyclerView.AbstractC2584z abstractC2584z) {
        return new C4248d(abstractC2584z).m17932d();
    }

    private void layoutForPredictiveAnimationsExpose(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11, int i12) {
        if (!c2581w.m12079h() || getChildCount() == 0 || c2581w.m12077f() || !supportsPredictiveItemAnimations()) {
            return;
        }
        List listM12032k = c2577s.m12032k();
        int size = listM12032k.size();
        int position = getPosition(getChildAt(0));
        int i13 = 0;
        int iMo17948e = 0;
        int iMo17948e2 = 0;
        while (true) {
            if (i13 >= size) {
                break;
            }
            RecyclerView.AbstractC2584z abstractC2584z = (RecyclerView.AbstractC2584z) listM12032k.get(i13);
            if ((abstractC2584z.m12116p() < position) != this.mShouldReverseLayoutExpose) {
                iMo17948e += this.mOrientationHelper.mo17948e(abstractC2584z.f9228a);
            } else {
                iMo17948e2 += this.mOrientationHelper.mo17948e(abstractC2584z.f9228a);
            }
            i13++;
        }
        this.mLayoutState.f14444m = listM12032k;
        if (iMo17948e > 0) {
            updateLayoutStateToFillStartExpose(getPosition(getChildClosestToStartExpose()), i11);
            C4247c c4247c = this.mLayoutState;
            c4247c.f14441j = iMo17948e;
            c4247c.f14436e = 0;
            c4247c.f14437f += this.mShouldReverseLayoutExpose ? 1 : -1;
            c4247c.f14433b = true;
            fill(c2577s, c4247c, c2581w, false);
        }
        if (iMo17948e2 > 0) {
            updateLayoutStateToFillEndExpose(getPosition(getChildClosestToEndExpose()), i12);
            C4247c c4247c2 = this.mLayoutState;
            c4247c2.f14441j = iMo17948e2;
            c4247c2.f14436e = 0;
            c4247c2.f14437f += this.mShouldReverseLayoutExpose ? -1 : 1;
            c4247c2.f14433b = true;
            fill(c2577s, c4247c2, c2581w, false);
        }
        this.mLayoutState.f14444m = null;
    }

    private void logChildren() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            getPosition(childAt);
            this.mOrientationHelper.mo17950g(childAt);
        }
    }

    private View myFindFirstReferenceChild(int i11) {
        return findReferenceChildInternal(0, getChildCount(), i11);
    }

    private View myFindLastReferenceChild(int i11) {
        return findReferenceChildInternal(getChildCount() - 1, -1, i11);
    }

    private View myFindReferenceChildClosestToEnd(RecyclerView.C2581w c2581w) {
        boolean z11 = this.mShouldReverseLayoutExpose;
        int iM12074c = c2581w.m12074c();
        return z11 ? myFindFirstReferenceChild(iM12074c) : myFindLastReferenceChild(iM12074c);
    }

    private View myFindReferenceChildClosestToStart(RecyclerView.C2581w c2581w) {
        boolean z11 = this.mShouldReverseLayoutExpose;
        int iM12074c = c2581w.m12074c();
        return z11 ? myFindLastReferenceChild(iM12074c) : myFindFirstReferenceChild(iM12074c);
    }

    private void myResolveShouldLayoutReverse() {
        if (getOrientation() == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayoutExpose = getReverseLayout();
        } else {
            this.mShouldReverseLayoutExpose = !getReverseLayout();
        }
    }

    private void recycleByLayoutStateExpose(RecyclerView.C2577s c2577s, C4247c c4247c) {
        if (c4247c.f14434c) {
            if (c4247c.f14439h == -1) {
                recycleViewsFromEndExpose(c2577s, c4247c.f14440i);
            } else {
                recycleViewsFromStartExpose(c2577s, c4247c.f14440i);
            }
        }
    }

    private void recycleViewsFromEndExpose(RecyclerView.C2577s c2577s, int i11) {
        int childCount = getChildCount();
        if (i11 < 0) {
            return;
        }
        int iMo17951h = this.mOrientationHelper.mo17951h() - i11;
        if (this.mShouldReverseLayoutExpose) {
            for (int i12 = 0; i12 < childCount; i12++) {
                if (this.mOrientationHelper.mo17950g(getChildAt(i12)) - this.recycleOffset < iMo17951h) {
                    recycleChildren(c2577s, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = childCount - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            if (this.mOrientationHelper.mo17950g(getChildAt(i14)) - this.recycleOffset < iMo17951h) {
                recycleChildren(c2577s, i13, i14);
                return;
            }
        }
    }

    private void recycleViewsFromStartExpose(RecyclerView.C2577s c2577s, int i11) {
        if (i11 < 0) {
            return;
        }
        int childCount = getChildCount();
        if (!this.mShouldReverseLayoutExpose) {
            for (int i12 = 0; i12 < childCount; i12++) {
                if (this.mOrientationHelper.mo17947d(getChildAt(i12)) + this.recycleOffset > i11) {
                    recycleChildren(c2577s, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = childCount - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            if (this.mOrientationHelper.mo17947d(getChildAt(i14)) + this.recycleOffset > i11) {
                recycleChildren(c2577s, i13, i14);
                return;
            }
        }
    }

    private boolean updateAnchorFromChildrenExpose(RecyclerView.C2581w c2581w, C4245a c4245a) {
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && c4245a.m17919c(focusedChild, c2581w)) {
            return true;
        }
        if (this.mLastStackFromEnd != getStackFromEnd()) {
            return false;
        }
        View viewMyFindReferenceChildClosestToEnd = c4245a.f14417c ? myFindReferenceChildClosestToEnd(c2581w) : myFindReferenceChildClosestToStart(c2581w);
        if (viewMyFindReferenceChildClosestToEnd == null) {
            return false;
        }
        c4245a.m17918b(viewMyFindReferenceChildClosestToEnd);
        if (!c2581w.m12077f() && supportsPredictiveItemAnimations() && (this.mOrientationHelper.mo17950g(viewMyFindReferenceChildClosestToEnd) >= this.mOrientationHelper.mo17952i() || this.mOrientationHelper.mo17947d(viewMyFindReferenceChildClosestToEnd) < this.mOrientationHelper.mo17954k())) {
            c4245a.f14416b = c4245a.f14417c ? this.mOrientationHelper.mo17952i() : this.mOrientationHelper.mo17954k();
        }
        return true;
    }

    private boolean updateAnchorFromPendingDataExpose(RecyclerView.C2581w c2581w, C4245a c4245a) {
        int i11;
        if (!c2581w.m12077f() && (i11 = this.mCurrentPendingScrollPosition) != -1) {
            if (i11 >= 0 && i11 < c2581w.m12074c()) {
                c4245a.f14415a = this.mCurrentPendingScrollPosition;
                Bundle bundle = this.mCurrentPendingSavedState;
                if (bundle != null && bundle.getInt("AnchorPosition") >= 0) {
                    boolean z11 = this.mCurrentPendingSavedState.getBoolean("AnchorLayoutFromEnd");
                    c4245a.f14417c = z11;
                    if (z11) {
                        c4245a.f14416b = this.mOrientationHelper.mo17952i() - this.mCurrentPendingSavedState.getInt("AnchorOffset");
                    } else {
                        c4245a.f14416b = this.mOrientationHelper.mo17954k() + this.mCurrentPendingSavedState.getInt("AnchorOffset");
                    }
                    return true;
                }
                if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                    boolean z12 = this.mShouldReverseLayoutExpose;
                    c4245a.f14417c = z12;
                    if (z12) {
                        c4245a.f14416b = this.mOrientationHelper.mo17952i() - this.mPendingScrollPositionOffset;
                    } else {
                        c4245a.f14416b = this.mOrientationHelper.mo17954k() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.mCurrentPendingScrollPosition);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0) {
                        c4245a.f14417c = (this.mCurrentPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayoutExpose;
                    }
                    c4245a.m17917a();
                } else {
                    if (this.mOrientationHelper.mo17948e(viewFindViewByPosition) > this.mOrientationHelper.mo17955l()) {
                        c4245a.m17917a();
                        return true;
                    }
                    if (this.mOrientationHelper.mo17950g(viewFindViewByPosition) - this.mOrientationHelper.mo17954k() < 0) {
                        c4245a.f14416b = this.mOrientationHelper.mo17954k();
                        c4245a.f14417c = false;
                        return true;
                    }
                    if (this.mOrientationHelper.mo17952i() - this.mOrientationHelper.mo17947d(viewFindViewByPosition) < 0) {
                        c4245a.f14416b = this.mOrientationHelper.mo17952i();
                        c4245a.f14417c = true;
                        return true;
                    }
                    c4245a.f14416b = c4245a.f14417c ? this.mOrientationHelper.mo17947d(viewFindViewByPosition) + this.mOrientationHelper.m17956m() : this.mOrientationHelper.mo17950g(viewFindViewByPosition);
                }
                return true;
            }
            this.mCurrentPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    private void updateAnchorInfoForLayoutExpose(RecyclerView.C2581w c2581w, C4245a c4245a) {
        if (updateAnchorFromPendingDataExpose(c2581w, c4245a) || updateAnchorFromChildrenExpose(c2581w, c4245a)) {
            return;
        }
        c4245a.m17917a();
        c4245a.f14415a = getStackFromEnd() ? c2581w.m12074c() - 1 : 0;
    }

    private void updateLayoutStateToFillEndExpose(C4245a c4245a) {
        updateLayoutStateToFillEndExpose(c4245a.f14415a, c4245a.f14416b);
    }

    private void updateLayoutStateToFillStartExpose(C4245a c4245a) {
        updateLayoutStateToFillStartExpose(c4245a.f14415a, c4245a.f14416b);
    }

    private void validateChildOrderExpose() {
        getChildCount();
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iMo17950g = this.mOrientationHelper.mo17950g(getChildAt(0));
        if (this.mShouldReverseLayoutExpose) {
            for (int i11 = 1; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                int position2 = getPosition(childAt);
                int iMo17950g2 = this.mOrientationHelper.mo17950g(childAt);
                if (position2 < position) {
                    logChildren();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("detected invalid position. loc invalid? ");
                    sb2.append(iMo17950g2 < iMo17950g);
                    throw new RuntimeException(sb2.toString());
                }
                if (iMo17950g2 > iMo17950g) {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i12 = 1; i12 < getChildCount(); i12++) {
            View childAt2 = getChildAt(i12);
            int position3 = getPosition(childAt2);
            int iMo17950g3 = this.mOrientationHelper.mo17950g(childAt2);
            if (position3 < position) {
                logChildren();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("detected invalid position. loc invalid? ");
                sb3.append(iMo17950g3 < iMo17950g);
                throw new RuntimeException(sb3.toString());
            }
            if (iMo17950g3 < iMo17950g) {
                logChildren();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    public void addHiddenView(View view, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        addView(view, z11 ? 0 : -1);
        this.mChildHelperWrapper.m17923c(view);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mCurrentPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public int computeAlignOffset(int i11, boolean z11, boolean z12) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC2580v.b
    public PointF computeScrollVectorForPosition(int i11) {
        if (getChildCount() == 0) {
            return null;
        }
        int i12 = (i11 < getPosition(getChildAt(0))) != this.mShouldReverseLayoutExpose ? -1 : 1;
        return getOrientation() == 0 ? new PointF(i12, 0.0f) : new PointF(0.0f, i12);
    }

    public void ensureLayoutStateExpose() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mLayoutState == null) {
            this.mLayoutState = new C4247c();
        }
        if (this.mOrientationHelper == null) {
            this.mOrientationHelper = AbstractC4256c.m17945b(this, getOrientation());
        }
        try {
            this.mEnsureLayoutStateMethod.invoke(this, this.emptyArgs);
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
        }
    }

    public int fill(RecyclerView.C2577s c2577s, C4247c c4247c, RecyclerView.C2581w c2581w, boolean z11) {
        int i11 = c4247c.f14436e;
        int i12 = c4247c.f14440i;
        if (i12 != Integer.MIN_VALUE) {
            if (i11 < 0) {
                c4247c.f14440i = i12 + i11;
            }
            recycleByLayoutStateExpose(c2577s, c4247c);
        }
        int i13 = c4247c.f14436e + c4247c.f14441j;
        while (i13 > 0 && c4247c.m17926a(c2581w)) {
            this.layoutChunkResultCache.m60743a();
            layoutChunk(c2577s, c2581w, c4247c, this.layoutChunkResultCache);
            C18894c c18894c = this.layoutChunkResultCache;
            if (!c18894c.f55147b) {
                c4247c.f14435d += c18894c.f55146a * c4247c.f14439h;
                if (!c18894c.f55148c || this.mLayoutState.f14444m != null || !c2581w.m12077f()) {
                    int i14 = c4247c.f14436e;
                    int i15 = this.layoutChunkResultCache.f55146a;
                    c4247c.f14436e = i14 - i15;
                    i13 -= i15;
                }
                int i16 = c4247c.f14440i;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + this.layoutChunkResultCache.f55146a;
                    c4247c.f14440i = i17;
                    int i18 = c4247c.f14436e;
                    if (i18 < 0) {
                        c4247c.f14440i = i17 + i18;
                    }
                    recycleByLayoutStateExpose(c2577s, c4247c);
                }
                if (z11 && this.layoutChunkResultCache.f55149d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i11 - c4247c.f14436e;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findFirstVisibleItemPosition() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ensureLayoutStateExpose();
        return super.findFirstVisibleItemPosition();
    }

    public View findHiddenView(int i11) {
        return this.mChildHelperWrapper.m17922b(i11, -1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastVisibleItemPosition() throws Exception {
        ensureLayoutStateExpose();
        try {
            return super.findLastVisibleItemPosition();
        } catch (Exception e11) {
            getItemCount();
            getChildCount();
            Objects.toString(getChildAt(getChildCount() - 1));
            this.mRecyclerView.getChildCount();
            Objects.toString(this.mRecyclerView.getChildAt(this.mRecyclerView.getChildCount() - 1));
            throw e11;
        }
    }

    public void hideView(View view) {
        this.mChildHelperWrapper.m17923c(view);
    }

    public boolean isEnableMarginOverLap() {
        return false;
    }

    public boolean isHidden(View view) {
        return this.mChildHelperWrapper.m17924d(view);
    }

    public void layoutChunk(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, C4247c c4247c, C18894c c18894c) {
        int paddingLeft;
        int i11;
        int i12;
        int iMo17949f;
        View viewM17927b = c4247c.m17927b(c2577s);
        if (viewM17927b == null) {
            c18894c.f55147b = true;
            return;
        }
        RecyclerView.C2571m c2571m = (RecyclerView.C2571m) viewM17927b.getLayoutParams();
        if (c4247c.f14444m == null) {
            if (this.mShouldReverseLayoutExpose == (c4247c.f14439h == -1)) {
                addView(viewM17927b);
            } else {
                addView(viewM17927b, 0);
            }
        } else {
            if (this.mShouldReverseLayoutExpose == (c4247c.f14439h == -1)) {
                addDisappearingView(viewM17927b);
            } else {
                addDisappearingView(viewM17927b, 0);
            }
        }
        measureChildWithMargins(viewM17927b, 0, 0);
        c18894c.f55146a = this.mOrientationHelper.mo17948e(viewM17927b);
        if (getOrientation() == 1) {
            if (isLayoutRTL()) {
                iMo17949f = getWidth() - getPaddingRight();
                paddingLeft = iMo17949f - this.mOrientationHelper.mo17949f(viewM17927b);
            } else {
                paddingLeft = getPaddingLeft();
                iMo17949f = this.mOrientationHelper.mo17949f(viewM17927b) + paddingLeft;
            }
            if (c4247c.f14439h == -1) {
                i11 = c4247c.f14435d;
                i12 = i11 - c18894c.f55146a;
            } else {
                i12 = c4247c.f14435d;
                i11 = c18894c.f55146a + i12;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iMo17949f2 = this.mOrientationHelper.mo17949f(viewM17927b) + paddingTop;
            if (c4247c.f14439h == -1) {
                int i13 = c4247c.f14435d;
                int i14 = i13 - c18894c.f55146a;
                iMo17949f = i13;
                i11 = iMo17949f2;
                paddingLeft = i14;
                i12 = paddingTop;
            } else {
                int i15 = c4247c.f14435d;
                int i16 = c18894c.f55146a + i15;
                paddingLeft = i15;
                i11 = iMo17949f2;
                i12 = paddingTop;
                iMo17949f = i16;
            }
        }
        layoutDecorated(viewM17927b, paddingLeft + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin, i12 + ((ViewGroup.MarginLayoutParams) c2571m).topMargin, iMo17949f - ((ViewGroup.MarginLayoutParams) c2571m).rightMargin, i11 - ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin);
        if (c2571m.m11987d() || c2571m.m11986c()) {
            c18894c.f55148c = true;
        }
        c18894c.f55149d = viewM17927b.isFocusable();
    }

    public void onAnchorReady(RecyclerView.C2581w c2581w, C4245a c4245a) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C2577s c2577s) {
        super.onDetachedFromWindow(recyclerView, c2577s);
        this.mRecyclerView = null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iConvertFocusDirectionToLayoutDirectionExpose;
        myResolveShouldLayoutReverse();
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirectionExpose = convertFocusDirectionToLayoutDirectionExpose(i11)) == Integer.MIN_VALUE) {
            return null;
        }
        View viewMyFindReferenceChildClosestToStart = iConvertFocusDirectionToLayoutDirectionExpose == -1 ? myFindReferenceChildClosestToStart(c2581w) : myFindReferenceChildClosestToEnd(c2581w);
        if (viewMyFindReferenceChildClosestToStart == null) {
            return null;
        }
        ensureLayoutStateExpose();
        updateLayoutStateExpose(iConvertFocusDirectionToLayoutDirectionExpose, (int) (this.mOrientationHelper.mo17955l() * MAX_SCROLL_FACTOR), false, c2581w);
        C4247c c4247c = this.mLayoutState;
        c4247c.f14440i = Integer.MIN_VALUE;
        c4247c.f14434c = false;
        c4247c.f14433b = false;
        fill(c2577s, c4247c, c2581w, true);
        View childClosestToStartExpose = iConvertFocusDirectionToLayoutDirectionExpose == -1 ? getChildClosestToStartExpose() : getChildClosestToEndExpose();
        if (childClosestToStartExpose == viewMyFindReferenceChildClosestToStart || !childClosestToStartExpose.isFocusable()) {
            return null;
        }
        return childClosestToStartExpose;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iFixLayoutEndGapExpose;
        int i16;
        View viewFindViewByPosition;
        int iMo17950g;
        int iMo17952i;
        Bundle bundle = this.mCurrentPendingSavedState;
        if (bundle != null && bundle.getInt("AnchorPosition") >= 0) {
            this.mCurrentPendingScrollPosition = this.mCurrentPendingSavedState.getInt("AnchorPosition");
        }
        ensureLayoutStateExpose();
        this.mLayoutState.f14434c = false;
        myResolveShouldLayoutReverse();
        this.mAnchorInfo.m17920d();
        this.mAnchorInfo.f14417c = this.mShouldReverseLayoutExpose ^ getStackFromEnd();
        updateAnchorInfoForLayoutExpose(c2581w, this.mAnchorInfo);
        int extraLayoutSpace = getExtraLayoutSpace(c2581w);
        if ((c2581w.m12075d() < this.mAnchorInfo.f14415a) == this.mShouldReverseLayoutExpose) {
            i11 = extraLayoutSpace;
            extraLayoutSpace = 0;
        } else {
            i11 = 0;
        }
        int iMo17954k = extraLayoutSpace + this.mOrientationHelper.mo17954k();
        int iMo17953j = i11 + this.mOrientationHelper.mo17953j();
        if (c2581w.m12077f() && (i16 = this.mCurrentPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i16)) != null) {
            if (this.mShouldReverseLayoutExpose) {
                iMo17952i = this.mOrientationHelper.mo17952i() - this.mOrientationHelper.mo17947d(viewFindViewByPosition);
                iMo17950g = this.mPendingScrollPositionOffset;
            } else {
                iMo17950g = this.mOrientationHelper.mo17950g(viewFindViewByPosition) - this.mOrientationHelper.mo17954k();
                iMo17952i = this.mPendingScrollPositionOffset;
            }
            int i17 = iMo17952i - iMo17950g;
            if (i17 > 0) {
                iMo17954k += i17;
            } else {
                iMo17953j -= i17;
            }
        }
        onAnchorReady(c2581w, this.mAnchorInfo);
        detachAndScrapAttachedViews(c2577s);
        this.mLayoutState.f14443l = c2581w.m12077f();
        this.mLayoutState.f14433b = true;
        C4245a c4245a = this.mAnchorInfo;
        if (c4245a.f14417c) {
            updateLayoutStateToFillStartExpose(c4245a);
            C4247c c4247c = this.mLayoutState;
            c4247c.f14441j = iMo17954k;
            fill(c2577s, c4247c, c2581w, false);
            C4247c c4247c2 = this.mLayoutState;
            i12 = c4247c2.f14435d;
            int i18 = c4247c2.f14436e;
            if (i18 > 0) {
                iMo17953j += i18;
            }
            updateLayoutStateToFillEndExpose(this.mAnchorInfo);
            C4247c c4247c3 = this.mLayoutState;
            c4247c3.f14441j = iMo17953j;
            c4247c3.f14437f += c4247c3.f14438g;
            fill(c2577s, c4247c3, c2581w, false);
            i13 = this.mLayoutState.f14435d;
        } else {
            updateLayoutStateToFillEndExpose(c4245a);
            C4247c c4247c4 = this.mLayoutState;
            c4247c4.f14441j = iMo17953j;
            fill(c2577s, c4247c4, c2581w, false);
            C4247c c4247c5 = this.mLayoutState;
            int i19 = c4247c5.f14435d;
            int i21 = c4247c5.f14436e;
            if (i21 > 0) {
                iMo17954k += i21;
            }
            updateLayoutStateToFillStartExpose(this.mAnchorInfo);
            C4247c c4247c6 = this.mLayoutState;
            c4247c6.f14441j = iMo17954k;
            c4247c6.f14437f += c4247c6.f14438g;
            fill(c2577s, c4247c6, c2581w, false);
            i12 = this.mLayoutState.f14435d;
            i13 = i19;
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayoutExpose ^ getStackFromEnd()) {
                int iFixLayoutEndGapExpose2 = fixLayoutEndGapExpose(i13, c2577s, c2581w, true);
                i14 = i12 + iFixLayoutEndGapExpose2;
                i15 = i13 + iFixLayoutEndGapExpose2;
                iFixLayoutEndGapExpose = fixLayoutStartGapExpose(i14, c2577s, c2581w, false);
            } else {
                int iFixLayoutStartGapExpose = fixLayoutStartGapExpose(i12, c2577s, c2581w, true);
                i14 = i12 + iFixLayoutStartGapExpose;
                i15 = i13 + iFixLayoutStartGapExpose;
                iFixLayoutEndGapExpose = fixLayoutEndGapExpose(i15, c2577s, c2581w, false);
            }
            i12 = i14 + iFixLayoutEndGapExpose;
            i13 = i15 + iFixLayoutEndGapExpose;
        }
        layoutForPredictiveAnimationsExpose(c2577s, c2581w, i12, i13);
        if (!c2581w.m12077f()) {
            this.mCurrentPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            this.mOrientationHelper.m17958o();
        }
        this.mLastStackFromEnd = getStackFromEnd();
        this.mCurrentPendingSavedState = null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            this.mCurrentPendingSavedState = (Bundle) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.mCurrentPendingSavedState != null) {
            return new Bundle(this.mCurrentPendingSavedState);
        }
        Bundle bundle = new Bundle();
        if (getChildCount() <= 0) {
            bundle.putInt("AnchorPosition", -1);
            return bundle;
        }
        boolean z11 = this.mLastStackFromEnd ^ this.mShouldReverseLayoutExpose;
        bundle.putBoolean("AnchorLayoutFromEnd", z11);
        if (z11) {
            View childClosestToEndExpose = getChildClosestToEndExpose();
            bundle.putInt("AnchorOffset", this.mOrientationHelper.mo17952i() - this.mOrientationHelper.mo17947d(childClosestToEndExpose));
            bundle.putInt("AnchorPosition", getPosition(childClosestToEndExpose));
            return bundle;
        }
        View childClosestToStartExpose = getChildClosestToStartExpose();
        bundle.putInt("AnchorPosition", getPosition(childClosestToStartExpose));
        bundle.putInt("AnchorOffset", this.mOrientationHelper.mo17950g(childClosestToStartExpose) - this.mOrientationHelper.mo17954k());
        return bundle;
    }

    public void recycleChildren(RecyclerView.C2577s c2577s, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        if (i12 <= i11) {
            while (i11 > i12) {
                removeAndRecycleViewAt(i11, c2577s);
                i11--;
            }
        } else {
            for (int i13 = i12 - 1; i13 >= i11; i13--) {
                removeAndRecycleViewAt(i13, c2577s);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (getOrientation() == 1) {
            return 0;
        }
        return scrollInternalBy(i11, c2577s, c2581w);
    }

    public int scrollInternalBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (getChildCount() == 0 || i11 == 0) {
            return 0;
        }
        this.mLayoutState.f14434c = true;
        ensureLayoutStateExpose();
        int i12 = i11 > 0 ? 1 : -1;
        int iAbs = Math.abs(i11);
        updateLayoutStateExpose(i12, iAbs, true, c2581w);
        C4247c c4247c = this.mLayoutState;
        int i13 = c4247c.f14440i;
        c4247c.f14433b = false;
        int iFill = i13 + fill(c2577s, c4247c, c2581w, false);
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i11 = i12 * iFill;
        }
        this.mOrientationHelper.mo17957n(-i11);
        return i11;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        this.mCurrentPendingScrollPosition = i11;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        Bundle bundle = this.mCurrentPendingSavedState;
        if (bundle != null) {
            bundle.putInt("AnchorPosition", -1);
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i11, int i12) {
        this.mCurrentPendingScrollPosition = i11;
        this.mPendingScrollPositionOffset = i12;
        Bundle bundle = this.mCurrentPendingSavedState;
        if (bundle != null) {
            bundle.putInt("AnchorPosition", -1);
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (getOrientation() == 0) {
            return 0;
        }
        return scrollInternalBy(i11, c2577s, c2581w);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setOrientation(int i11) {
        super.setOrientation(i11);
        this.mOrientationHelper = null;
    }

    public void setRecycleOffset(int i11) {
        this.recycleOffset = i11;
    }

    public void showView(View view) {
        this.mChildHelperWrapper.m17925e(view);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mCurrentPendingSavedState == null && this.mLastStackFromEnd == getStackFromEnd();
    }

    public void updateLayoutStateExpose(int i11, int i12, boolean z11, RecyclerView.C2581w c2581w) {
        int iMo17954k;
        this.mLayoutState.f14441j = getExtraLayoutSpace(c2581w);
        C4247c c4247c = this.mLayoutState;
        c4247c.f14439h = i11;
        if (i11 == 1) {
            c4247c.f14441j += this.mOrientationHelper.mo17953j();
            View childClosestToEndExpose = getChildClosestToEndExpose();
            C4247c c4247c2 = this.mLayoutState;
            c4247c2.f14438g = this.mShouldReverseLayoutExpose ? -1 : 1;
            int position = getPosition(childClosestToEndExpose);
            C4247c c4247c3 = this.mLayoutState;
            c4247c2.f14437f = position + c4247c3.f14438g;
            c4247c3.f14435d = this.mOrientationHelper.mo17947d(childClosestToEndExpose) + computeAlignOffset(childClosestToEndExpose, true, false);
            iMo17954k = this.mLayoutState.f14435d - this.mOrientationHelper.mo17952i();
        } else {
            View childClosestToStartExpose = getChildClosestToStartExpose();
            this.mLayoutState.f14441j += this.mOrientationHelper.mo17954k();
            C4247c c4247c4 = this.mLayoutState;
            c4247c4.f14438g = this.mShouldReverseLayoutExpose ? 1 : -1;
            int position2 = getPosition(childClosestToStartExpose);
            C4247c c4247c5 = this.mLayoutState;
            c4247c4.f14437f = position2 + c4247c5.f14438g;
            c4247c5.f14435d = this.mOrientationHelper.mo17950g(childClosestToStartExpose) + computeAlignOffset(childClosestToStartExpose, false, false);
            iMo17954k = (-this.mLayoutState.f14435d) + this.mOrientationHelper.mo17954k();
        }
        C4247c c4247c6 = this.mLayoutState;
        c4247c6.f14436e = i12;
        if (z11) {
            c4247c6.f14436e = i12 - iMo17954k;
        }
        c4247c6.f14440i = iMo17954k;
    }

    public ExposeLinearLayoutManagerEx(Context context, int i11, boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context, i11, z11);
        this.mShouldReverseLayoutExpose = false;
        this.mCurrentPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mCurrentPendingSavedState = null;
        this.emptyArgs = new Object[0];
        this.layoutChunkResultCache = new C18894c();
        this.mAnchorInfo = new C4245a();
        setOrientation(i11);
        setReverseLayout(z11);
        this.mChildHelperWrapper = new C4246b(this);
        try {
            Method declaredMethod = LinearLayoutManager.class.getDeclaredMethod("ensureLayoutState", null);
            this.mEnsureLayoutStateMethod = declaredMethod;
            declaredMethod.setAccessible(true);
            try {
                Method declaredMethod2 = RecyclerView.LayoutManager.class.getDeclaredMethod("setItemPrefetchEnabled", Boolean.TYPE);
                if (declaredMethod2 != null) {
                    declaredMethod2.invoke(this, Boolean.FALSE);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
            throw new RuntimeException(e11);
        }
    }

    private void updateLayoutStateToFillEndExpose(int i11, int i12) {
        this.mLayoutState.f14436e = this.mOrientationHelper.mo17952i() - i12;
        C4247c c4247c = this.mLayoutState;
        c4247c.f14438g = this.mShouldReverseLayoutExpose ? -1 : 1;
        c4247c.f14437f = i11;
        c4247c.f14439h = 1;
        c4247c.f14435d = i12;
        c4247c.f14440i = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStartExpose(int i11, int i12) {
        this.mLayoutState.f14436e = i12 - this.mOrientationHelper.mo17954k();
        C4247c c4247c = this.mLayoutState;
        c4247c.f14437f = i11;
        c4247c.f14438g = this.mShouldReverseLayoutExpose ? 1 : -1;
        c4247c.f14439h = -1;
        c4247c.f14435d = i12;
        c4247c.f14440i = Integer.MIN_VALUE;
    }

    public int computeAlignOffset(View view, boolean z11, boolean z12) {
        return 0;
    }
}
