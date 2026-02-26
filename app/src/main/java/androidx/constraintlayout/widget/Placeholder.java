package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.KotlinVersion;
import p352k2.AbstractC17649d;

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: a */
    public int f5783a;

    /* renamed from: b */
    public View f5784b;

    /* renamed from: c */
    public int f5785c;

    public Placeholder(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5783a = -1;
        this.f5784b = null;
        this.f5785c = 4;
        m6421a(attributeSet);
    }

    /* renamed from: a */
    public final void m6421a(AttributeSet attributeSet) {
        super.setVisibility(this.f5785c);
        this.f5783a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52095N2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52102O2) {
                    this.f5783a = typedArrayObtainStyledAttributes.getResourceId(index, this.f5783a);
                } else if (index == AbstractC17649d.f52109P2) {
                    this.f5785c = typedArrayObtainStyledAttributes.getInt(index, this.f5785c);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public void m6422b(ConstraintLayout constraintLayout) {
        if (this.f5784b == null) {
            return;
        }
        ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) getLayoutParams();
        ConstraintLayout.C1493b c1493b2 = (ConstraintLayout.C1493b) this.f5784b.getLayoutParams();
        c1493b2.f5746n0.m6088X0(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B = c1493b.f5746n0.m6043B();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviourM6043B != dimensionBehaviour) {
            c1493b.f5746n0.m6090Y0(c1493b2.f5746n0.m6081U());
        }
        if (c1493b.f5746n0.m6075R() != dimensionBehaviour) {
            c1493b.f5746n0.m6145z0(c1493b2.f5746n0.m6142y());
        }
        c1493b2.f5746n0.m6088X0(8);
    }

    /* renamed from: c */
    public void m6423c(ConstraintLayout constraintLayout) {
        if (this.f5783a == -1 && !isInEditMode()) {
            setVisibility(this.f5785c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f5783a);
        this.f5784b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.C1493b) viewFindViewById.getLayoutParams()).f5722b0 = true;
            this.f5784b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f5784b;
    }

    public int getEmptyVisibility() {
        return this.f5785c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(KotlinVersion.MAX_COMPONENT_VALUE, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds(WVUtils.URL_DATA_CHAR, 0, 1, rect);
            canvas.drawText(WVUtils.URL_DATA_CHAR, ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i11) {
        View viewFindViewById;
        if (this.f5783a == i11) {
            return;
        }
        View view = this.f5784b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.C1493b) this.f5784b.getLayoutParams()).f5722b0 = false;
            this.f5784b = null;
        }
        this.f5783a = i11;
        if (i11 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i11)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i11) {
        this.f5785c = i11;
    }
}
