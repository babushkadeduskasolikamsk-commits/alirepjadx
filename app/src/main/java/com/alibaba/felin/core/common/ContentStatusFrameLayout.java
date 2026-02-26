package com.alibaba.felin.core.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import p620t9.AbstractC21813f;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;
import p620t9.AbstractC21817j;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class ContentStatusFrameLayout extends FrameLayout {

    /* renamed from: t */
    public static int f14560t = 8421504;

    /* renamed from: a */
    public int f14561a;

    /* renamed from: b */
    public int f14562b;

    /* renamed from: c */
    public int f14563c;

    /* renamed from: d */
    public int f14564d;

    /* renamed from: e */
    public int f14565e;

    /* renamed from: f */
    public int f14566f;

    /* renamed from: g */
    public int f14567g;

    /* renamed from: h */
    public int f14568h;

    /* renamed from: i */
    public int f14569i;

    /* renamed from: j */
    public Context f14570j;

    /* renamed from: k */
    public FrameLayout f14571k;

    /* renamed from: l */
    public FrameLayout f14572l;

    /* renamed from: m */
    public FrameLayout f14573m;

    /* renamed from: n */
    public FrameLayout f14574n;

    /* renamed from: o */
    public ImageView f14575o;

    /* renamed from: p */
    public ImageView f14576p;

    /* renamed from: q */
    public Button f14577q;

    /* renamed from: r */
    public TextView f14578r;

    /* renamed from: s */
    public TextView f14579s;

    /* renamed from: com.alibaba.felin.core.common.ContentStatusFrameLayout$a */
    public class RunnableC4269a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f14580a;

        public RunnableC4269a(int i11) {
            this.f14580a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            ContentStatusFrameLayout contentStatusFrameLayout = ContentStatusFrameLayout.this;
            contentStatusFrameLayout.m18026n(contentStatusFrameLayout.f14574n, this.f14580a, true);
        }
    }

    public ContentStatusFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14561a = AbstractC21816i.f64445d;
        this.f14562b = AbstractC21813f.f64375c;
        this.f14563c = AbstractC21817j.f64462f;
        int i11 = f14560t;
        this.f14564d = i11;
        this.f14565e = AbstractC21816i.f64444c;
        this.f14566f = AbstractC21813f.f64374b;
        this.f14567g = AbstractC21817j.f64461e;
        this.f14568h = i11;
        this.f14569i = AbstractC21816i.f64446e;
        this.f14570j = context;
        m18018f(attributeSet, 0);
    }

    /* renamed from: b */
    public static int m18014b(Context context, int i11) {
        return Build.VERSION.SDK_INT >= 23 ? context.getColor(i11) : context.getResources().getColor(i11);
    }

    private void setContent(int i11) {
        m18026n(this.f14571k, i11, true);
    }

    private void setEmpty(int i11) {
        m18026n(this.f14572l, i11, true);
    }

    private void setError(int i11) {
        m18026n(this.f14573m, i11, true);
    }

    private void setProgress(int i11) {
        postDelayed(new RunnableC4269a(i11), 150L);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.f14571k;
        if (frameLayout == null) {
            super.addView(view, i11, layoutParams);
        } else {
            frameLayout.addView(view, i11, layoutParams);
        }
    }

    /* renamed from: c */
    public final void m18015c() {
        this.f14572l.removeAllViewsInLayout();
        LayoutInflater.from(this.f14570j).inflate(this.f14565e, this.f14572l);
        if (this.f14565e == AbstractC21816i.f64444c) {
            this.f14578r = (TextView) this.f14572l.findViewById(AbstractC21814g.f64409S);
            this.f14575o = (ImageView) this.f14572l.findViewById(AbstractC21814g.f64437x);
            m18020h();
            m18021i();
            m18022j();
        }
    }

    /* renamed from: d */
    public final void m18016d() {
        this.f14573m.removeAllViewsInLayout();
        LayoutInflater.from(this.f14570j).inflate(this.f14561a, this.f14573m);
        if (this.f14561a == AbstractC21816i.f64445d) {
            this.f14579s = (TextView) this.f14573m.findViewById(AbstractC21814g.f64411U);
            this.f14576p = (ImageView) this.f14573m.findViewById(AbstractC21814g.f64438y);
            this.f14577q = (Button) this.f14573m.findViewById(AbstractC21814g.f64414a);
            m18023k();
            m18024l();
            m18025m();
        }
    }

    /* renamed from: e */
    public final void m18017e() {
        this.f14574n.removeAllViewsInLayout();
        LayoutInflater.from(this.f14570j).inflate(this.f14569i, this.f14574n);
    }

    /* renamed from: f */
    public final void m18018f(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC21819l.f64665e0);
        try {
            this.f14561a = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64686h0, this.f14561a);
            this.f14563c = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64707k0, this.f14563c);
            this.f14564d = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64693i0, this.f14564d);
            this.f14562b = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64700j0, this.f14562b);
            this.f14565e = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64679g0, this.f14565e);
            this.f14567g = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64686h0, this.f14567g);
            this.f14568h = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64693i0, this.f14568h);
            this.f14566f = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64672f0, this.f14566f);
            this.f14569i = typedArrayObtainStyledAttributes.getResourceId(AbstractC21819l.f64714l0, this.f14569i);
            typedArrayObtainStyledAttributes.recycle();
            m18019g();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: g */
    public final void m18019g() {
        LayoutInflater.from(this.f14570j).inflate(AbstractC21816i.f64443b, this);
        this.f14571k = (FrameLayout) findViewById(AbstractC21814g.f64417d);
        this.f14572l = (FrameLayout) findViewById(AbstractC21814g.f64419f);
        this.f14573m = (FrameLayout) findViewById(AbstractC21814g.f64420g);
        this.f14574n = (FrameLayout) findViewById(AbstractC21814g.f64395E);
        m18015c();
        m18016d();
        m18017e();
    }

    /* renamed from: h */
    public void m18020h() {
        int i11 = this.f14566f;
        if (i11 == AbstractC21813f.f64374b || this.f14565e != AbstractC21816i.f64444c) {
            return;
        }
        this.f14575o.setImageResource(i11);
    }

    /* renamed from: i */
    public void m18021i() {
        int i11 = this.f14567g;
        if (i11 == AbstractC21817j.f64461e || this.f14565e != AbstractC21816i.f64444c) {
            return;
        }
        this.f14578r.setText(i11);
    }

    /* renamed from: j */
    public void m18022j() {
        int i11 = this.f14568h;
        if (i11 == f14560t || this.f14565e != AbstractC21816i.f64444c) {
            return;
        }
        this.f14578r.setTextColor(m18014b(this.f14570j, i11));
    }

    /* renamed from: k */
    public void m18023k() {
        int i11 = this.f14562b;
        if (i11 == AbstractC21813f.f64375c || this.f14561a != AbstractC21816i.f64445d) {
            return;
        }
        this.f14576p.setImageResource(i11);
    }

    /* renamed from: l */
    public void m18024l() {
        int i11 = this.f14563c;
        if (i11 == AbstractC21817j.f64462f || this.f14561a != AbstractC21816i.f64445d) {
            return;
        }
        this.f14579s.setText(i11);
    }

    /* renamed from: m */
    public void m18025m() {
        if (this.f14564d == f14560t || this.f14561a != AbstractC21816i.f64445d) {
            return;
        }
        this.f14579s.setTextColor(m18014b(this.f14570j, this.f14568h));
    }

    /* renamed from: n */
    public void m18026n(View view, int i11, boolean z11) {
        if (view == null || view.getVisibility() == i11) {
            return;
        }
        if (i11 == 0) {
            if (z11) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(350L);
                view.startAnimation(alphaAnimation);
            }
            view.setVisibility(0);
            return;
        }
        if (i11 == 8) {
            if (z11) {
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation2.setDuration(350L);
                view.startAnimation(alphaAnimation2);
            }
            view.setVisibility(8);
        }
    }

    public void setEmptyLayout(int i11) {
        this.f14565e = i11;
        m18015c();
    }

    public void setEmptyText(int i11) {
        this.f14567g = i11;
        m18021i();
    }

    public void setEmptyTextColor(int i11) {
        this.f14568h = i11;
        m18022j();
    }

    public void setMode(int i11) {
        if (i11 == 0) {
            setProgress(0);
            setEmpty(8);
            setError(8);
            setContent(8);
            return;
        }
        if (i11 == 1) {
            setProgress(8);
            setEmpty(0);
            setError(8);
            setContent(8);
            return;
        }
        if (i11 == 2) {
            setProgress(8);
            setEmpty(8);
            setError(0);
            setContent(8);
            return;
        }
        if (i11 != 3) {
            return;
        }
        setProgress(8);
        setEmpty(8);
        setError(8);
        setContent(0);
    }

    public void setTryAgainButtonListenerOnErrorMode(View.OnClickListener onClickListener) {
        Button button = this.f14577q;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public ContentStatusFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14561a = AbstractC21816i.f64445d;
        this.f14562b = AbstractC21813f.f64375c;
        this.f14563c = AbstractC21817j.f64462f;
        int i12 = f14560t;
        this.f14564d = i12;
        this.f14565e = AbstractC21816i.f64444c;
        this.f14566f = AbstractC21813f.f64374b;
        this.f14567g = AbstractC21817j.f64461e;
        this.f14568h = i12;
        this.f14569i = AbstractC21816i.f64446e;
        this.f14570j = context;
        m18018f(attributeSet, i11);
    }
}
