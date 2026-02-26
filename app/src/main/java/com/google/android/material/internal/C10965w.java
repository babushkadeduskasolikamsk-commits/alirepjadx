package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import d20.AbstractC13955f;
import d20.C13953d;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.material.internal.w */
/* loaded from: classes5.dex */
public class C10965w {

    /* renamed from: c */
    public float f33817c;

    /* renamed from: d */
    public float f33818d;

    /* renamed from: g */
    public C13953d f33821g;

    /* renamed from: a */
    public final TextPaint f33815a = new TextPaint(1);

    /* renamed from: b */
    public final AbstractC13955f f33816b = new a();

    /* renamed from: e */
    public boolean f33819e = true;

    /* renamed from: f */
    public WeakReference f33820f = new WeakReference(null);

    /* renamed from: com.google.android.material.internal.w$a */
    public class a extends AbstractC13955f {
        public a() {
        }

        @Override // d20.AbstractC13955f
        /* renamed from: a */
        public void mo38498a(int i11) {
            C10965w.this.f33819e = true;
            b bVar = (b) C10965w.this.f33820f.get();
            if (bVar != null) {
                bVar.mo37868a();
            }
        }

        @Override // d20.AbstractC13955f
        /* renamed from: b */
        public void mo38499b(Typeface typeface, boolean z11) {
            if (z11) {
                return;
            }
            C10965w.this.f33819e = true;
            b bVar = (b) C10965w.this.f33820f.get();
            if (bVar != null) {
                bVar.mo37868a();
            }
        }
    }

    /* renamed from: com.google.android.material.internal.w$b */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: a */
        void mo37868a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C10965w(b bVar) {
        m39228j(bVar);
    }

    /* renamed from: c */
    public final float m39221c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f33815a.getFontMetrics().ascent);
    }

    /* renamed from: d */
    public final float m39222d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f33815a.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: e */
    public C13953d m39223e() {
        return this.f33821g;
    }

    /* renamed from: f */
    public float m39224f(String str) {
        if (!this.f33819e) {
            return this.f33818d;
        }
        m39227i(str);
        return this.f33818d;
    }

    /* renamed from: g */
    public TextPaint m39225g() {
        return this.f33815a;
    }

    /* renamed from: h */
    public float m39226h(String str) {
        if (!this.f33819e) {
            return this.f33817c;
        }
        m39227i(str);
        return this.f33817c;
    }

    /* renamed from: i */
    public final void m39227i(String str) {
        this.f33817c = m39222d(str);
        this.f33818d = m39221c(str);
        this.f33819e = false;
    }

    /* renamed from: j */
    public void m39228j(b bVar) {
        this.f33820f = new WeakReference(bVar);
    }

    /* renamed from: k */
    public void m39229k(C13953d c13953d, Context context) {
        if (this.f33821g != c13953d) {
            this.f33821g = c13953d;
            if (c13953d != null) {
                c13953d.m49422o(context, this.f33815a, this.f33816b);
                b bVar = (b) this.f33820f.get();
                if (bVar != null) {
                    this.f33815a.drawableState = bVar.getState();
                }
                c13953d.m49421n(context, this.f33815a, this.f33816b);
                this.f33819e = true;
            }
            b bVar2 = (b) this.f33820f.get();
            if (bVar2 != null) {
                bVar2.mo37868a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    /* renamed from: l */
    public void m39230l(boolean z11) {
        this.f33819e = z11;
    }

    /* renamed from: m */
    public void m39231m(boolean z11) {
        this.f33819e = z11;
    }

    /* renamed from: n */
    public void m39232n(Context context) {
        this.f33821g.m49421n(context, this.f33815a, this.f33816b);
    }
}
