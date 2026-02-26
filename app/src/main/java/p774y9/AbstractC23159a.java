package p774y9;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.p125uc.webview.export.extension.UCExtension;
import java.util.List;
import p737x9.AbstractC22946a;

/* renamed from: y9.a */
/* loaded from: classes4.dex */
public abstract class AbstractC23159a implements InterfaceC23160b {

    /* renamed from: b */
    public Paint f68704b;

    /* renamed from: c */
    public Paint f68705c;

    /* renamed from: l */
    public int f68714l;

    /* renamed from: a */
    public boolean f68703a = false;

    /* renamed from: d */
    public Rect f68706d = new Rect();

    /* renamed from: e */
    public RectF f68707e = new RectF();

    /* renamed from: f */
    public RectF f68708f = new RectF();

    /* renamed from: g */
    public int f68709g = 0;

    /* renamed from: h */
    public int f68710h = 0;

    /* renamed from: i */
    public int f68711i = 0;

    /* renamed from: j */
    public int f68712j = UCExtension.EXTEND_INPUT_TYPE_MASK;

    /* renamed from: k */
    public int f68713k = -1;

    /* renamed from: m */
    public long f68715m = 0;

    public AbstractC23159a(Paint paint, Paint paint2) {
        this.f68705c = paint;
        this.f68704b = paint2;
    }

    @Override // p774y9.InterfaceC23160b
    /* renamed from: a */
    public void mo73400a(Context context, long j11, List list) {
        long jM72759c = AbstractC22946a.m72759c(j11);
        if (this.f68715m == jM72759c) {
            return;
        }
        this.f68715m = jM72759c;
        mo73407j(context, j11, list);
    }

    @Override // p774y9.InterfaceC23160b
    /* renamed from: d */
    public int mo73401d(List list) {
        return ((int) Math.abs(m73404g())) + 4;
    }

    /* renamed from: e */
    public float m73402e(Paint paint) {
        return paint.measureText("00") - paint.measureText("0");
    }

    /* renamed from: f */
    public float m73403f(RectF rectF, int i11) {
        Paint.FontMetrics fontMetrics = this.f68705c.getFontMetrics();
        float f11 = fontMetrics.top;
        return (-f11) + fontMetrics.bottom >= ((float) (i11 + (-1))) ? -f11 : rectF.top - f11;
    }

    /* renamed from: g */
    public float m73404g() {
        Paint.FontMetrics fontMetrics = this.f68705c.getFontMetrics();
        return (-fontMetrics.top) + fontMetrics.bottom;
    }

    /* renamed from: h */
    public void m73405h(RectF rectF, int i11) {
        if (rectF == null) {
            return;
        }
        Paint.FontMetrics fontMetrics = this.f68705c.getFontMetrics();
        float f11 = (-fontMetrics.top) + fontMetrics.bottom;
        if (f11 >= i11 - 1) {
            rectF.top = 0.0f;
            rectF.bottom = i11;
        } else {
            float f12 = (i11 - f11) / 2.0f;
            rectF.top = f12;
            rectF.bottom = f12 + f11;
        }
    }

    /* renamed from: j */
    public abstract void mo73407j(Context context, long j11, List list);

    /* renamed from: k */
    public void mo73408k(int i11) {
        this.f68710h = i11;
    }

    /* renamed from: l */
    public void mo73409l(int i11) {
        this.f68711i = i11;
    }

    /* renamed from: m */
    public void mo73410m(int i11) {
        this.f68712j = i11;
    }

    /* renamed from: n */
    public void mo73411n(int i11) {
        this.f68713k = i11;
    }

    /* renamed from: o */
    public void mo73412o(int i11) {
        this.f68709g = i11;
    }

    /* renamed from: p */
    public void mo73413p(boolean z11) {
        this.f68703a = z11;
    }

    /* renamed from: q */
    public void mo73414q(int i11) {
        this.f68714l = i11;
    }

    /* renamed from: i */
    public void mo73406i() {
    }
}
