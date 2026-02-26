package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.AbstractC10943d;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.C11020a;
import java.util.Iterator;
import java.util.List;
import k10.AbstractC17634b;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.C18840g;
import y10.AbstractC23104b;
import y10.C23103a;

/* loaded from: classes5.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.InterfaceC1499b {

    /* renamed from: L */
    public static final int f33443L = AbstractC17644l.f51212H;

    /* renamed from: M */
    public static final Property f33444M = new C10914f(Float.class, "width");

    /* renamed from: N */
    public static final Property f33445N = new C10915g(Float.class, "height");

    /* renamed from: O */
    public static final Property f33446O = new C10916h(Float.class, "paddingStart");

    /* renamed from: P */
    public static final Property f33447P = new C10917i(Float.class, "paddingEnd");

    /* renamed from: A */
    public final int f33448A;

    /* renamed from: B */
    public int f33449B;

    /* renamed from: C */
    public int f33450C;

    /* renamed from: D */
    public final CoordinatorLayout.AbstractC1500c f33451D;

    /* renamed from: E */
    public boolean f33452E;

    /* renamed from: F */
    public boolean f33453F;

    /* renamed from: G */
    public boolean f33454G;

    /* renamed from: H */
    public ColorStateList f33455H;

    /* renamed from: I */
    public int f33456I;

    /* renamed from: J */
    public int f33457J;

    /* renamed from: K */
    public final int f33458K;

    /* renamed from: u */
    public int f33459u;

    /* renamed from: v */
    public final C23103a f33460v;

    /* renamed from: w */
    public final InterfaceC10928b f33461w;

    /* renamed from: x */
    public final InterfaceC10928b f33462x;

    /* renamed from: y */
    public final InterfaceC10928b f33463y;

    /* renamed from: z */
    public final InterfaceC10928b f33464z;

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    public class C10909a implements InterfaceC10922n {
        public C10909a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: a */
        public ViewGroup.LayoutParams mo38816a() {
            return new ViewGroup.LayoutParams(mo38818r(), mo38817q());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: q */
        public int mo38817q() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: r */
        public int mo38818r() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    public class C10910b implements InterfaceC10922n {
        public C10910b() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: a */
        public ViewGroup.LayoutParams mo38816a() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f33450C;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f33449B;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: q */
        public int mo38817q() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: r */
        public int mo38818r() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.f33449B + ExtendedFloatingActionButton.this.f33450C;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    public class C10911c implements InterfaceC10922n {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10922n f33470a;

        public C10911c(InterfaceC10922n interfaceC10922n) {
            this.f33470a = interfaceC10922n;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: a */
        public ViewGroup.LayoutParams mo38816a() {
            return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.f33457J == 0 ? -2 : ExtendedFloatingActionButton.this.f33457J);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f33450C;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f33449B;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: q */
        public int mo38817q() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (ExtendedFloatingActionButton.this.f33457J != -1) {
                return (ExtendedFloatingActionButton.this.f33457J == 0 || ExtendedFloatingActionButton.this.f33457J == -2) ? this.f33470a.mo38817q() : ExtendedFloatingActionButton.this.f33457J;
            }
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f33470a.mo38817q();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.height != -2) {
                return (view.getHeight() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingTop() + view.getPaddingBottom());
            }
            return this.f33470a.mo38817q();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: r */
        public int mo38818r() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f33470a.mo38818r();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.width != -2) {
                return (view.getWidth() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingLeft() + view.getPaddingRight());
            }
            return this.f33470a.mo38818r();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    public class C10912d implements InterfaceC10922n {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC10922n f33472a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC10922n f33473b;

        public C10912d(InterfaceC10922n interfaceC10922n, InterfaceC10922n interfaceC10922n2) {
            this.f33472a = interfaceC10922n;
            this.f33473b = interfaceC10922n2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: a */
        public ViewGroup.LayoutParams mo38816a() {
            return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.f33456I == 0 ? -2 : ExtendedFloatingActionButton.this.f33456I, ExtendedFloatingActionButton.this.f33457J != 0 ? ExtendedFloatingActionButton.this.f33457J : -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f33450C;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f33449B;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: q */
        public int mo38817q() {
            return ExtendedFloatingActionButton.this.f33457J == -1 ? this.f33472a.mo38817q() : (ExtendedFloatingActionButton.this.f33457J == 0 || ExtendedFloatingActionButton.this.f33457J == -2) ? this.f33473b.mo38817q() : ExtendedFloatingActionButton.this.f33457J;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC10922n
        /* renamed from: r */
        public int mo38818r() {
            return ExtendedFloatingActionButton.this.f33456I == -1 ? this.f33472a.mo38818r() : (ExtendedFloatingActionButton.this.f33456I == 0 || ExtendedFloatingActionButton.this.f33456I == -2) ? this.f33473b.mo38818r() : ExtendedFloatingActionButton.this.f33456I;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e */
    public class C10913e extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f33475a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC10928b f33476b;

        public C10913e(InterfaceC10928b interfaceC10928b, AbstractC10920l abstractC10920l) {
            this.f33476b = interfaceC10928b;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f33475a = true;
            this.f33476b.mo38833e();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f33476b.mo38830g();
            if (this.f33475a) {
                return;
            }
            this.f33476b.mo38832j(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f33476b.onAnimationStart(animator);
            this.f33475a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f */
    public class C10914f extends Property {
        public C10914f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f11) {
            view.getLayoutParams().width = f11.intValue();
            view.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g */
    public class C10915g extends Property {
        public C10915g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f11) {
            view.getLayoutParams().height = f11.intValue();
            view.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h */
    public class C10916h extends Property {
        public C10916h(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(ViewCompat.m7221N(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f11) {
            ViewCompat.m7234T0(view, f11.intValue(), view.getPaddingTop(), ViewCompat.m7219M(view), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i */
    public class C10917i extends Property {
        public C10917i(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(ViewCompat.m7219M(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f11) {
            ViewCompat.m7234T0(view, ViewCompat.m7221N(view), view.getPaddingTop(), f11.intValue(), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j */
    public class C10918j extends AbstractC23104b {

        /* renamed from: g */
        public final InterfaceC10922n f33478g;

        /* renamed from: h */
        public final boolean f33479h;

        public C10918j(C23103a c23103a, InterfaceC10922n interfaceC10922n, boolean z11) {
            super(ExtendedFloatingActionButton.this, c23103a);
            this.f33478g = interfaceC10922n;
            this.f33479h = z11;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: a */
        public void mo38827a() {
            ExtendedFloatingActionButton.this.f33452E = this.f33479h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!this.f33479h) {
                ExtendedFloatingActionButton.this.f33456I = layoutParams.width;
                ExtendedFloatingActionButton.this.f33457J = layoutParams.height;
            }
            layoutParams.width = this.f33478g.mo38816a().width;
            layoutParams.height = this.f33478g.mo38816a().height;
            ViewCompat.m7234T0(ExtendedFloatingActionButton.this, this.f33478g.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f33478g.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: c */
        public boolean mo38828c() {
            return this.f33479h == ExtendedFloatingActionButton.this.f33452E || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: f */
        public int mo38829f() {
            return this.f33479h ? AbstractC17634b.f50825b : AbstractC17634b.f50824a;
        }

        @Override // y10.AbstractC23104b, com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: g */
        public void mo38830g() {
            super.mo38830g();
            ExtendedFloatingActionButton.this.f33453F = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f33478g.mo38816a().width;
            layoutParams.height = this.f33478g.mo38816a().height;
        }

        @Override // y10.AbstractC23104b, com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: h */
        public AnimatorSet mo38831h() {
            C18840g c18840gM73088m = m73088m();
            if (c18840gM73088m.m60552i("width")) {
                PropertyValuesHolder[] propertyValuesHolderArrM60550g = c18840gM73088m.m60550g("width");
                propertyValuesHolderArrM60550g[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f33478g.mo38818r());
                c18840gM73088m.m60554k("width", propertyValuesHolderArrM60550g);
            }
            if (c18840gM73088m.m60552i("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrM60550g2 = c18840gM73088m.m60550g("height");
                propertyValuesHolderArrM60550g2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f33478g.mo38817q());
                c18840gM73088m.m60554k("height", propertyValuesHolderArrM60550g2);
            }
            if (c18840gM73088m.m60552i("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrM60550g3 = c18840gM73088m.m60550g("paddingStart");
                propertyValuesHolderArrM60550g3[0].setFloatValues(ViewCompat.m7221N(ExtendedFloatingActionButton.this), this.f33478g.getPaddingStart());
                c18840gM73088m.m60554k("paddingStart", propertyValuesHolderArrM60550g3);
            }
            if (c18840gM73088m.m60552i("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrM60550g4 = c18840gM73088m.m60550g("paddingEnd");
                propertyValuesHolderArrM60550g4[0].setFloatValues(ViewCompat.m7219M(ExtendedFloatingActionButton.this), this.f33478g.getPaddingEnd());
                c18840gM73088m.m60554k("paddingEnd", propertyValuesHolderArrM60550g4);
            }
            if (c18840gM73088m.m60552i("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrM60550g5 = c18840gM73088m.m60550g("labelOpacity");
                boolean z11 = this.f33479h;
                propertyValuesHolderArrM60550g5[0].setFloatValues(z11 ? 0.0f : 1.0f, z11 ? 1.0f : 0.0f);
                c18840gM73088m.m60554k("labelOpacity", propertyValuesHolderArrM60550g5);
            }
            return super.m73087l(c18840gM73088m);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: j */
        public void mo38832j(AbstractC10920l abstractC10920l) {
        }

        @Override // y10.AbstractC23104b, com.google.android.material.floatingactionbutton.InterfaceC10928b
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.f33452E = this.f33479h;
            ExtendedFloatingActionButton.this.f33453F = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k */
    public class C10919k extends AbstractC23104b {

        /* renamed from: g */
        public boolean f33481g;

        public C10919k(C23103a c23103a) {
            super(ExtendedFloatingActionButton.this, c23103a);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: a */
        public void mo38827a() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: c */
        public boolean mo38828c() {
            return ExtendedFloatingActionButton.this.m38800x();
        }

        @Override // y10.AbstractC23104b, com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: e */
        public void mo38833e() {
            super.mo38833e();
            this.f33481g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: f */
        public int mo38829f() {
            return AbstractC17634b.f50826c;
        }

        @Override // y10.AbstractC23104b, com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: g */
        public void mo38830g() {
            super.mo38830g();
            ExtendedFloatingActionButton.this.f33459u = 0;
            if (this.f33481g) {
                return;
            }
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: j */
        public void mo38832j(AbstractC10920l abstractC10920l) {
        }

        @Override // y10.AbstractC23104b, com.google.android.material.floatingactionbutton.InterfaceC10928b
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f33481g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f33459u = 1;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$l */
    public static abstract class AbstractC10920l {
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$m */
    public class C10921m extends AbstractC23104b {
        public C10921m(C23103a c23103a) {
            super(ExtendedFloatingActionButton.this, c23103a);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: a */
        public void mo38827a() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: c */
        public boolean mo38828c() {
            return ExtendedFloatingActionButton.this.m38801y();
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: f */
        public int mo38829f() {
            return AbstractC17634b.f50827d;
        }

        @Override // y10.AbstractC23104b, com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: g */
        public void mo38830g() {
            super.mo38830g();
            ExtendedFloatingActionButton.this.f33459u = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
        /* renamed from: j */
        public void mo38832j(AbstractC10920l abstractC10920l) {
        }

        @Override // y10.AbstractC23104b, com.google.android.material.floatingactionbutton.InterfaceC10928b
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f33459u = 2;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$n */
    public interface InterfaceC10922n {
        /* renamed from: a */
        ViewGroup.LayoutParams mo38816a();

        int getPaddingEnd();

        int getPaddingStart();

        /* renamed from: q */
        int mo38817q();

        /* renamed from: r */
        int mo38818r();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33443L;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33459u = 0;
        C23103a c23103a = new C23103a();
        this.f33460v = c23103a;
        C10921m c10921m = new C10921m(c23103a);
        this.f33463y = c10921m;
        C10919k c10919k = new C10919k(c23103a);
        this.f33464z = c10919k;
        this.f33452E = true;
        this.f33453F = false;
        this.f33454G = false;
        Context context2 = getContext();
        this.f33451D = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51794n3, i11, i12, new int[0]);
        C18840g c18840gM60545c = C18840g.m60545c(context2, typedArrayM39242i, AbstractC17645m.f51864s3);
        C18840g c18840gM60545c2 = C18840g.m60545c(context2, typedArrayM39242i, AbstractC17645m.f51850r3);
        C18840g c18840gM60545c3 = C18840g.m60545c(context2, typedArrayM39242i, AbstractC17645m.f51822p3);
        C18840g c18840gM60545c4 = C18840g.m60545c(context2, typedArrayM39242i, AbstractC17645m.f51878t3);
        this.f33448A = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51808o3, -1);
        int i13 = typedArrayM39242i.getInt(AbstractC17645m.f51836q3, 1);
        this.f33458K = i13;
        this.f33449B = ViewCompat.m7221N(this);
        this.f33450C = ViewCompat.m7219M(this);
        C23103a c23103a2 = new C23103a();
        C10918j c10918j = new C10918j(c23103a2, m38805w(i13), true);
        this.f33462x = c10918j;
        C10918j c10918j2 = new C10918j(c23103a2, new C10909a(), false);
        this.f33461w = c10918j2;
        c10921m.mo38932d(c18840gM60545c);
        c10919k.mo38932d(c18840gM60545c2);
        c10918j.mo38932d(c18840gM60545c3);
        c10918j2.mo38932d(c18840gM60545c4);
        typedArrayM39242i.recycle();
        setShapeAppearanceModel(C11020a.m39499g(context2, attributeSet, i11, i12, C11020a.f34072m).m39541m());
        m38802A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public boolean m38800x() {
        return getVisibility() == 0 ? this.f33459u == 1 : this.f33459u != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m38801y() {
        return getVisibility() != 0 ? this.f33459u == 2 : this.f33459u != 1;
    }

    /* renamed from: A */
    public final void m38802A() {
        this.f33455H = getTextColors();
    }

    /* renamed from: B */
    public final boolean m38803B() {
        return (ViewCompat.m7257d0(this) || (!m38801y() && this.f33454G)) && !isInEditMode();
    }

    /* renamed from: C */
    public void m38804C(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC1499b
    @NonNull
    public CoordinatorLayout.AbstractC1500c getBehavior() {
        return this.f33451D;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    @VisibleForTesting
    public int getCollapsedSize() {
        int i11 = this.f33448A;
        return i11 < 0 ? (Math.min(ViewCompat.m7221N(this), ViewCompat.m7219M(this)) * 2) + getIconSize() : i11;
    }

    @Nullable
    public C18840g getExtendMotionSpec() {
        return this.f33462x.mo38931b();
    }

    @Nullable
    public C18840g getHideMotionSpec() {
        return this.f33464z.mo38931b();
    }

    @Nullable
    public C18840g getShowMotionSpec() {
        return this.f33463y.mo38931b();
    }

    @Nullable
    public C18840g getShrinkMotionSpec() {
        return this.f33461w.mo38931b();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f33452E && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f33452E = false;
            this.f33461w.mo38827a();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z11) {
        this.f33454G = z11;
    }

    public void setExtendMotionSpec(@Nullable C18840g c18840g) {
        this.f33462x.mo38932d(c18840g);
    }

    public void setExtendMotionSpecResource(@AnimatorRes int i11) {
        setExtendMotionSpec(C18840g.m60546d(getContext(), i11));
    }

    public void setExtended(boolean z11) {
        if (this.f33452E == z11) {
            return;
        }
        InterfaceC10928b interfaceC10928b = z11 ? this.f33462x : this.f33461w;
        if (interfaceC10928b.mo38828c()) {
            return;
        }
        interfaceC10928b.mo38827a();
    }

    public void setHideMotionSpec(@Nullable C18840g c18840g) {
        this.f33464z.mo38932d(c18840g);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i11) {
        setHideMotionSpec(C18840g.m60546d(getContext(), i11));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        super.setPadding(i11, i12, i13, i14);
        if (!this.f33452E || this.f33453F) {
            return;
        }
        this.f33449B = ViewCompat.m7221N(this);
        this.f33450C = ViewCompat.m7219M(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i11, int i12, int i13, int i14) {
        super.setPaddingRelative(i11, i12, i13, i14);
        if (!this.f33452E || this.f33453F) {
            return;
        }
        this.f33449B = i11;
        this.f33450C = i13;
    }

    public void setShowMotionSpec(@Nullable C18840g c18840g) {
        this.f33463y.mo38932d(c18840g);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i11) {
        setShowMotionSpec(C18840g.m60546d(getContext(), i11));
    }

    public void setShrinkMotionSpec(@Nullable C18840g c18840g) {
        this.f33461w.mo38932d(c18840g);
    }

    public void setShrinkMotionSpecResource(@AnimatorRes int i11) {
        setShrinkMotionSpec(C18840g.m60546d(getContext(), i11));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i11) {
        super.setTextColor(i11);
        m38802A();
    }

    /* renamed from: w */
    public final InterfaceC10922n m38805w(int i11) {
        C10910b c10910b = new C10910b();
        C10911c c10911c = new C10911c(c10910b);
        return i11 != 1 ? i11 != 2 ? new C10912d(c10911c, c10910b) : c10911c : c10910b;
    }

    /* renamed from: z */
    public final void m38806z(int i11, AbstractC10920l abstractC10920l) {
        InterfaceC10928b interfaceC10928b;
        if (i11 == 0) {
            interfaceC10928b = this.f33463y;
        } else if (i11 == 1) {
            interfaceC10928b = this.f33464z;
        } else if (i11 == 2) {
            interfaceC10928b = this.f33461w;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("Unknown strategy type: " + i11);
            }
            interfaceC10928b = this.f33462x;
        }
        if (interfaceC10928b.mo38828c()) {
            return;
        }
        if (!m38803B()) {
            interfaceC10928b.mo38827a();
            interfaceC10928b.mo38832j(abstractC10920l);
            return;
        }
        if (i11 == 2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                this.f33456I = layoutParams.width;
                this.f33457J = layoutParams.height;
            } else {
                this.f33456I = getWidth();
                this.f33457J = getHeight();
            }
        }
        measure(0, 0);
        AnimatorSet animatorSetMo38831h = interfaceC10928b.mo38831h();
        animatorSetMo38831h.addListener(new C10913e(interfaceC10928b, abstractC10920l));
        Iterator it = interfaceC10928b.mo38933i().iterator();
        while (it.hasNext()) {
            animatorSetMo38831h.addListener((Animator.AnimatorListener) it.next());
        }
        animatorSetMo38831h.start();
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC1500c {

        /* renamed from: a */
        public Rect f33465a;

        /* renamed from: b */
        public boolean f33466b;

        /* renamed from: c */
        public boolean f33467c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f33466b = false;
            this.f33467c = true;
        }

        /* renamed from: K */
        public static boolean m38807K(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C1502e) {
                return ((CoordinatorLayout.C1502e) layoutParams).m6560f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: I */
        public void m38808I(ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m38806z(this.f33467c ? 3 : 0, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public boolean mo6534f(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo6534f(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public boolean mo6540l(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m38814P(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!m38807K(view)) {
                return false;
            }
            m38815Q(view, extendedFloatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: M, reason: merged with bridge method [inline-methods] */
        public boolean mo6544p(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i11) {
            List listM6513r = coordinatorLayout.m6513r(extendedFloatingActionButton);
            int size = listM6513r.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) listM6513r.get(i12);
                if (!(view instanceof AppBarLayout)) {
                    if (m38807K(view) && m38815Q(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m38814P(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m6493I(extendedFloatingActionButton, i11);
            return true;
        }

        /* renamed from: N */
        public final boolean m38812N(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f33466b || this.f33467c) && ((CoordinatorLayout.C1502e) extendedFloatingActionButton.getLayoutParams()).m6559e() == view.getId();
        }

        /* renamed from: O */
        public void m38813O(ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m38806z(this.f33467c ? 2 : 1, null);
        }

        /* renamed from: P */
        public final boolean m38814P(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m38812N(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f33465a == null) {
                this.f33465a = new Rect();
            }
            Rect rect = this.f33465a;
            AbstractC10943d.m39105a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                m38813O(extendedFloatingActionButton);
                return true;
            }
            m38808I(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: Q */
        public final boolean m38815Q(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m38812N(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C1502e) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m38813O(extendedFloatingActionButton);
                return true;
            }
            m38808I(extendedFloatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: k */
        public void mo6539k(CoordinatorLayout.C1502e c1502e) {
            if (c1502e.f5925h == 0) {
                c1502e.f5925h = 80;
            }
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51892u3);
            this.f33466b = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51906v3, false);
            this.f33467c = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51920w3, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m38802A();
    }
}
