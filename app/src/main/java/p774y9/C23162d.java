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

/* renamed from: y9.d */
/* loaded from: classes4.dex */
public class C23162d extends C23163e {

    /* renamed from: w */
    public static int f68726w = 100;

    /* renamed from: x */
    public static int f68727x = 101;

    /* renamed from: u */
    public Paint f68728u;

    /* renamed from: v */
    public int f68729v;

    public C23162d(Paint paint, Paint paint2) {
        super(paint, paint2);
        this.f68728u = new Paint();
        this.f68729v = 100;
    }

    @Override // p774y9.C23163e, p774y9.InterfaceC23160b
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
                if (i12 == 1 && this.f68729v == f68726w) {
                    RectF rectF2 = this.f68707e;
                    int i13 = this.f68710h;
                    canvas.drawRoundRect(rectF2, i13, i13, this.f68735s);
                } else {
                    int i14 = this.f68710h;
                    canvas.drawRoundRect(rectF, i14, i14, this.f68704b);
                }
            }
            if (i12 == 1 && this.f68729v == f68726w) {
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
            if (i12 >= 2 || this.f68729v != f68726w) {
                float fMeasureText2 = (this.f68733q - this.f68705c.measureText(this.f68732p)) / 2.0f;
                if (i12 != list.size() - 1) {
                    canvas.drawText(this.f68732p, f13 + fMeasureText + this.f68709g + fMeasureText2, (-fM73403f) / 12.0f, this.f68728u);
                }
                i11 = this.f68709g;
                f11 = fMeasureText + i11;
                f12 = this.f68733q;
            } else {
                canvas.drawText(this.f68730n, f13 + fMeasureText + this.f68709g + ((this.f68731o - this.f68705c.measureText(this.f68730n)) / 2.0f), (-fM73403f) / 12.0f, this.f68734r);
                i11 = this.f68709g;
                f11 = fMeasureText + i11;
                f12 = this.f68731o;
            }
            f13 += f11 + f12 + i11;
            canvas.restore();
            i12++;
        }
    }

    @Override // p774y9.C23163e, p774y9.AbstractC23159a
    /* renamed from: i */
    public void mo73406i() {
        super.mo73406i();
        this.f68728u.setColor(this.f68714l);
        this.f68728u.setTextSize(this.f68713k);
        this.f68728u.setAntiAlias(true);
    }

    @Override // p774y9.C23163e, p774y9.AbstractC23159a
    /* renamed from: j */
    public void mo73407j(Context context, long j11, List list) {
        String[] strArrSplit;
        String strM72758b = AbstractC22946a.m72758b(context, j11, true, true);
        String[] strArrSplit2 = strM72758b.split(" ");
        if (strArrSplit2.length > 2) {
            strArrSplit = strArrSplit2[strArrSplit2.length - 1].split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            this.f68729v = f68726w;
        } else {
            strArrSplit = strM72758b.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            this.f68729v = f68727x;
        }
        list.clear();
        for (int i11 = 0; i11 < strArrSplit2.length - 1; i11++) {
            list.add(strArrSplit2[i11]);
        }
        if (strArrSplit != null) {
            list.addAll(Arrays.asList(strArrSplit));
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: q */
    public void mo73414q(int i11) {
        this.f68714l = i11;
        this.f68728u.setColor(i11);
        this.f68728u.setTextSize(this.f68713k);
        this.f68728u.setAntiAlias(true);
    }
}
