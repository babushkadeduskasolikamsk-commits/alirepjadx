package g20;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.shape.C11020a;

/* renamed from: g20.q */
/* loaded from: classes5.dex */
public class C14708q extends AbstractC14706o {

    /* renamed from: f */
    public boolean f43579f = false;

    /* renamed from: g */
    public float f43580g = 0.0f;

    /* renamed from: g20.q$a */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            C14708q c14708q = C14708q.this;
            if (c14708q.f43576c == null || c14708q.f43577d.isEmpty()) {
                return;
            }
            C14708q c14708q2 = C14708q.this;
            RectF rectF = c14708q2.f43577d;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, c14708q2.f43580g);
        }
    }

    public C14708q(View view) {
        m51817n(view);
    }

    /* renamed from: q */
    public static boolean m51815q(C11020a c11020a) {
        return (c11020a.m39509q() instanceof C14703l) && (c11020a.m39511s() instanceof C14703l) && (c11020a.m39502i() instanceof C14703l) && (c11020a.m39504k() instanceof C14703l);
    }

    @Override // g20.AbstractC14706o
    /* renamed from: b */
    public void mo51804b(View view) {
        this.f43580g = m51816m();
        this.f43579f = m51818o() || m51819p();
        view.setClipToOutline(!mo51812j());
        if (mo51812j()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // g20.AbstractC14706o
    /* renamed from: j */
    public boolean mo51812j() {
        return !this.f43579f || this.f43574a;
    }

    /* renamed from: m */
    public final float m51816m() {
        RectF rectF;
        C11020a c11020a = this.f43576c;
        if (c11020a == null || (rectF = this.f43577d) == null) {
            return 0.0f;
        }
        return c11020a.f34078f.mo51789a(rectF);
    }

    /* renamed from: n */
    public final void m51817n(View view) {
        view.setOutlineProvider(new a());
    }

    /* renamed from: o */
    public final boolean m51818o() {
        C11020a c11020a;
        if (this.f43577d.isEmpty() || (c11020a = this.f43576c) == null) {
            return false;
        }
        return c11020a.m39513u(this.f43577d);
    }

    /* renamed from: p */
    public final boolean m51819p() {
        C11020a c11020a;
        if (!this.f43577d.isEmpty() && (c11020a = this.f43576c) != null && this.f43575b && !c11020a.m39513u(this.f43577d) && m51815q(this.f43576c)) {
            float fMo51789a = this.f43576c.m39510r().mo51789a(this.f43577d);
            float fMo51789a2 = this.f43576c.m39512t().mo51789a(this.f43577d);
            float fMo51789a3 = this.f43576c.m39503j().mo51789a(this.f43577d);
            float fMo51789a4 = this.f43576c.m39505l().mo51789a(this.f43577d);
            if (fMo51789a == 0.0f && fMo51789a3 == 0.0f && fMo51789a2 == fMo51789a4) {
                RectF rectF = this.f43577d;
                rectF.set(rectF.left - fMo51789a2, rectF.top, rectF.right, rectF.bottom);
                this.f43580g = fMo51789a2;
                return true;
            }
            if (fMo51789a == 0.0f && fMo51789a2 == 0.0f && fMo51789a3 == fMo51789a4) {
                RectF rectF2 = this.f43577d;
                rectF2.set(rectF2.left, rectF2.top - fMo51789a3, rectF2.right, rectF2.bottom);
                this.f43580g = fMo51789a3;
                return true;
            }
            if (fMo51789a2 == 0.0f && fMo51789a4 == 0.0f && fMo51789a == fMo51789a3) {
                RectF rectF3 = this.f43577d;
                rectF3.set(rectF3.left, rectF3.top, rectF3.right + fMo51789a, rectF3.bottom);
                this.f43580g = fMo51789a;
                return true;
            }
            if (fMo51789a3 == 0.0f && fMo51789a4 == 0.0f && fMo51789a == fMo51789a2) {
                RectF rectF4 = this.f43577d;
                rectF4.set(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom + fMo51789a);
                this.f43580g = fMo51789a;
                return true;
            }
        }
        return false;
    }
}
