package p774y9;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.List;
import p737x9.AbstractC22946a;

/* renamed from: y9.e */
/* loaded from: classes4.dex */
public class C23163e extends AbstractC23159a {

    /* renamed from: n */
    public String f68730n;

    /* renamed from: o */
    public float f68731o;

    /* renamed from: p */
    public String f68732p;

    /* renamed from: q */
    public float f68733q;

    /* renamed from: r */
    public Paint f68734r;

    /* renamed from: s */
    public Paint f68735s;

    /* renamed from: t */
    public Paint f68736t;

    public C23163e(Paint paint, Paint paint2) {
        super(paint, paint2);
        this.f68730n = " ";
        this.f68731o = 0.0f;
        this.f68732p = StringUtils.PROCESS_POSTFIX_DELIMITER;
        this.f68733q = 0.0f;
        this.f68734r = new Paint();
        this.f68735s = new Paint();
        this.f68736t = new Paint();
    }

    @Override // p774y9.InterfaceC23160b
    /* renamed from: b */
    public void mo73415b(View view, Canvas canvas, List list) {
        int i11;
        float f11;
        float f12;
        if (list.size() == 0) {
            return;
        }
        int height = view.getHeight();
        m73405h(this.f68708f, height);
        m73429t(this.f68707e, height);
        float fM73427r = m73427r(this.f68707e, height);
        float fM73403f = m73403f(this.f68708f, height);
        this.f68735s.setColor(this.f68711i);
        this.f68736t.setColor(this.f68712j);
        float f13 = this.f68709g;
        int i12 = 0;
        while (i12 < list.size()) {
            canvas.save();
            String str = (String) list.get(i12);
            float fMeasureText = i12 == 1 ? this.f68736t.measureText(str) : this.f68705c.measureText("00");
            if (this.f68703a) {
                RectF rectF = this.f68708f;
                float f14 = ((int) f13) - this.f68709g;
                rectF.left = f14;
                rectF.right = f14 + ((int) fMeasureText) + (r9 * 2);
                if (i12 == 1) {
                    RectF rectF2 = this.f68707e;
                    int i13 = this.f68710h;
                    canvas.drawRoundRect(rectF2, i13, i13, this.f68735s);
                } else {
                    int i14 = this.f68710h;
                    canvas.drawRoundRect(rectF, i14, i14, this.f68704b);
                }
            }
            if (i12 == 1) {
                canvas.translate(0.0f, fM73427r);
                canvas.drawText(str, f13, 0.0f, this.f68736t);
            } else {
                canvas.translate(0.0f, fM73403f);
                if (str.length() == 1) {
                    canvas.drawText(str, (m73402e(this.f68705c) / 2.0f) + f13, 0.0f, this.f68705c);
                } else {
                    canvas.drawText(str, f13, 0.0f, this.f68705c);
                }
            }
            canvas.restore();
            canvas.save();
            canvas.translate(0.0f, fM73403f);
            if (i12 < 2) {
                canvas.drawText(this.f68730n, f13 + fMeasureText + this.f68709g + ((this.f68731o - this.f68705c.measureText(this.f68730n)) / 2.0f), (-fM73403f) / 12.0f, this.f68734r);
                i11 = this.f68709g;
                f11 = fMeasureText + i11;
                f12 = this.f68731o;
            } else {
                float fMeasureText2 = (this.f68733q - this.f68705c.measureText(this.f68732p)) / 2.0f;
                if (i12 != list.size() - 1) {
                    if (this.f68703a) {
                        canvas.drawText(this.f68732p, f13 + fMeasureText + this.f68709g + fMeasureText2, (-fM73403f) / 12.0f, this.f68704b);
                    } else {
                        canvas.drawText(this.f68732p, f13 + fMeasureText + this.f68709g + fMeasureText2, (-fM73403f) / 12.0f, this.f68705c);
                    }
                }
                i11 = this.f68709g;
                f11 = fMeasureText + i11;
                f12 = this.f68733q;
            }
            f13 += f11 + f12 + i11;
            canvas.restore();
            i12++;
        }
    }

    @Override // p774y9.InterfaceC23160b
    /* renamed from: c */
    public int mo73416c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iMeasureText = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str = (String) list.get(i11);
            iMeasureText += (int) (str.length() == 1 ? this.f68705c.measureText("00") : this.f68705c.measureText(str));
        }
        float fMeasureText = this.f68705c.measureText(this.f68732p);
        this.f68733q = Math.max(fMeasureText, (this.f68705c.measureText("22") + (this.f68709g * 2)) / 4.0f);
        float fMax = Math.max(fMeasureText, (this.f68705c.measureText("22") + (this.f68709g * 2)) / 5.0f);
        this.f68731o = fMax;
        return ((int) (iMeasureText + (fMax * 2.0f))) + (((int) this.f68733q) * 2) + (size * 2 * this.f68709g);
    }

    @Override // p774y9.AbstractC23159a, p774y9.InterfaceC23160b
    /* renamed from: d */
    public int mo73401d(List list) {
        return Math.max(((int) Math.abs(m73428s())) + 4, super.mo73401d(list));
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: i */
    public void mo73406i() {
        this.f68734r.setColor(0);
        this.f68735s.setAntiAlias(true);
        this.f68735s.setTextSize(this.f68704b.getTextSize());
        this.f68735s.setStyle(Paint.Style.FILL);
        int i11 = this.f68713k;
        if (i11 > 0) {
            this.f68736t.setTextSize(i11);
        } else {
            this.f68736t.setTextSize(this.f68705c.getTextSize());
        }
        this.f68736t.setAntiAlias(this.f68705c.isAntiAlias());
        this.f68736t.setFakeBoldText(this.f68705c.isFakeBoldText());
        this.f68736t.setTypeface(this.f68705c.getTypeface());
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: j */
    public void mo73407j(Context context, long j11, List list) {
        String[] strArrSplit = AbstractC22946a.m72757a(context, j11, true, true).split(" ");
        String[] strArrSplit2 = strArrSplit.length > 2 ? strArrSplit[strArrSplit.length - 1].split(StringUtils.PROCESS_POSTFIX_DELIMITER) : null;
        list.clear();
        for (int i11 = 0; i11 < strArrSplit.length - 1; i11++) {
            list.add(strArrSplit[i11]);
        }
        if (strArrSplit2 != null) {
            list.addAll(Arrays.asList(strArrSplit2));
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: l */
    public void mo73409l(int i11) {
        super.mo73409l(i11);
        Paint paint = this.f68735s;
        if (paint != null) {
            paint.setColor(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: m */
    public void mo73410m(int i11) {
        super.mo73410m(i11);
        Paint paint = this.f68736t;
        if (paint != null) {
            paint.setColor(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: n */
    public void mo73411n(int i11) {
        super.mo73411n(i11);
        Paint paint = this.f68736t;
        if (paint != null) {
            paint.setTextSize(i11);
        }
    }

    /* renamed from: r */
    public float m73427r(RectF rectF, int i11) {
        Paint.FontMetrics fontMetrics = this.f68736t.getFontMetrics();
        float f11 = fontMetrics.top;
        return (-f11) + fontMetrics.bottom >= ((float) (i11 + (-1))) ? -f11 : rectF.top - f11;
    }

    /* renamed from: s */
    public float m73428s() {
        Paint.FontMetrics fontMetrics = this.f68736t.getFontMetrics();
        return (-fontMetrics.top) + fontMetrics.bottom;
    }

    /* renamed from: t */
    public void m73429t(RectF rectF, int i11) {
        if (rectF == null) {
            return;
        }
        Paint.FontMetrics fontMetrics = this.f68736t.getFontMetrics();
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
}
