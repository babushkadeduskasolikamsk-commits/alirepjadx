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

/* renamed from: y9.h */
/* loaded from: classes4.dex */
public class C23166h extends AbstractC23159a {

    /* renamed from: n */
    public String f68747n;

    /* renamed from: o */
    public float f68748o;

    public C23166h(Paint paint, Paint paint2) {
        super(paint, paint2);
        this.f68747n = StringUtils.PROCESS_POSTFIX_DELIMITER;
        this.f68748o = 0.0f;
    }

    @Override // p774y9.InterfaceC23160b
    /* renamed from: b */
    public void mo73415b(View view, Canvas canvas, List list) {
        if (list.size() == 0) {
            return;
        }
        int height = view.getHeight();
        m73405h(this.f68708f, height);
        float fM73403f = m73403f(this.f68708f, height);
        float f11 = this.f68709g;
        for (int i11 = 0; i11 < list.size(); i11++) {
            canvas.save();
            String str = (String) list.get(i11);
            float fMeasureText = this.f68705c.measureText(str);
            float fMeasureText2 = (this.f68748o - this.f68705c.measureText(this.f68747n)) / 2.0f;
            if (this.f68703a) {
                RectF rectF = this.f68708f;
                float f12 = ((int) f11) - this.f68709g;
                rectF.left = f12;
                rectF.right = f12 + ((int) fMeasureText) + (r7 * 2);
                int i12 = this.f68710h;
                canvas.drawRoundRect(rectF, i12, i12, this.f68704b);
            }
            canvas.translate(0.0f, fM73403f);
            canvas.drawText(str, f11, 0.0f, this.f68705c);
            if (i11 != list.size() - 1) {
                if (this.f68703a) {
                    canvas.drawText(this.f68747n, f11 + fMeasureText + this.f68709g + fMeasureText2, (-fM73403f) / 12.0f, this.f68704b);
                } else {
                    canvas.drawText(this.f68747n, f11 + fMeasureText + this.f68709g + fMeasureText2, (-fM73403f) / 12.0f, this.f68705c);
                }
            }
            int i13 = this.f68709g;
            f11 += fMeasureText + i13 + this.f68748o + i13;
            canvas.restore();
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
            iMeasureText += (int) this.f68705c.measureText((String) list.get(i11));
        }
        float fMax = Math.max(this.f68705c.measureText(this.f68747n), (this.f68705c.measureText("22") + (this.f68709g * 2)) / 4.0f);
        this.f68748o = fMax;
        return iMeasureText + ((size - 1) * ((int) fMax)) + (size * 2 * this.f68709g);
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: j */
    public void mo73407j(Context context, long j11, List list) {
        String[] strArrSplit = AbstractC22946a.m72757a(context, j11, false, true).split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        list.clear();
        list.addAll(Arrays.asList(strArrSplit));
    }
}
