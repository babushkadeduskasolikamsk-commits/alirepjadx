package com.alibaba.felin.core.expanel;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import p014aa.InterfaceC0156a;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;

/* loaded from: classes4.dex */
public class FelinExpansionPanelView extends CardView implements View.OnClickListener {

    /* renamed from: k */
    public static final FrameLayout.LayoutParams f14691k = new FrameLayout.LayoutParams(-1, -2);

    /* renamed from: a */
    public Interpolator f14692a;

    /* renamed from: b */
    public TextView f14693b;

    /* renamed from: c */
    public TextView f14694c;

    /* renamed from: d */
    public NestedScrollView f14695d;

    /* renamed from: e */
    public View f14696e;

    /* renamed from: f */
    public View f14697f;

    /* renamed from: g */
    public View f14698g;

    /* renamed from: h */
    public Button f14699h;

    /* renamed from: i */
    public Button f14700i;

    /* renamed from: j */
    public boolean f14701j;

    public FelinExpansionPanelView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14692a = new LinearInterpolator();
        m18104h(context);
    }

    /* renamed from: i */
    private void m18096i() {
        this.f14693b = (TextView) findViewById(AbstractC21814g.f64434u);
        this.f14694c = (TextView) findViewById(AbstractC21814g.f64433t);
        this.f14695d = (NestedScrollView) findViewById(AbstractC21814g.f64428o);
        View viewFindViewById = findViewById(AbstractC21814g.f64430q);
        this.f14696e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f14697f = findViewById(AbstractC21814g.f64429p);
        this.f14698g = findViewById(AbstractC21814g.f64432s);
        this.f14699h = (Button) findViewById(AbstractC21814g.f64392B);
        this.f14700i = (Button) findViewById(AbstractC21814g.f64393C);
    }

    /* renamed from: a */
    public final void m18097a() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = 20;
            layoutParams2.bottomMargin = 20;
        } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams3.topMargin = 20;
            layoutParams3.bottomMargin = 20;
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams4.topMargin = 20;
            layoutParams4.bottomMargin = 20;
        }
    }

    /* renamed from: b */
    public void m18098b() {
        if (isEnabled()) {
            m18106k();
            m18107l(false);
            this.f14696e.setVisibility(8);
        }
    }

    /* renamed from: c */
    public final void m18099c() {
        m18100d(false);
        m18101e(true);
    }

    /* renamed from: d */
    public void m18100d(boolean z11) {
        if (z11) {
            this.f14698g.setVisibility(0);
            setEnabled(false);
        } else {
            setEnabled(true);
            this.f14698g.setVisibility(4);
        }
    }

    /* renamed from: e */
    public void m18101e(boolean z11) {
        this.f14701j = z11;
    }

    /* renamed from: f */
    public void m18102f() {
        if (isEnabled()) {
            m18097a();
            m18107l(true);
            this.f14696e.setVisibility(0);
        }
    }

    /* renamed from: g */
    public final void m18103g() {
        if (this.f14696e.isShown()) {
            m18098b();
        } else {
            m18102f();
        }
    }

    /* renamed from: h */
    public void m18104h(Context context) {
        addView(View.inflate(context, AbstractC21816i.f64451j, null));
        m18109n();
        m18096i();
        m18110o();
        m18099c();
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    /* renamed from: j */
    public final boolean m18105j() {
        return false;
    }

    /* renamed from: k */
    public final void m18106k() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
        } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams4.topMargin = 0;
            layoutParams4.bottomMargin = 0;
        }
    }

    /* renamed from: l */
    public final void m18107l(boolean z11) {
        ViewCompat.m7259e(this.f14697f).m7625e(z11 ? 180.0f : 0.0f).m7634n().m7626f(200L).m7627g(this.f14692a).m7632l();
    }

    /* renamed from: m */
    public void m18108m(View view, FrameLayout.LayoutParams layoutParams) {
        this.f14695d.removeAllViews();
        NestedScrollView nestedScrollView = this.f14695d;
        if (layoutParams == null) {
            layoutParams = f14691k;
        }
        nestedScrollView.addView(view, layoutParams);
    }

    /* renamed from: n */
    public final void m18109n() {
        setRadius(0.0f);
        setUseCompatPadding(false);
        setPreventCornerOverlap(false);
        setLayoutTransition(new LayoutTransition());
        getLayoutTransition().enableTransitionType(4);
    }

    /* renamed from: o */
    public final void m18110o() {
        this.f14699h.setOnClickListener(this);
        this.f14700i.setOnClickListener(this);
        findViewById(AbstractC21814g.f64431r).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isEnabled()) {
            int id2 = view.getId();
            if (id2 == AbstractC21814g.f64392B) {
                m18098b();
                if (m18105j()) {
                    throw null;
                }
            } else if (id2 == AbstractC21814g.f64393C) {
                m18098b();
                if (m18105j()) {
                    throw null;
                }
            } else if (this.f14701j) {
                m18103g();
            }
        }
    }

    public void setButtonsClickListener(InterfaceC0156a interfaceC0156a) {
        this.f14700i.setVisibility(0);
        this.f14699h.setVisibility(0);
    }

    public void setContentView(View view) {
        m18108m(view, null);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f14699h.setEnabled(z11);
        this.f14700i.setEnabled(z11);
        findViewById(AbstractC21814g.f64431r).setEnabled(z11);
        findViewById(AbstractC21814g.f64431r).setClickable(z11);
    }

    public void setNegativeButton(CharSequence charSequence) {
        this.f14699h.setText(charSequence);
        this.f14699h.setVisibility(0);
    }

    public void setPositiveButton(CharSequence charSequence) {
        this.f14700i.setText(charSequence);
        this.f14700i.setVisibility(0);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f14694c.setText(charSequence);
        this.f14694c.setVisibility(0);
    }

    public void setTitle(CharSequence charSequence) {
        this.f14693b.setText(charSequence);
        this.f14693b.setVisibility(0);
    }

    public void setNegativeButton(int i11) {
        this.f14699h.setText(i11);
        this.f14699h.setVisibility(0);
    }

    public void setPositiveButton(int i11) {
        this.f14700i.setText(i11);
        this.f14700i.setVisibility(0);
    }

    public void setSubtitle(int i11) {
        this.f14694c.setText(i11);
        this.f14694c.setVisibility(0);
    }

    public void setTitle(int i11) {
        this.f14693b.setText(i11);
        this.f14693b.setVisibility(0);
    }
}
