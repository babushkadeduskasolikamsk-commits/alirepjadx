package com.alibaba.aliexpress.tile.bricks.core.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;

/* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.a */
/* loaded from: classes4.dex */
public abstract class AbstractC4125a implements ViewPager.InterfaceC2848j {

    /* renamed from: b */
    public ViewPager f14073b;

    /* renamed from: a */
    public final float f14072a = 1.0f;

    /* renamed from: c */
    public View.OnLayoutChangeListener f14074c = new a();

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.a$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            AbstractC4125a.this.m17345c(view);
            view.removeOnLayoutChangeListener(AbstractC4125a.this.f14074c);
        }
    }

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.a$b */
    public interface b {
    }

    public AbstractC4125a(ViewPager viewPager) {
        this.f14073b = viewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC2848j
    /* renamed from: a */
    public void mo13478a(View view, float f11) {
        if (mo17348f()) {
            float fM17347e = m17347e(view);
            if (view.getWidth() <= 0 || Math.abs(fM17347e) > 1.0f) {
                view.addOnLayoutChangeListener(this.f14074c);
            } else {
                m17346d(view, fM17347e);
            }
        }
    }

    /* renamed from: c */
    public final void m17345c(View view) {
        m17346d(view, m17347e(view));
    }

    /* renamed from: d */
    public final void m17346d(View view, float f11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams != null && (layoutParams instanceof ViewPager.C2844f) && ((ViewPager.C2844f) layoutParams).f10348a) && Math.abs(f11) <= 1.0f) {
            mo17349g(view, f11);
        }
    }

    /* renamed from: e */
    public final float m17347e(View view) {
        view.getLocationOnScreen(new int[2]);
        this.f14073b.getLocationOnScreen(new int[2]);
        return ((r1[0] + (view.getWidth() / 2)) - (r2[0] + (this.f14073b.getWidth() / 2))) / (view.getWidth() + Math.max(this.f14073b.getPaddingLeft(), this.f14073b.getPaddingRight()));
    }

    /* renamed from: f */
    public abstract boolean mo17348f();

    /* renamed from: g */
    public abstract void mo17349g(View view, float f11);

    /* renamed from: h */
    public void m17350h(b bVar) {
    }
}
