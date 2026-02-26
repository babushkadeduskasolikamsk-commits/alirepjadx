package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.v4.media.AbstractC0272a;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0663o0;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10967y;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import d20.AbstractC13952c;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17643k;
import k10.AbstractC17645m;
import p007a3.AbstractC0081b;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;

/* renamed from: com.google.android.material.textfield.r */
/* loaded from: classes5.dex */
public class C11094r extends LinearLayout {

    /* renamed from: a */
    public final TextInputLayout f34588a;

    /* renamed from: b */
    public final FrameLayout f34589b;

    /* renamed from: c */
    public final CheckableImageButton f34590c;

    /* renamed from: d */
    public ColorStateList f34591d;

    /* renamed from: e */
    public PorterDuff.Mode f34592e;

    /* renamed from: f */
    public View.OnLongClickListener f34593f;

    /* renamed from: g */
    public final CheckableImageButton f34594g;

    /* renamed from: h */
    public final d f34595h;

    /* renamed from: i */
    public int f34596i;

    /* renamed from: j */
    public final LinkedHashSet f34597j;

    /* renamed from: k */
    public ColorStateList f34598k;

    /* renamed from: l */
    public PorterDuff.Mode f34599l;

    /* renamed from: m */
    public int f34600m;

    /* renamed from: n */
    public ImageView.ScaleType f34601n;

    /* renamed from: o */
    public View.OnLongClickListener f34602o;

    /* renamed from: p */
    public CharSequence f34603p;

    /* renamed from: q */
    public final TextView f34604q;

    /* renamed from: r */
    public boolean f34605r;

    /* renamed from: s */
    public EditText f34606s;

    /* renamed from: t */
    public final AccessibilityManager f34607t;

    /* renamed from: u */
    public AbstractC0081b.b f34608u;

    /* renamed from: v */
    public final TextWatcher f34609v;

    /* renamed from: w */
    public final TextInputLayout.InterfaceC11075f f34610w;

    /* renamed from: com.google.android.material.textfield.r$a */
    public class a extends AbstractC10967y {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C11094r.this.m40185m().mo40091a(editable);
        }

        @Override // com.google.android.material.internal.AbstractC10967y, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            C11094r.this.m40185m().mo40215b(charSequence, i11, i12, i13);
        }
    }

    /* renamed from: com.google.android.material.textfield.r$b */
    public class b implements TextInputLayout.InterfaceC11075f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC11075f
        /* renamed from: a */
        public void mo40080a(TextInputLayout textInputLayout) {
            if (C11094r.this.f34606s == textInputLayout.getEditText()) {
                return;
            }
            if (C11094r.this.f34606s != null) {
                C11094r.this.f34606s.removeTextChangedListener(C11094r.this.f34609v);
                if (C11094r.this.f34606s.getOnFocusChangeListener() == C11094r.this.m40185m().mo40094e()) {
                    C11094r.this.f34606s.setOnFocusChangeListener(null);
                }
            }
            C11094r.this.f34606s = textInputLayout.getEditText();
            if (C11094r.this.f34606s != null) {
                C11094r.this.f34606s.addTextChangedListener(C11094r.this.f34609v);
            }
            C11094r.this.m40185m().mo40097n(C11094r.this.f34606s);
            C11094r c11094r = C11094r.this;
            c11094r.m40176h0(c11094r.m40185m());
        }
    }

    /* renamed from: com.google.android.material.textfield.r$c */
    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C11094r.this.m40173g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C11094r.this.m40153M();
        }
    }

    /* renamed from: com.google.android.material.textfield.r$d */
    public static class d {

        /* renamed from: a */
        public final SparseArray f34614a = new SparseArray();

        /* renamed from: b */
        public final C11094r f34615b;

        /* renamed from: c */
        public final int f34616c;

        /* renamed from: d */
        public final int f34617d;

        public d(C11094r c11094r, C0663o0 c0663o0) {
            this.f34615b = c11094r;
            this.f34616c = c0663o0.m2360n(AbstractC17645m.f51360Hb, 0);
            this.f34617d = c0663o0.m2360n(AbstractC17645m.f51691fc, 0);
        }

        /* renamed from: b */
        public final AbstractC11095s m40213b(int i11) {
            if (i11 == -1) {
                return new C11083g(this.f34615b);
            }
            if (i11 == 0) {
                return new C11098v(this.f34615b);
            }
            if (i11 == 1) {
                return new C11100x(this.f34615b, this.f34617d);
            }
            if (i11 == 2) {
                return new C11082f(this.f34615b);
            }
            if (i11 == 3) {
                return new C11092p(this.f34615b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i11);
        }

        /* renamed from: c */
        public AbstractC11095s m40214c(int i11) {
            AbstractC11095s abstractC11095s = (AbstractC11095s) this.f34614a.get(i11);
            if (abstractC11095s != null) {
                return abstractC11095s;
            }
            AbstractC11095s abstractC11095sM40213b = m40213b(i11);
            this.f34614a.append(i11, abstractC11095sM40213b);
            return abstractC11095sM40213b;
        }
    }

    public C11094r(TextInputLayout textInputLayout, C0663o0 c0663o0) {
        super(textInputLayout.getContext());
        this.f34596i = 0;
        this.f34597j = new LinkedHashSet();
        this.f34609v = new a();
        b bVar = new b();
        this.f34610w = bVar;
        this.f34607t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f34588a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f34589b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM40177i = m40177i(this, layoutInflaterFrom, AbstractC17639g.f51092n0);
        this.f34590c = checkableImageButtonM40177i;
        CheckableImageButton checkableImageButtonM40177i2 = m40177i(frameLayout, layoutInflaterFrom, AbstractC17639g.f51090m0);
        this.f34594g = checkableImageButtonM40177i2;
        this.f34595h = new d(this, c0663o0);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f34604q = appCompatTextView;
        m40143C(c0663o0);
        m40142B(c0663o0);
        m40144D(c0663o0);
        frameLayout.addView(checkableImageButtonM40177i2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonM40177i);
        textInputLayout.m40042i(bVar);
        addOnAttachStateChangeListener(new c());
    }

    /* renamed from: A */
    public boolean m40141A() {
        return this.f34596i != 0;
    }

    /* renamed from: B */
    public final void m40142B(C0663o0 c0663o0) {
        if (!c0663o0.m2365s(AbstractC17645m.f51705gc)) {
            if (c0663o0.m2365s(AbstractC17645m.f51416Lb)) {
                this.f34598k = AbstractC13952c.m49398b(getContext(), c0663o0, AbstractC17645m.f51416Lb);
            }
            if (c0663o0.m2365s(AbstractC17645m.f51430Mb)) {
                this.f34599l = AbstractC10946e0.m39129p(c0663o0.m2357k(AbstractC17645m.f51430Mb, -1), null);
            }
        }
        if (c0663o0.m2365s(AbstractC17645m.f51388Jb)) {
            m40161U(c0663o0.m2357k(AbstractC17645m.f51388Jb, 0));
            if (c0663o0.m2365s(AbstractC17645m.f51346Gb)) {
                m40157Q(c0663o0.m2362p(AbstractC17645m.f51346Gb));
            }
            m40155O(c0663o0.m2347a(AbstractC17645m.f51332Fb, true));
        } else if (c0663o0.m2365s(AbstractC17645m.f51705gc)) {
            if (c0663o0.m2365s(AbstractC17645m.f51719hc)) {
                this.f34598k = AbstractC13952c.m49398b(getContext(), c0663o0, AbstractC17645m.f51719hc);
            }
            if (c0663o0.m2365s(AbstractC17645m.f51733ic)) {
                this.f34599l = AbstractC10946e0.m39129p(c0663o0.m2357k(AbstractC17645m.f51733ic, -1), null);
            }
            m40161U(c0663o0.m2347a(AbstractC17645m.f51705gc, false) ? 1 : 0);
            m40157Q(c0663o0.m2362p(AbstractC17645m.f51677ec));
        }
        m40160T(c0663o0.m2352f(AbstractC17645m.f51374Ib, getResources().getDimensionPixelSize(AbstractC17637e.f50932F0)));
        if (c0663o0.m2365s(AbstractC17645m.f51402Kb)) {
            m40164X(AbstractC11096t.m40218b(c0663o0.m2357k(AbstractC17645m.f51402Kb, -1)));
        }
    }

    /* renamed from: C */
    public final void m40143C(C0663o0 c0663o0) {
        if (c0663o0.m2365s(AbstractC17645m.f51500Rb)) {
            this.f34591d = AbstractC13952c.m49398b(getContext(), c0663o0, AbstractC17645m.f51500Rb);
        }
        if (c0663o0.m2365s(AbstractC17645m.f51514Sb)) {
            this.f34592e = AbstractC10946e0.m39129p(c0663o0.m2357k(AbstractC17645m.f51514Sb, -1), null);
        }
        if (c0663o0.m2365s(AbstractC17645m.f51486Qb)) {
            m40169c0(c0663o0.m2353g(AbstractC17645m.f51486Qb));
        }
        this.f34590c.setContentDescription(getResources().getText(AbstractC17643k.f51187i));
        ViewCompat.m7220M0(this.f34590c, 2);
        this.f34590c.setClickable(false);
        this.f34590c.setPressable(false);
        this.f34590c.setFocusable(false);
    }

    /* renamed from: D */
    public final void m40144D(C0663o0 c0663o0) {
        this.f34604q.setVisibility(8);
        this.f34604q.setId(AbstractC17639g.f51104t0);
        this.f34604q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        ViewCompat.m7200C0(this.f34604q, 1);
        m40194q0(c0663o0.m2360n(AbstractC17645m.f51943xc, 0));
        if (c0663o0.m2365s(AbstractC17645m.f51957yc)) {
            m40196r0(c0663o0.m2349c(AbstractC17645m.f51957yc));
        }
        m40192p0(c0663o0.m2362p(AbstractC17645m.f51929wc));
    }

    /* renamed from: E */
    public boolean m40145E() {
        return m40141A() && this.f34594g.isChecked();
    }

    /* renamed from: F */
    public boolean m40146F() {
        return this.f34589b.getVisibility() == 0 && this.f34594g.getVisibility() == 0;
    }

    /* renamed from: G */
    public boolean m40147G() {
        return this.f34590c.getVisibility() == 0;
    }

    /* renamed from: H */
    public void m40148H(boolean z11) {
        this.f34605r = z11;
        m40210y0();
    }

    /* renamed from: I */
    public void m40149I() {
        m40206w0();
        m40151K();
        m40150J();
        if (m40185m().mo40133t()) {
            m40202u0(this.f34588a.m40035b0());
        }
    }

    /* renamed from: J */
    public void m40150J() {
        AbstractC11096t.m40220d(this.f34588a, this.f34594g, this.f34598k);
    }

    /* renamed from: K */
    public void m40151K() {
        AbstractC11096t.m40220d(this.f34588a, this.f34590c, this.f34591d);
    }

    /* renamed from: L */
    public void m40152L(boolean z11) {
        boolean z12;
        boolean zIsActivated;
        boolean zIsChecked;
        AbstractC11095s abstractC11095sM40185m = m40185m();
        boolean z13 = true;
        if (!abstractC11095sM40185m.mo40129l() || (zIsChecked = this.f34594g.isChecked()) == abstractC11095sM40185m.mo40130m()) {
            z12 = false;
        } else {
            this.f34594g.setChecked(!zIsChecked);
            z12 = true;
        }
        if (!abstractC11095sM40185m.mo40127j() || (zIsActivated = this.f34594g.isActivated()) == abstractC11095sM40185m.mo40128k()) {
            z13 = z12;
        } else {
            m40154N(!zIsActivated);
        }
        if (z11 || z13) {
            m40150J();
        }
    }

    /* renamed from: M */
    public final void m40153M() {
        AccessibilityManager accessibilityManager;
        AbstractC0081b.b bVar = this.f34608u;
        if (bVar == null || (accessibilityManager = this.f34607t) == null) {
            return;
        }
        AbstractC0081b.m226b(accessibilityManager, bVar);
    }

    /* renamed from: N */
    public void m40154N(boolean z11) {
        this.f34594g.setActivated(z11);
    }

    /* renamed from: O */
    public void m40155O(boolean z11) {
        this.f34594g.setCheckable(z11);
    }

    /* renamed from: P */
    public void m40156P(int i11) {
        m40157Q(i11 != 0 ? getResources().getText(i11) : null);
    }

    /* renamed from: Q */
    public void m40157Q(CharSequence charSequence) {
        if (m40183l() != charSequence) {
            this.f34594g.setContentDescription(charSequence);
        }
    }

    /* renamed from: R */
    public void m40158R(int i11) {
        m40159S(i11 != 0 ? AbstractC19008a.m60966b(getContext(), i11) : null);
    }

    /* renamed from: S */
    public void m40159S(Drawable drawable) {
        this.f34594g.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC11096t.m40217a(this.f34588a, this.f34594g, this.f34598k, this.f34599l);
            m40150J();
        }
    }

    /* renamed from: T */
    public void m40160T(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i11 != this.f34600m) {
            this.f34600m = i11;
            AbstractC11096t.m40223g(this.f34594g, i11);
            AbstractC11096t.m40223g(this.f34590c, i11);
        }
    }

    /* renamed from: U */
    public void m40161U(int i11) {
        if (this.f34596i == i11) {
            return;
        }
        m40200t0(m40185m());
        int i12 = this.f34596i;
        this.f34596i = i11;
        m40179j(i12);
        m40167a0(i11 != 0);
        AbstractC11095s abstractC11095sM40185m = m40185m();
        m40158R(m40199t(abstractC11095sM40185m));
        m40156P(abstractC11095sM40185m.mo40092c());
        m40155O(abstractC11095sM40185m.mo40129l());
        if (!abstractC11095sM40185m.mo40126i(this.f34588a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f34588a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i11);
        }
        m40198s0(abstractC11095sM40185m);
        m40162V(abstractC11095sM40185m.mo40095f());
        EditText editText = this.f34606s;
        if (editText != null) {
            abstractC11095sM40185m.mo40097n(editText);
            m40176h0(abstractC11095sM40185m);
        }
        AbstractC11096t.m40217a(this.f34588a, this.f34594g, this.f34598k, this.f34599l);
        m40152L(true);
    }

    /* renamed from: V */
    public void m40162V(View.OnClickListener onClickListener) {
        AbstractC11096t.m40224h(this.f34594g, onClickListener, this.f34602o);
    }

    /* renamed from: W */
    public void m40163W(View.OnLongClickListener onLongClickListener) {
        this.f34602o = onLongClickListener;
        AbstractC11096t.m40225i(this.f34594g, onLongClickListener);
    }

    /* renamed from: X */
    public void m40164X(ImageView.ScaleType scaleType) {
        this.f34601n = scaleType;
        AbstractC11096t.m40226j(this.f34594g, scaleType);
        AbstractC11096t.m40226j(this.f34590c, scaleType);
    }

    /* renamed from: Y */
    public void m40165Y(ColorStateList colorStateList) {
        if (this.f34598k != colorStateList) {
            this.f34598k = colorStateList;
            AbstractC11096t.m40217a(this.f34588a, this.f34594g, colorStateList, this.f34599l);
        }
    }

    /* renamed from: Z */
    public void m40166Z(PorterDuff.Mode mode) {
        if (this.f34599l != mode) {
            this.f34599l = mode;
            AbstractC11096t.m40217a(this.f34588a, this.f34594g, this.f34598k, mode);
        }
    }

    /* renamed from: a0 */
    public void m40167a0(boolean z11) {
        if (m40146F() != z11) {
            this.f34594g.setVisibility(z11 ? 0 : 8);
            m40204v0();
            m40208x0();
            this.f34588a.m40050m0();
        }
    }

    /* renamed from: b0 */
    public void m40168b0(int i11) {
        m40169c0(i11 != 0 ? AbstractC19008a.m60966b(getContext(), i11) : null);
        m40151K();
    }

    /* renamed from: c0 */
    public void m40169c0(Drawable drawable) {
        this.f34590c.setImageDrawable(drawable);
        m40206w0();
        AbstractC11096t.m40217a(this.f34588a, this.f34590c, this.f34591d, this.f34592e);
    }

    /* renamed from: d0 */
    public void m40170d0(View.OnClickListener onClickListener) {
        AbstractC11096t.m40224h(this.f34590c, onClickListener, this.f34593f);
    }

    /* renamed from: e0 */
    public void m40171e0(View.OnLongClickListener onLongClickListener) {
        this.f34593f = onLongClickListener;
        AbstractC11096t.m40225i(this.f34590c, onLongClickListener);
    }

    /* renamed from: f0 */
    public void m40172f0(ColorStateList colorStateList) {
        if (this.f34591d != colorStateList) {
            this.f34591d = colorStateList;
            AbstractC11096t.m40217a(this.f34588a, this.f34590c, colorStateList, this.f34592e);
        }
    }

    /* renamed from: g */
    public final void m40173g() {
        if (this.f34608u == null || this.f34607t == null || !ViewCompat.m7254c0(this)) {
            return;
        }
        AbstractC0081b.m225a(this.f34607t, this.f34608u);
    }

    /* renamed from: g0 */
    public void m40174g0(PorterDuff.Mode mode) {
        if (this.f34592e != mode) {
            this.f34592e = mode;
            AbstractC11096t.m40217a(this.f34588a, this.f34590c, this.f34591d, mode);
        }
    }

    /* renamed from: h */
    public void m40175h() {
        this.f34594g.performClick();
        this.f34594g.jumpDrawablesToCurrentState();
    }

    /* renamed from: h0 */
    public final void m40176h0(AbstractC11095s abstractC11095s) {
        if (this.f34606s == null) {
            return;
        }
        if (abstractC11095s.mo40094e() != null) {
            this.f34606s.setOnFocusChangeListener(abstractC11095s.mo40094e());
        }
        if (abstractC11095s.mo40096g() != null) {
            this.f34594g.setOnFocusChangeListener(abstractC11095s.mo40096g());
        }
    }

    /* renamed from: i */
    public final CheckableImageButton m40177i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i11) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(AbstractC17641i.f51139m, viewGroup, false);
        checkableImageButton.setId(i11);
        AbstractC11096t.m40221e(checkableImageButton);
        if (AbstractC13952c.m49406j(getContext())) {
            AbstractC1682i.m7615e((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    /* renamed from: i0 */
    public void m40178i0(int i11) {
        m40180j0(i11 != 0 ? getResources().getText(i11) : null);
    }

    /* renamed from: j */
    public final void m40179j(int i11) {
        Iterator it = this.f34597j.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    /* renamed from: j0 */
    public void m40180j0(CharSequence charSequence) {
        this.f34594g.setContentDescription(charSequence);
    }

    /* renamed from: k */
    public CheckableImageButton m40181k() {
        if (m40147G()) {
            return this.f34590c;
        }
        if (m40141A() && m40146F()) {
            return this.f34594g;
        }
        return null;
    }

    /* renamed from: k0 */
    public void m40182k0(int i11) {
        m40184l0(i11 != 0 ? AbstractC19008a.m60966b(getContext(), i11) : null);
    }

    /* renamed from: l */
    public CharSequence m40183l() {
        return this.f34594g.getContentDescription();
    }

    /* renamed from: l0 */
    public void m40184l0(Drawable drawable) {
        this.f34594g.setImageDrawable(drawable);
    }

    /* renamed from: m */
    public AbstractC11095s m40185m() {
        return this.f34595h.m40214c(this.f34596i);
    }

    /* renamed from: m0 */
    public void m40186m0(boolean z11) {
        if (z11 && this.f34596i != 1) {
            m40161U(1);
        } else {
            if (z11) {
                return;
            }
            m40161U(0);
        }
    }

    /* renamed from: n */
    public Drawable m40187n() {
        return this.f34594g.getDrawable();
    }

    /* renamed from: n0 */
    public void m40188n0(ColorStateList colorStateList) {
        this.f34598k = colorStateList;
        AbstractC11096t.m40217a(this.f34588a, this.f34594g, colorStateList, this.f34599l);
    }

    /* renamed from: o */
    public int m40189o() {
        return this.f34600m;
    }

    /* renamed from: o0 */
    public void m40190o0(PorterDuff.Mode mode) {
        this.f34599l = mode;
        AbstractC11096t.m40217a(this.f34588a, this.f34594g, this.f34598k, mode);
    }

    /* renamed from: p */
    public int m40191p() {
        return this.f34596i;
    }

    /* renamed from: p0 */
    public void m40192p0(CharSequence charSequence) {
        this.f34603p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f34604q.setText(charSequence);
        m40210y0();
    }

    /* renamed from: q */
    public ImageView.ScaleType m40193q() {
        return this.f34601n;
    }

    /* renamed from: q0 */
    public void m40194q0(int i11) {
        TextViewCompat.m7799q(this.f34604q, i11);
    }

    /* renamed from: r */
    public CheckableImageButton m40195r() {
        return this.f34594g;
    }

    /* renamed from: r0 */
    public void m40196r0(ColorStateList colorStateList) {
        this.f34604q.setTextColor(colorStateList);
    }

    /* renamed from: s */
    public Drawable m40197s() {
        return this.f34590c.getDrawable();
    }

    /* renamed from: s0 */
    public final void m40198s0(AbstractC11095s abstractC11095s) {
        abstractC11095s.mo40099s();
        this.f34608u = abstractC11095s.mo40125h();
        m40173g();
    }

    /* renamed from: t */
    public final int m40199t(AbstractC11095s abstractC11095s) {
        int i11 = this.f34595h.f34616c;
        return i11 == 0 ? abstractC11095s.mo40093d() : i11;
    }

    /* renamed from: t0 */
    public final void m40200t0(AbstractC11095s abstractC11095s) {
        m40153M();
        this.f34608u = null;
        abstractC11095s.mo40100u();
    }

    /* renamed from: u */
    public CharSequence m40201u() {
        return this.f34594g.getContentDescription();
    }

    /* renamed from: u0 */
    public final void m40202u0(boolean z11) {
        if (!z11 || m40187n() == null) {
            AbstractC11096t.m40217a(this.f34588a, this.f34594g, this.f34598k, this.f34599l);
            return;
        }
        Drawable drawableMutate = AbstractC21672a.m69447r(m40187n()).mutate();
        AbstractC21672a.m69443n(drawableMutate, this.f34588a.getErrorCurrentTextColors());
        this.f34594g.setImageDrawable(drawableMutate);
    }

    /* renamed from: v */
    public Drawable m40203v() {
        return this.f34594g.getDrawable();
    }

    /* renamed from: v0 */
    public final void m40204v0() {
        this.f34589b.setVisibility((this.f34594g.getVisibility() != 0 || m40147G()) ? 8 : 0);
        setVisibility((m40146F() || m40147G() || ((this.f34603p == null || this.f34605r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* renamed from: w */
    public CharSequence m40205w() {
        return this.f34603p;
    }

    /* renamed from: w0 */
    public final void m40206w0() {
        this.f34590c.setVisibility(m40197s() != null && this.f34588a.m40022N() && this.f34588a.m40035b0() ? 0 : 8);
        m40204v0();
        m40208x0();
        if (m40141A()) {
            return;
        }
        this.f34588a.m40050m0();
    }

    /* renamed from: x */
    public ColorStateList m40207x() {
        return this.f34604q.getTextColors();
    }

    /* renamed from: x0 */
    public void m40208x0() {
        if (this.f34588a.f34506d == null) {
            return;
        }
        ViewCompat.m7234T0(this.f34604q, getContext().getResources().getDimensionPixelSize(AbstractC17637e.f50991i0), this.f34588a.f34506d.getPaddingTop(), (m40146F() || m40147G()) ? 0 : ViewCompat.m7219M(this.f34588a.f34506d), this.f34588a.f34506d.getPaddingBottom());
    }

    /* renamed from: y */
    public int m40209y() {
        return ViewCompat.m7219M(this) + ViewCompat.m7219M(this.f34604q) + ((m40146F() || m40147G()) ? this.f34594g.getMeasuredWidth() + AbstractC1682i.m7612b((ViewGroup.MarginLayoutParams) this.f34594g.getLayoutParams()) : 0);
    }

    /* renamed from: y0 */
    public final void m40210y0() {
        int visibility = this.f34604q.getVisibility();
        int i11 = (this.f34603p == null || this.f34605r) ? 8 : 0;
        if (visibility != i11) {
            m40185m().mo40098q(i11 == 0);
        }
        m40204v0();
        this.f34604q.setVisibility(i11);
        this.f34588a.m40050m0();
    }

    /* renamed from: z */
    public TextView m40211z() {
        return this.f34604q;
    }
}
