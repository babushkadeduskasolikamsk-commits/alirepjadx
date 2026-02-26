package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import p239g4.AbstractC14719c;
import p239g4.AbstractC14720d;
import p239g4.AbstractC14721e;
import p239g4.AbstractC14726j;
import p239g4.AbstractC14731o;
import p239g4.AbstractC14734r;
import p239g4.C14723g;
import p239g4.C14727k;

/* renamed from: androidx.transition.a */
/* loaded from: classes.dex */
public class C2831a extends Transition {

    /* renamed from: M */
    public static final String[] f10199M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: N */
    public static final Property f10200N = new b(PointF.class, "boundsOrigin");

    /* renamed from: O */
    public static final Property f10201O = new c(PointF.class, "topLeft");

    /* renamed from: P */
    public static final Property f10202P = new d(PointF.class, "bottomRight");

    /* renamed from: Q */
    public static final Property f10203Q = new e(PointF.class, "bottomRight");

    /* renamed from: R */
    public static final Property f10204R = new f(PointF.class, "topLeft");

    /* renamed from: S */
    public static final Property f10205S = new g(PointF.class, "position");

    /* renamed from: V */
    public static C14723g f10206V = new C14723g();

    /* renamed from: J */
    public int[] f10207J = new int[2];

    /* renamed from: K */
    public boolean f10208K = false;

    /* renamed from: L */
    public boolean f10209L = false;

    /* renamed from: androidx.transition.a$a */
    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ ViewGroup f10210a;

        /* renamed from: b */
        public final /* synthetic */ BitmapDrawable f10211b;

        /* renamed from: c */
        public final /* synthetic */ View f10212c;

        /* renamed from: d */
        public final /* synthetic */ float f10213d;

        public a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f11) {
            this.f10210a = viewGroup;
            this.f10211b = bitmapDrawable;
            this.f10212c = view;
            this.f10213d = f11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC14734r.m51851b(this.f10210a).mo51844b(this.f10211b);
            AbstractC14734r.m51856g(this.f10212c, this.f10213d);
        }
    }

    /* renamed from: androidx.transition.a$b */
    public static class b extends Property {

        /* renamed from: a */
        public Rect f10215a;

        public b(Class cls, String str) {
            super(cls, str);
            this.f10215a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f10215a);
            Rect rect = this.f10215a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f10215a);
            this.f10215a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f10215a);
        }
    }

    /* renamed from: androidx.transition.a$c */
    public static class c extends Property {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            kVar.m13356c(pointF);
        }
    }

    /* renamed from: androidx.transition.a$d */
    public static class d extends Property {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            kVar.m13354a(pointF);
        }
    }

    /* renamed from: androidx.transition.a$e */
    public static class e extends Property {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            AbstractC14734r.m51855f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* renamed from: androidx.transition.a$f */
    public static class f extends Property {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            AbstractC14734r.m51855f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: androidx.transition.a$g */
    public static class g extends Property {
        public g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            AbstractC14734r.m51855f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* renamed from: androidx.transition.a$h */
    /* loaded from: classes3.dex */
    public class h extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ k f10216a;
        private k mViewBounds;

        public h(k kVar) {
            this.f10216a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* renamed from: androidx.transition.a$i */
    /* loaded from: classes3.dex */
    public class i extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f10218a;

        /* renamed from: b */
        public final /* synthetic */ View f10219b;

        /* renamed from: c */
        public final /* synthetic */ Rect f10220c;

        /* renamed from: d */
        public final /* synthetic */ int f10221d;

        /* renamed from: e */
        public final /* synthetic */ int f10222e;

        /* renamed from: f */
        public final /* synthetic */ int f10223f;

        /* renamed from: g */
        public final /* synthetic */ int f10224g;

        public i(View view, Rect rect, int i11, int i12, int i13, int i14) {
            this.f10219b = view;
            this.f10220c = rect;
            this.f10221d = i11;
            this.f10222e = i12;
            this.f10223f = i13;
            this.f10224g = i14;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f10218a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (this.f10218a) {
                return;
            }
            ViewCompat.m7212I0(this.f10219b, this.f10220c);
            AbstractC14734r.m51855f(this.f10219b, this.f10221d, this.f10222e, this.f10223f, this.f10224g);
        }
    }

    /* renamed from: androidx.transition.a$j */
    /* loaded from: classes3.dex */
    public class j extends AbstractC2834d {

        /* renamed from: a */
        public boolean f10226a = false;

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f10227b;

        public j(ViewGroup viewGroup) {
            this.f10227b = viewGroup;
        }

        @Override // androidx.transition.AbstractC2834d, androidx.transition.Transition.InterfaceC2827f
        /* renamed from: a */
        public void mo13326a(Transition transition) {
            AbstractC14731o.m51849c(this.f10227b, true);
        }

        @Override // androidx.transition.AbstractC2834d, androidx.transition.Transition.InterfaceC2827f
        /* renamed from: c */
        public void mo13328c(Transition transition) {
            AbstractC14731o.m51849c(this.f10227b, false);
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) {
            if (!this.f10226a) {
                AbstractC14731o.m51849c(this.f10227b, false);
            }
            transition.mo13292T(this);
        }

        @Override // androidx.transition.AbstractC2834d, androidx.transition.Transition.InterfaceC2827f
        /* renamed from: e */
        public void mo13330e(Transition transition) {
            AbstractC14731o.m51849c(this.f10227b, false);
            this.f10226a = true;
        }
    }

    /* renamed from: androidx.transition.a$k */
    /* loaded from: classes3.dex */
    public static class k {

        /* renamed from: a */
        public int f10229a;

        /* renamed from: b */
        public int f10230b;

        /* renamed from: c */
        public int f10231c;

        /* renamed from: d */
        public int f10232d;

        /* renamed from: e */
        public View f10233e;

        /* renamed from: f */
        public int f10234f;

        /* renamed from: g */
        public int f10235g;

        public k(View view) {
            this.f10233e = view;
        }

        /* renamed from: a */
        public void m13354a(PointF pointF) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.f10231c = Math.round(pointF.x);
            this.f10232d = Math.round(pointF.y);
            int i11 = this.f10235g + 1;
            this.f10235g = i11;
            if (this.f10234f == i11) {
                m13355b();
            }
        }

        /* renamed from: b */
        public final void m13355b() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            AbstractC14734r.m51855f(this.f10233e, this.f10229a, this.f10230b, this.f10231c, this.f10232d);
            this.f10234f = 0;
            this.f10235g = 0;
        }

        /* renamed from: c */
        public void m13356c(PointF pointF) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.f10229a = Math.round(pointF.x);
            this.f10230b = Math.round(pointF.y);
            int i11 = this.f10234f + 1;
            this.f10234f = i11;
            if (i11 == this.f10235g) {
                m13355b();
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: H */
    public String[] mo13281H() {
        return f10199M;
    }

    @Override // androidx.transition.Transition
    /* renamed from: h */
    public void mo13309h(C14727k c14727k) {
        m13340h0(c14727k);
    }

    /* renamed from: h0 */
    public final void m13340h0(C14727k c14727k) {
        View view = c14727k.f43593b;
        if (!ViewCompat.m7257d0(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c14727k.f43592a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c14727k.f43592a.put("android:changeBounds:parent", c14727k.f43593b.getParent());
        if (this.f10209L) {
            c14727k.f43593b.getLocationInWindow(this.f10207J);
            c14727k.f43592a.put("android:changeBounds:windowX", Integer.valueOf(this.f10207J[0]));
            c14727k.f43592a.put("android:changeBounds:windowY", Integer.valueOf(this.f10207J[1]));
        }
        if (this.f10208K) {
            c14727k.f43592a.put("android:changeBounds:clip", ViewCompat.m7303z(view));
        }
    }

    /* renamed from: i0 */
    public final boolean m13341i0(View view, View view2) {
        if (!this.f10209L) {
            return true;
        }
        C14727k c14727kM13322x = m13322x(view, true);
        return c14727kM13322x == null ? view == view2 : view2 == c14727kM13322x.f43593b;
    }

    @Override // androidx.transition.Transition
    /* renamed from: m */
    public void mo13312m(C14727k c14727k) {
        m13340h0(c14727k);
    }

    @Override // androidx.transition.Transition
    /* renamed from: q */
    public Animator mo13316q(ViewGroup viewGroup, C14727k c14727k, C14727k c14727k2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Animator animator;
        int i11;
        int i12;
        Rect rect;
        View view;
        ObjectAnimator objectAnimator;
        Animator animatorM51842c;
        if (c14727k == null || c14727k2 == null) {
            return null;
        }
        Map map = c14727k.f43592a;
        Map map2 = c14727k2.f43592a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = c14727k2.f43593b;
        if (m13341i0(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) c14727k.f43592a.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) c14727k2.f43592a.get("android:changeBounds:bounds");
            int i13 = rect2.left;
            int i14 = rect3.left;
            int i15 = rect2.top;
            int i16 = rect3.top;
            int i17 = rect2.right;
            int i18 = rect3.right;
            int i19 = rect2.bottom;
            int i21 = rect3.bottom;
            int i22 = i17 - i13;
            animator = null;
            int i23 = i19 - i15;
            int i24 = i18 - i14;
            int i25 = i21 - i16;
            Rect rect4 = (Rect) c14727k.f43592a.get("android:changeBounds:clip");
            Rect rect5 = (Rect) c14727k2.f43592a.get("android:changeBounds:clip");
            if ((i22 == 0 || i23 == 0) && (i24 == 0 || i25 == 0)) {
                i11 = 0;
            } else {
                i11 = (i13 == i14 && i15 == i16) ? 0 : 1;
                if (i17 != i18 || i19 != i21) {
                    i11++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i11++;
            }
            if (i11 > 0) {
                if (this.f10208K) {
                    AbstractC14734r.m51855f(view2, i13, i15, Math.max(i22, i24) + i13, Math.max(i23, i25) + i15);
                    ObjectAnimator objectAnimatorM51835a = (i13 == i14 && i15 == i16) ? null : AbstractC14719c.m51835a(view2, f10205S, m13324z().mo13325a(i13, i15, i14, i16));
                    if (rect4 == null) {
                        i12 = 0;
                        rect = new Rect(0, 0, i22, i23);
                    } else {
                        i12 = 0;
                        rect = rect4;
                    }
                    Rect rect6 = rect5 == null ? new Rect(i12, i12, i24, i25) : rect5;
                    if (rect.equals(rect6)) {
                        view = view2;
                        objectAnimator = null;
                    } else {
                        ViewCompat.m7212I0(view2, rect);
                        C14723g c14723g = f10206V;
                        Object[] objArr = new Object[2];
                        objArr[i12] = rect;
                        objArr[1] = rect6;
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view2, "clipBounds", c14723g, objArr);
                        view = view2;
                        objectAnimatorOfObject.addListener(new i(view2, rect5, i14, i16, i18, i21));
                        objectAnimator = objectAnimatorOfObject;
                    }
                    animatorM51842c = AbstractC14726j.m51842c(objectAnimatorM51835a, objectAnimator);
                } else {
                    AbstractC14734r.m51855f(view2, i13, i15, i17, i19);
                    if (i11 != 2) {
                        animatorM51842c = (i13 == i14 && i15 == i16) ? AbstractC14719c.m51835a(view2, f10203Q, m13324z().mo13325a(i17, i19, i18, i21)) : AbstractC14719c.m51835a(view2, f10204R, m13324z().mo13325a(i13, i15, i14, i16));
                    } else if (i22 == i24 && i23 == i25) {
                        animatorM51842c = AbstractC14719c.m51835a(view2, f10205S, m13324z().mo13325a(i13, i15, i14, i16));
                    } else {
                        k kVar = new k(view2);
                        ObjectAnimator objectAnimatorM51835a2 = AbstractC14719c.m51835a(kVar, f10201O, m13324z().mo13325a(i13, i15, i14, i16));
                        ObjectAnimator objectAnimatorM51835a3 = AbstractC14719c.m51835a(kVar, f10202P, m13324z().mo13325a(i17, i19, i18, i21));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorM51835a2, objectAnimatorM51835a3);
                        animatorSet.addListener(new h(kVar));
                        animatorM51842c = animatorSet;
                    }
                    view = view2;
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    AbstractC14731o.m51849c(viewGroup4, true);
                    mo13299a(new j(viewGroup4));
                }
                return animatorM51842c;
            }
        } else {
            animator = null;
            int iIntValue = ((Integer) c14727k.f43592a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) c14727k.f43592a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) c14727k2.f43592a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) c14727k2.f43592a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue != iIntValue3 || iIntValue2 != iIntValue4) {
                viewGroup.getLocationInWindow(this.f10207J);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCreateBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                float fM51852c = AbstractC14734r.m51852c(view2);
                AbstractC14734r.m51856g(view2, 0.0f);
                AbstractC14734r.m51851b(viewGroup).mo51843a(bitmapDrawable);
                AbstractC14720d abstractC14720dM13324z = m13324z();
                int[] iArr = this.f10207J;
                int i26 = iArr[0];
                int i27 = iArr[1];
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, AbstractC14721e.m51836a(f10200N, abstractC14720dM13324z.mo13325a(iIntValue - i26, iIntValue2 - i27, iIntValue3 - i26, iIntValue4 - i27)));
                objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fM51852c));
                return objectAnimatorOfPropertyValuesHolder;
            }
        }
        return animator;
    }
}
