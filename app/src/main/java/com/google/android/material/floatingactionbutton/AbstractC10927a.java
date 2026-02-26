package com.google.android.material.floatingactionbutton;

import a20.AbstractC0078i;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.util.AbstractC1614i;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.C10963u;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import e20.AbstractC14121b;
import f20.InterfaceC14406b;
import g20.AbstractC14700i;
import g20.InterfaceC14705n;
import java.util.ArrayList;
import java.util.Iterator;
import k10.AbstractC17635c;
import k10.AbstractC17640h;
import l10.AbstractC18834a;
import l10.AbstractC18835b;
import l10.AbstractC18839f;
import l10.C18838e;
import l10.C18840g;
import p613t2.AbstractC21672a;
import y10.C23105c;

/* renamed from: com.google.android.material.floatingactionbutton.a */
/* loaded from: classes5.dex */
public abstract class AbstractC10927a {

    /* renamed from: D */
    public static final TimeInterpolator f33509D = AbstractC18834a.f54915c;

    /* renamed from: E */
    public static final int f33510E = AbstractC17635c.f50843L;

    /* renamed from: F */
    public static final int f33511F = AbstractC17635c.f50853V;

    /* renamed from: G */
    public static final int f33512G = AbstractC17635c.f50844M;

    /* renamed from: H */
    public static final int f33513H = AbstractC17635c.f50851T;

    /* renamed from: I */
    public static final int[] f33514I = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: J */
    public static final int[] f33515J = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* renamed from: K */
    public static final int[] f33516K = {R.attr.state_focused, R.attr.state_enabled};

    /* renamed from: L */
    public static final int[] f33517L = {R.attr.state_hovered, R.attr.state_enabled};

    /* renamed from: M */
    public static final int[] f33518M = {R.attr.state_enabled};

    /* renamed from: N */
    public static final int[] f33519N = new int[0];

    /* renamed from: C */
    public ViewTreeObserver.OnPreDrawListener f33522C;

    /* renamed from: a */
    public C11020a f33523a;

    /* renamed from: b */
    public MaterialShapeDrawable f33524b;

    /* renamed from: c */
    public Drawable f33525c;

    /* renamed from: d */
    public C23105c f33526d;

    /* renamed from: e */
    public Drawable f33527e;

    /* renamed from: f */
    public boolean f33528f;

    /* renamed from: h */
    public float f33530h;

    /* renamed from: i */
    public float f33531i;

    /* renamed from: j */
    public float f33532j;

    /* renamed from: k */
    public int f33533k;

    /* renamed from: l */
    public final C10963u f33534l;

    /* renamed from: m */
    public Animator f33535m;

    /* renamed from: n */
    public C18840g f33536n;

    /* renamed from: o */
    public C18840g f33537o;

    /* renamed from: p */
    public float f33538p;

    /* renamed from: r */
    public int f33540r;

    /* renamed from: t */
    public ArrayList f33542t;

    /* renamed from: u */
    public ArrayList f33543u;

    /* renamed from: v */
    public ArrayList f33544v;

    /* renamed from: w */
    public final FloatingActionButton f33545w;

    /* renamed from: x */
    public final InterfaceC14406b f33546x;

    /* renamed from: g */
    public boolean f33529g = true;

    /* renamed from: q */
    public float f33539q = 1.0f;

    /* renamed from: s */
    public int f33541s = 0;

    /* renamed from: y */
    public final Rect f33547y = new Rect();

    /* renamed from: z */
    public final RectF f33548z = new RectF();

    /* renamed from: A */
    public final RectF f33520A = new RectF();

    /* renamed from: B */
    public final Matrix f33521B = new Matrix();

    /* renamed from: com.google.android.material.floatingactionbutton.a$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f33549a;

        /* renamed from: b */
        public final /* synthetic */ boolean f33550b;

        /* renamed from: c */
        public final /* synthetic */ k f33551c;

        public a(boolean z11, k kVar) {
            this.f33550b = z11;
            this.f33551c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f33549a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC10927a.this.f33541s = 0;
            AbstractC10927a.this.f33535m = null;
            if (this.f33549a) {
                return;
            }
            FloatingActionButton floatingActionButton = AbstractC10927a.this.f33545w;
            boolean z11 = this.f33550b;
            floatingActionButton.m38979b(z11 ? 8 : 4, z11);
            k kVar = this.f33551c;
            if (kVar != null) {
                kVar.mo38862b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC10927a.this.f33545w.m38979b(0, this.f33550b);
            AbstractC10927a.this.f33541s = 1;
            AbstractC10927a.this.f33535m = animator;
            this.f33549a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$b */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f33553a;

        /* renamed from: b */
        public final /* synthetic */ k f33554b;

        public b(boolean z11, k kVar) {
            this.f33553a = z11;
            this.f33554b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC10927a.this.f33541s = 0;
            AbstractC10927a.this.f33535m = null;
            k kVar = this.f33554b;
            if (kVar != null) {
                kVar.mo38861a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC10927a.this.f33545w.m38979b(0, this.f33553a);
            AbstractC10927a.this.f33541s = 2;
            AbstractC10927a.this.f33535m = animator;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$c */
    public class c extends AbstractC18839f {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f11, Matrix matrix, Matrix matrix2) {
            AbstractC10927a.this.f33539q = f11;
            return super.evaluate(f11, matrix, matrix2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ float f33557a;

        /* renamed from: b */
        public final /* synthetic */ float f33558b;

        /* renamed from: c */
        public final /* synthetic */ float f33559c;

        /* renamed from: d */
        public final /* synthetic */ float f33560d;

        /* renamed from: e */
        public final /* synthetic */ float f33561e;

        /* renamed from: f */
        public final /* synthetic */ float f33562f;

        /* renamed from: g */
        public final /* synthetic */ float f33563g;

        /* renamed from: h */
        public final /* synthetic */ Matrix f33564h;

        public d(float f11, float f12, float f13, float f14, float f15, float f16, float f17, Matrix matrix) {
            this.f33557a = f11;
            this.f33558b = f12;
            this.f33559c = f13;
            this.f33560d = f14;
            this.f33561e = f15;
            this.f33562f = f16;
            this.f33563g = f17;
            this.f33564h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AbstractC10927a.this.f33545w.setAlpha(AbstractC18834a.m60535b(this.f33557a, this.f33558b, 0.0f, 0.2f, fFloatValue));
            AbstractC10927a.this.f33545w.setScaleX(AbstractC18834a.m60534a(this.f33559c, this.f33560d, fFloatValue));
            AbstractC10927a.this.f33545w.setScaleY(AbstractC18834a.m60534a(this.f33561e, this.f33560d, fFloatValue));
            AbstractC10927a.this.f33539q = AbstractC18834a.m60534a(this.f33562f, this.f33563g, fFloatValue);
            AbstractC10927a.this.m38908h(AbstractC18834a.m60534a(this.f33562f, this.f33563g, fFloatValue), this.f33564h);
            AbstractC10927a.this.f33545w.setImageMatrix(this.f33564h);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$e */
    public class e implements TypeEvaluator {

        /* renamed from: a */
        public FloatEvaluator f33566a = new FloatEvaluator();

        public e() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f11, Float f12, Float f13) {
            float fFloatValue = this.f33566a.evaluate(f11, (Number) f12, (Number) f13).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$f */
    public class f implements ViewTreeObserver.OnPreDrawListener {
        public f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            AbstractC10927a.this.m38879H();
            return true;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$g */
    public class g extends m {
        public g() {
            super(AbstractC10927a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC10927a.m
        /* renamed from: a */
        public float mo38930a() {
            return 0.0f;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$h */
    public class h extends m {
        public h() {
            super(AbstractC10927a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC10927a.m
        /* renamed from: a */
        public float mo38930a() {
            AbstractC10927a abstractC10927a = AbstractC10927a.this;
            return abstractC10927a.f33530h + abstractC10927a.f33531i;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$i */
    public class i extends m {
        public i() {
            super(AbstractC10927a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC10927a.m
        /* renamed from: a */
        public float mo38930a() {
            AbstractC10927a abstractC10927a = AbstractC10927a.this;
            return abstractC10927a.f33530h + abstractC10927a.f33532j;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$j */
    public interface j {
        /* renamed from: a */
        void mo38866a();

        /* renamed from: b */
        void mo38867b();
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$k */
    public interface k {
        /* renamed from: a */
        void mo38861a();

        /* renamed from: b */
        void mo38862b();
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$l */
    public class l extends m {
        public l() {
            super(AbstractC10927a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC10927a.m
        /* renamed from: a */
        public float mo38930a() {
            return AbstractC10927a.this.f33530h;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.a$m */
    public abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public boolean f33573a;

        /* renamed from: b */
        public float f33574b;

        /* renamed from: c */
        public float f33575c;

        public m() {
        }

        /* renamed from: a */
        public abstract float mo38930a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC10927a.this.m38907g0((int) this.f33575c);
            this.f33573a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f33573a) {
                MaterialShapeDrawable materialShapeDrawable = AbstractC10927a.this.f33524b;
                this.f33574b = materialShapeDrawable == null ? 0.0f : materialShapeDrawable.getElevation();
                this.f33575c = mo38930a();
                this.f33573a = true;
            }
            AbstractC10927a abstractC10927a = AbstractC10927a.this;
            float f11 = this.f33574b;
            abstractC10927a.m38907g0((int) (f11 + ((this.f33575c - f11) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ m(AbstractC10927a abstractC10927a, a aVar) {
            this();
        }
    }

    public AbstractC10927a(FloatingActionButton floatingActionButton, InterfaceC14406b interfaceC14406b) {
        this.f33545w = floatingActionButton;
        this.f33546x = interfaceC14406b;
        C10963u c10963u = new C10963u();
        this.f33534l = c10963u;
        c10963u.m39218a(f33514I, m38912k(new i()));
        c10963u.m39218a(f33515J, m38912k(new h()));
        c10963u.m39218a(f33516K, m38912k(new h()));
        c10963u.m39218a(f33517L, m38912k(new h()));
        c10963u.m39218a(f33518M, m38912k(new l()));
        c10963u.m39218a(f33519N, m38912k(new g()));
        this.f33538p = floatingActionButton.getRotation();
    }

    /* renamed from: A */
    public abstract void mo38872A();

    /* renamed from: B */
    public void m38873B() {
        MaterialShapeDrawable materialShapeDrawable = this.f33524b;
        if (materialShapeDrawable != null) {
            AbstractC14700i.m51801f(this.f33545w, materialShapeDrawable);
        }
        if (mo38882K()) {
            this.f33545w.getViewTreeObserver().addOnPreDrawListener(m38918q());
        }
    }

    /* renamed from: C */
    public abstract void mo38874C();

    /* renamed from: D */
    public void m38875D() {
        ViewTreeObserver viewTreeObserver = this.f33545w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f33522C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f33522C = null;
        }
    }

    /* renamed from: E */
    public abstract void mo38876E(int[] iArr);

    /* renamed from: F */
    public abstract void mo38877F(float f11, float f12, float f13);

    /* renamed from: G */
    public void m38878G(Rect rect) {
        AbstractC1614i.m7169h(this.f33527e, "Didn't initialize content background");
        if (!mo38897Z()) {
            this.f33546x.mo38863a(this.f33527e);
        } else {
            this.f33546x.mo38863a(new InsetDrawable(this.f33527e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    /* renamed from: H */
    public void m38879H() {
        float rotation = this.f33545w.getRotation();
        if (this.f33538p != rotation) {
            this.f33538p = rotation;
            mo38901d0();
        }
    }

    /* renamed from: I */
    public void m38880I() {
        ArrayList arrayList = this.f33544v;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((j) it.next()).mo38867b();
            }
        }
    }

    /* renamed from: J */
    public void m38881J() {
        ArrayList arrayList = this.f33544v;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((j) it.next()).mo38866a();
            }
        }
    }

    /* renamed from: K */
    public abstract boolean mo38882K();

    /* renamed from: L */
    public void m38883L(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f33524b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintList(colorStateList);
        }
        C23105c c23105c = this.f33526d;
        if (c23105c != null) {
            c23105c.m73093c(colorStateList);
        }
    }

    /* renamed from: M */
    public void m38884M(PorterDuff.Mode mode) {
        MaterialShapeDrawable materialShapeDrawable = this.f33524b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintMode(mode);
        }
    }

    /* renamed from: N */
    public final void m38885N(float f11) {
        if (this.f33530h != f11) {
            this.f33530h = f11;
            mo38877F(f11, this.f33531i, this.f33532j);
        }
    }

    /* renamed from: O */
    public void m38886O(boolean z11) {
        this.f33528f = z11;
    }

    /* renamed from: P */
    public final void m38887P(C18840g c18840g) {
        this.f33537o = c18840g;
    }

    /* renamed from: Q */
    public final void m38888Q(float f11) {
        if (this.f33531i != f11) {
            this.f33531i = f11;
            mo38877F(this.f33530h, f11, this.f33532j);
        }
    }

    /* renamed from: R */
    public final void m38889R(float f11) {
        this.f33539q = f11;
        Matrix matrix = this.f33521B;
        m38908h(f11, matrix);
        this.f33545w.setImageMatrix(matrix);
    }

    /* renamed from: S */
    public final void m38890S(int i11) {
        if (this.f33540r != i11) {
            this.f33540r = i11;
            m38903e0();
        }
    }

    /* renamed from: T */
    public void m38891T(int i11) {
        this.f33533k = i11;
    }

    /* renamed from: U */
    public final void m38892U(float f11) {
        if (this.f33532j != f11) {
            this.f33532j = f11;
            mo38877F(this.f33530h, this.f33531i, f11);
        }
    }

    /* renamed from: V */
    public void mo38893V(ColorStateList colorStateList) {
        Drawable drawable = this.f33525c;
        if (drawable != null) {
            AbstractC21672a.m69444o(drawable, AbstractC14121b.m49897e(colorStateList));
        }
    }

    /* renamed from: W */
    public void m38894W(boolean z11) {
        this.f33529g = z11;
        m38905f0();
    }

    /* renamed from: X */
    public final void m38895X(C11020a c11020a) {
        this.f33523a = c11020a;
        MaterialShapeDrawable materialShapeDrawable = this.f33524b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(c11020a);
        }
        Object obj = this.f33525c;
        if (obj instanceof InterfaceC14705n) {
            ((InterfaceC14705n) obj).setShapeAppearanceModel(c11020a);
        }
        C23105c c23105c = this.f33526d;
        if (c23105c != null) {
            c23105c.m73096f(c11020a);
        }
    }

    /* renamed from: Y */
    public final void m38896Y(C18840g c18840g) {
        this.f33536n = c18840g;
    }

    /* renamed from: Z */
    public abstract boolean mo38897Z();

    /* renamed from: a0 */
    public final boolean m38898a0() {
        return ViewCompat.m7257d0(this.f33545w) && !this.f33545w.isInEditMode();
    }

    /* renamed from: b0 */
    public final boolean m38899b0() {
        return !this.f33528f || this.f33545w.getSizeDimension() >= this.f33533k;
    }

    /* renamed from: c0 */
    public void m38900c0(k kVar, boolean z11) {
        AnimatorSet animatorSetM38911j;
        AbstractC10927a abstractC10927a;
        if (m38927z()) {
            return;
        }
        Animator animator = this.f33535m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z12 = this.f33536n == null;
        if (!m38898a0()) {
            this.f33545w.m38979b(0, z11);
            this.f33545w.setAlpha(1.0f);
            this.f33545w.setScaleY(1.0f);
            this.f33545w.setScaleX(1.0f);
            m38889R(1.0f);
            if (kVar != null) {
                kVar.mo38861a();
                return;
            }
            return;
        }
        if (this.f33545w.getVisibility() != 0) {
            this.f33545w.setAlpha(0.0f);
            this.f33545w.setScaleY(z12 ? 0.4f : 0.0f);
            this.f33545w.setScaleX(z12 ? 0.4f : 0.0f);
            m38889R(z12 ? 0.4f : 0.0f);
        }
        C18840g c18840g = this.f33536n;
        if (c18840g != null) {
            animatorSetM38911j = m38910i(c18840g, 1.0f, 1.0f, 1.0f);
            abstractC10927a = this;
        } else {
            animatorSetM38911j = m38911j(1.0f, 1.0f, 1.0f, f33510E, f33511F);
            abstractC10927a = this;
        }
        animatorSetM38911j.addListener(new b(z11, kVar));
        ArrayList arrayList = abstractC10927a.f33542t;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM38911j.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetM38911j.start();
    }

    /* renamed from: d0 */
    public abstract void mo38901d0();

    /* renamed from: e */
    public void m38902e(Animator.AnimatorListener animatorListener) {
        if (this.f33543u == null) {
            this.f33543u = new ArrayList();
        }
        this.f33543u.add(animatorListener);
    }

    /* renamed from: e0 */
    public final void m38903e0() {
        m38889R(this.f33539q);
    }

    /* renamed from: f */
    public void m38904f(Animator.AnimatorListener animatorListener) {
        if (this.f33542t == null) {
            this.f33542t = new ArrayList();
        }
        this.f33542t.add(animatorListener);
    }

    /* renamed from: f0 */
    public final void m38905f0() {
        Rect rect = this.f33547y;
        mo38919r(rect);
        m38878G(rect);
        this.f33546x.mo38864b(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: g */
    public void m38906g(j jVar) {
        if (this.f33544v == null) {
            this.f33544v = new ArrayList();
        }
        this.f33544v.add(jVar);
    }

    /* renamed from: g0 */
    public void m38907g0(float f11) {
        MaterialShapeDrawable materialShapeDrawable = this.f33524b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setElevation(f11);
        }
    }

    /* renamed from: h */
    public final void m38908h(float f11, Matrix matrix) {
        matrix.reset();
        if (this.f33545w.getDrawable() == null || this.f33540r == 0) {
            return;
        }
        RectF rectF = this.f33548z;
        RectF rectF2 = this.f33520A;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i11 = this.f33540r;
        rectF2.set(0.0f, 0.0f, i11, i11);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i12 = this.f33540r;
        matrix.postScale(f11, f11, i12 / 2.0f, i12 / 2.0f);
    }

    /* renamed from: h0 */
    public final void m38909h0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    /* renamed from: i */
    public final AnimatorSet m38910i(C18840g c18840g, float f11, float f12, float f13) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f33545w, (Property<FloatingActionButton, Float>) View.ALPHA, f11);
        c18840g.m60551h("opacity").m60558a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f33545w, (Property<FloatingActionButton, Float>) View.SCALE_X, f12);
        c18840g.m60551h("scale").m60558a(objectAnimatorOfFloat2);
        m38909h0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f33545w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f12);
        c18840g.m60551h("scale").m60558a(objectAnimatorOfFloat3);
        m38909h0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        m38908h(f13, this.f33521B);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f33545w, new C18838e(), new c(), new Matrix(this.f33521B));
        c18840g.m60551h("iconScale").m60558a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AbstractC18835b.m60537a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: j */
    public final AnimatorSet m38911j(float f11, float f12, float f13, int i11, int i12) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.f33545w.getAlpha(), f11, this.f33545w.getScaleX(), f12, this.f33545w.getScaleY(), this.f33539q, f13, new Matrix(this.f33521B)));
        arrayList.add(valueAnimatorOfFloat);
        AbstractC18835b.m60537a(animatorSet, arrayList);
        animatorSet.setDuration(AbstractC0078i.m217f(this.f33545w.getContext(), i11, this.f33545w.getContext().getResources().getInteger(AbstractC17640h.f51115b)));
        animatorSet.setInterpolator(AbstractC0078i.m218g(this.f33545w.getContext(), i12, AbstractC18834a.f54914b));
        return animatorSet;
    }

    /* renamed from: k */
    public final ValueAnimator m38912k(m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f33509D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: l */
    public final Drawable m38913l() {
        return this.f33527e;
    }

    /* renamed from: m */
    public abstract float mo38914m();

    /* renamed from: n */
    public boolean m38915n() {
        return this.f33528f;
    }

    /* renamed from: o */
    public final C18840g m38916o() {
        return this.f33537o;
    }

    /* renamed from: p */
    public float m38917p() {
        return this.f33531i;
    }

    /* renamed from: q */
    public final ViewTreeObserver.OnPreDrawListener m38918q() {
        if (this.f33522C == null) {
            this.f33522C = new f();
        }
        return this.f33522C;
    }

    /* renamed from: r */
    public void mo38919r(Rect rect) {
        int iM38923v = m38923v();
        int iMax = Math.max(iM38923v, (int) Math.ceil(this.f33529g ? mo38914m() + this.f33532j : 0.0f));
        int iMax2 = Math.max(iM38923v, (int) Math.ceil(r1 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    /* renamed from: s */
    public float m38920s() {
        return this.f33532j;
    }

    /* renamed from: t */
    public final C11020a m38921t() {
        return this.f33523a;
    }

    /* renamed from: u */
    public final C18840g m38922u() {
        return this.f33536n;
    }

    /* renamed from: v */
    public int m38923v() {
        if (this.f33528f) {
            return Math.max((this.f33533k - this.f33545w.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    /* renamed from: w */
    public void m38924w(k kVar, boolean z11) {
        AbstractC10927a abstractC10927a;
        AnimatorSet animatorSetM38911j;
        if (m38926y()) {
            return;
        }
        Animator animator = this.f33535m;
        if (animator != null) {
            animator.cancel();
        }
        if (!m38898a0()) {
            this.f33545w.m38979b(z11 ? 8 : 4, z11);
            if (kVar != null) {
                kVar.mo38862b();
                return;
            }
            return;
        }
        C18840g c18840g = this.f33537o;
        if (c18840g != null) {
            animatorSetM38911j = m38910i(c18840g, 0.0f, 0.0f, 0.0f);
            abstractC10927a = this;
        } else {
            abstractC10927a = this;
            animatorSetM38911j = abstractC10927a.m38911j(0.0f, 0.4f, 0.4f, f33512G, f33513H);
        }
        animatorSetM38911j.addListener(new a(z11, kVar));
        ArrayList arrayList = abstractC10927a.f33543u;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM38911j.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetM38911j.start();
    }

    /* renamed from: x */
    public abstract void mo38925x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i11);

    /* renamed from: y */
    public boolean m38926y() {
        return this.f33545w.getVisibility() == 0 ? this.f33541s == 1 : this.f33541s != 2;
    }

    /* renamed from: z */
    public boolean m38927z() {
        return this.f33545w.getVisibility() != 0 ? this.f33541s == 2 : this.f33541s != 1;
    }
}
