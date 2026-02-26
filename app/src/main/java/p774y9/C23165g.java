package p774y9;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.List;
import p620t9.AbstractC21817j;
import p737x9.AbstractC22946a;

/* renamed from: y9.g */
/* loaded from: classes4.dex */
public class C23165g extends AbstractC23159a {

    /* renamed from: n */
    public String f68740n;

    /* renamed from: o */
    public float f68741o;

    /* renamed from: p */
    public Paint f68742p;

    /* renamed from: q */
    public Paint f68743q;

    /* renamed from: r */
    public Paint f68744r;

    /* renamed from: s */
    public InterfaceC23160b f68745s;

    /* renamed from: t */
    public boolean f68746t;

    public C23165g(Paint paint, Paint paint2) {
        super(paint, paint2);
        this.f68740n = " ";
        this.f68741o = 0.0f;
        this.f68742p = new Paint();
        this.f68743q = new Paint();
        this.f68744r = new Paint();
        this.f68746t = false;
    }

    /* renamed from: s */
    private float m73430s(RectF rectF, int i11) {
        Paint.FontMetrics fontMetrics = this.f68744r.getFontMetrics();
        float f11 = fontMetrics.top;
        return (-f11) + fontMetrics.bottom >= ((float) (i11 + (-1))) ? -f11 : rectF.top - f11;
    }

    /* renamed from: u */
    private void m73431u(RectF rectF, int i11) {
        if (rectF == null) {
            return;
        }
        Paint.FontMetrics fontMetrics = this.f68744r.getFontMetrics();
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

    @Override // p774y9.InterfaceC23160b
    /* renamed from: b */
    public void mo73415b(View view, Canvas canvas, List list) {
        int i11 = 0;
        if (list.size() != 2) {
            if (list.size() == 3) {
                if (this.f68746t) {
                    view.requestLayout();
                    this.f68746t = false;
                }
                this.f68745s.mo73415b(view, canvas, list);
                view.invalidate();
                return;
            }
            return;
        }
        if (list.size() == 0) {
            return;
        }
        this.f68746t = true;
        int height = view.getHeight();
        m73405h(this.f68708f, height);
        m73431u(this.f68707e, height);
        float fM73430s = m73430s(this.f68707e, height);
        float fM73403f = m73403f(this.f68708f, height);
        this.f68743q.setColor(this.f68711i);
        this.f68744r.setColor(this.f68712j);
        float f11 = this.f68709g;
        while (i11 < list.size()) {
            canvas.save();
            String str = (String) list.get(i11);
            float fMeasureText = i11 == 1 ? this.f68744r.measureText(str) : this.f68705c.measureText("00");
            if (this.f68703a) {
                RectF rectF = this.f68708f;
                float f12 = ((int) f11) - this.f68709g;
                rectF.left = f12;
                rectF.right = f12 + ((int) fMeasureText) + (r9 * 2);
                if (i11 == 1) {
                    RectF rectF2 = this.f68707e;
                    int i12 = this.f68710h;
                    canvas.drawRoundRect(rectF2, i12, i12, this.f68743q);
                } else {
                    int i13 = this.f68710h;
                    canvas.drawRoundRect(rectF, i13, i13, this.f68704b);
                }
            }
            if (i11 == 1) {
                canvas.translate(0.0f, fM73430s);
                canvas.drawText(str, f11, 0.0f, this.f68744r);
            } else {
                canvas.translate(0.0f, fM73403f);
                if (str.length() == 1) {
                    canvas.drawText(str, (m73402e(this.f68705c) / 2.0f) + f11, 0.0f, this.f68705c);
                } else {
                    canvas.drawText(str, f11, 0.0f, this.f68705c);
                }
            }
            canvas.restore();
            canvas.save();
            canvas.translate(0.0f, fM73403f);
            canvas.drawText(this.f68740n, f11 + fMeasureText + this.f68709g + ((this.f68741o - this.f68705c.measureText(this.f68740n)) / 2.0f), (-fM73403f) / 12.0f, this.f68742p);
            int i14 = this.f68709g;
            f11 += fMeasureText + i14 + this.f68741o + i14;
            canvas.restore();
            i11++;
        }
    }

    @Override // p774y9.InterfaceC23160b
    /* renamed from: c */
    public int mo73416c(List list) {
        if (list.size() != 2) {
            if (list.size() == 3) {
                return this.f68745s.mo73416c(list);
            }
            return 0;
        }
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iMeasureText = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str = (String) list.get(i11);
            iMeasureText += (int) (str.length() == 1 ? this.f68705c.measureText("00") : this.f68705c.measureText(str));
        }
        float fMax = Math.max(this.f68705c.measureText(this.f68740n), (this.f68705c.measureText("22") + (this.f68709g * 2)) / 5.0f);
        this.f68741o = fMax;
        return ((int) (iMeasureText + (fMax * 2.0f))) + (size * 2 * this.f68709g);
    }

    @Override // p774y9.AbstractC23159a, p774y9.InterfaceC23160b
    /* renamed from: d */
    public int mo73401d(List list) {
        return Math.max(((int) Math.abs(m73433t())) + 4, super.mo73401d(list));
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: i */
    public void mo73406i() {
        this.f68742p.setColor(0);
        this.f68743q.setAntiAlias(true);
        this.f68743q.setTextSize(this.f68704b.getTextSize());
        this.f68743q.setStyle(Paint.Style.FILL);
        int i11 = this.f68713k;
        if (i11 > 0) {
            this.f68744r.setTextSize(i11);
        } else {
            this.f68744r.setTextSize(this.f68705c.getTextSize());
        }
        this.f68744r.setAntiAlias(this.f68705c.isAntiAlias());
        this.f68744r.setFakeBoldText(this.f68705c.isFakeBoldText());
        this.f68744r.setTypeface(this.f68705c.getTypeface());
        this.f68745s = C23161c.m73417a(this.f68705c, this.f68704b).m73426j(0).m73424h(this.f68703a).m73419c(this.f68710h).m73423g(this.f68709g).m73418b();
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: j */
    public void mo73407j(Context context, long j11, List list) throws NumberFormatException {
        String[] strArrSplit = AbstractC22946a.m72757a(context, j11, true, true).split(" ");
        if (m73432r(strArrSplit)) {
            String[] strArrSplit2 = strArrSplit.length > 2 ? strArrSplit[strArrSplit.length - 1].split(StringUtils.PROCESS_POSTFIX_DELIMITER) : null;
            long j12 = Long.parseLong(strArrSplit[0]);
            if (Long.parseLong(strArrSplit[0]) < 1) {
                if (strArrSplit2 != null) {
                    list.clear();
                    list.addAll(Arrays.asList(strArrSplit2));
                    return;
                }
                return;
            }
            if (j12 == 1) {
                strArrSplit[1] = context.getString(AbstractC21817j.f64460d);
            }
            strArrSplit[0] = String.valueOf(j12 + 1);
            list.clear();
            for (int i11 = 0; i11 < strArrSplit.length - 1; i11++) {
                list.add(strArrSplit[i11]);
            }
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: k */
    public void mo73408k(int i11) {
        super.mo73408k(i11);
        InterfaceC23160b interfaceC23160b = this.f68745s;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73408k(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: l */
    public void mo73409l(int i11) {
        super.mo73409l(i11);
        Paint paint = this.f68743q;
        if (paint != null) {
            paint.setColor(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: m */
    public void mo73410m(int i11) {
        super.mo73410m(i11);
        Paint paint = this.f68744r;
        if (paint != null) {
            paint.setColor(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: n */
    public void mo73411n(int i11) {
        super.mo73411n(i11);
        Paint paint = this.f68744r;
        if (paint != null) {
            paint.setTextSize(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: o */
    public void mo73412o(int i11) {
        super.mo73412o(i11);
        InterfaceC23160b interfaceC23160b = this.f68745s;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73412o(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: p */
    public void mo73413p(boolean z11) {
        super.mo73413p(z11);
        InterfaceC23160b interfaceC23160b = this.f68745s;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73413p(z11);
        }
    }

    /* renamed from: r */
    public final boolean m73432r(String[] strArr) {
        return (strArr == null || strArr.length == 0) ? false : true;
    }

    /* renamed from: t */
    public float m73433t() {
        Paint.FontMetrics fontMetrics = this.f68744r.getFontMetrics();
        return (-fontMetrics.top) + fontMetrics.bottom;
    }
}
