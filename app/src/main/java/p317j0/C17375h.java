package p317j0;

import android.content.Context;
import android.taobao.windvane.view.AbstractNaviBar;
import android.taobao.windvane.view.WebErrorView;
import android.taobao.windvane.view.WebWaitingView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: j0.h */
/* loaded from: classes3.dex */
public class C17375h {

    /* renamed from: e */
    public LinearLayout f50321e;

    /* renamed from: f */
    public View f50322f;

    /* renamed from: g */
    public Context f50323g;

    /* renamed from: a */
    public View f50317a = null;

    /* renamed from: b */
    public View f50318b = null;

    /* renamed from: c */
    public AbstractNaviBar f50319c = null;

    /* renamed from: d */
    public TextView f50320d = null;

    /* renamed from: h */
    public boolean f50324h = false;

    /* renamed from: i */
    public boolean f50325i = true;

    /* renamed from: j */
    public AtomicBoolean f50326j = new AtomicBoolean(false);

    /* renamed from: k */
    public boolean f50327k = false;

    public C17375h(Context context, View view) {
        this.f50323g = context;
        this.f50322f = view;
        this.f50321e = new LinearLayout(context);
    }

    /* renamed from: a */
    public void m56553a() {
        this.f50324h = true;
    }

    /* renamed from: b */
    public void m56554b() {
        LinearLayout linearLayout = this.f50321e;
        if (linearLayout == null || linearLayout.getVisibility() == 8) {
            return;
        }
        this.f50321e.setVisibility(8);
        this.f50327k = false;
    }

    /* renamed from: c */
    public void m56555c() {
        View view = this.f50317a;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.f50317a.setVisibility(8);
    }

    /* renamed from: d */
    public boolean m56556d() {
        return this.f50324h;
    }

    /* renamed from: e */
    public void m56557e() {
        if (this.f50318b == null) {
            WebErrorView webErrorView = new WebErrorView(this.f50323g);
            this.f50318b = webErrorView;
            m56559g(webErrorView);
        }
        this.f50321e.bringToFront();
        if (this.f50321e.getVisibility() != 0) {
            this.f50321e.setVisibility(0);
            this.f50327k = true;
        }
    }

    /* renamed from: f */
    public void m56558f() {
        AbstractNaviBar abstractNaviBar = this.f50319c;
        if (abstractNaviBar != null) {
            abstractNaviBar.mo1095a();
        }
    }

    /* renamed from: g */
    public void m56559g(View view) {
        if (view == null || !this.f50326j.compareAndSet(false, true)) {
            return;
        }
        this.f50318b = view;
        this.f50321e.setVisibility(8);
        ViewParent parent = this.f50318b.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(this.f50318b);
        }
        ViewGroup.LayoutParams layoutParams = this.f50322f.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(14, 1);
        }
        this.f50321e.addView(this.f50318b, layoutParams);
        this.f50321e.setBackgroundColor(-1);
        this.f50321e.setAlpha(1.0f);
        ViewParent parent2 = this.f50322f.getParent();
        if (parent2 != null) {
            try {
                if (this.f50321e.getParent() == null) {
                    ((ViewGroup) parent2).addView(this.f50321e, layoutParams);
                }
                this.f50326j.set(false);
            } catch (Exception unused) {
                ViewParent parent3 = parent2.getParent();
                if (parent3 != null && this.f50321e.getParent() == null) {
                    ((ViewGroup) parent3).addView(this.f50321e, layoutParams);
                }
                this.f50326j.set(false);
            }
        }
    }

    /* renamed from: h */
    public void m56560h(View view) {
        if (view != null) {
            this.f50317a = view;
            view.setVisibility(8);
            ViewParent parent = this.f50317a.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this.f50317a);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(14, 1);
            ViewParent parent2 = this.f50322f.getParent();
            if (parent2 != null) {
                try {
                    ((ViewGroup) parent2).addView(this.f50317a, layoutParams);
                } catch (Exception unused) {
                    ViewParent parent3 = parent2.getParent();
                    if (parent3 != null) {
                        ((ViewGroup) parent3).addView(this.f50317a, layoutParams);
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public void m56561i(AbstractNaviBar abstractNaviBar) {
        AbstractNaviBar abstractNaviBar2 = this.f50319c;
        if (abstractNaviBar2 != null) {
            abstractNaviBar2.setVisibility(8);
            this.f50319c = null;
        }
        if (abstractNaviBar != null) {
            this.f50319c = abstractNaviBar;
        }
    }

    /* renamed from: j */
    public void m56562j() {
        if (this.f50317a == null) {
            WebWaitingView webWaitingView = new WebWaitingView(this.f50323g);
            this.f50317a = webWaitingView;
            m56560h(webWaitingView);
        }
        this.f50317a.bringToFront();
        if (this.f50317a.getVisibility() != 0) {
            this.f50317a.setVisibility(0);
        }
    }

    /* renamed from: k */
    public void m56563k(int i11) {
        AbstractNaviBar abstractNaviBar = this.f50319c;
        if (abstractNaviBar == null || i11 != 1) {
            return;
        }
        abstractNaviBar.mo1096b();
    }
}
