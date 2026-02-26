package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import kotlin.KotlinVersion;
import p352k2.AbstractC17649d;

/* loaded from: classes3.dex */
public class MockView extends View {

    /* renamed from: a */
    public Paint f5631a;

    /* renamed from: b */
    public Paint f5632b;

    /* renamed from: c */
    public Paint f5633c;

    /* renamed from: d */
    public boolean f5634d;

    /* renamed from: e */
    public boolean f5635e;

    /* renamed from: f */
    public String f5636f;

    /* renamed from: g */
    public Rect f5637g;

    /* renamed from: h */
    public int f5638h;

    /* renamed from: i */
    public int f5639i;

    /* renamed from: j */
    public int f5640j;

    /* renamed from: k */
    public int f5641k;

    public MockView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5631a = new Paint();
        this.f5632b = new Paint();
        this.f5633c = new Paint();
        this.f5634d = true;
        this.f5635e = true;
        this.f5636f = null;
        this.f5637g = new Rect();
        this.f5638h = Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, 0, 0, 0);
        this.f5639i = Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, 200, 200, 200);
        this.f5640j = Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, 50, 50, 50);
        this.f5641k = 4;
        m6366a(context, attributeSet);
    }

    /* renamed from: a */
    private void m6366a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52118Q4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52132S4) {
                    this.f5636f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == AbstractC17649d.f52153V4) {
                    this.f5634d = typedArrayObtainStyledAttributes.getBoolean(index, this.f5634d);
                } else if (index == AbstractC17649d.f52125R4) {
                    this.f5638h = typedArrayObtainStyledAttributes.getColor(index, this.f5638h);
                } else if (index == AbstractC17649d.f52139T4) {
                    this.f5640j = typedArrayObtainStyledAttributes.getColor(index, this.f5640j);
                } else if (index == AbstractC17649d.f52146U4) {
                    this.f5639i = typedArrayObtainStyledAttributes.getColor(index, this.f5639i);
                } else if (index == AbstractC17649d.f52160W4) {
                    this.f5635e = typedArrayObtainStyledAttributes.getBoolean(index, this.f5635e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f5636f == null) {
            try {
                this.f5636f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f5631a.setColor(this.f5638h);
        this.f5631a.setAntiAlias(true);
        this.f5632b.setColor(this.f5639i);
        this.f5632b.setAntiAlias(true);
        this.f5633c.setColor(this.f5640j);
        this.f5641k = Math.round(this.f5641k * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f5634d) {
            width--;
            height--;
            float f11 = width;
            float f12 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f11, f12, this.f5631a);
            canvas2.drawLine(0.0f, f12, f11, 0.0f, this.f5631a);
            canvas2.drawLine(0.0f, 0.0f, f11, 0.0f, this.f5631a);
            canvas2.drawLine(f11, 0.0f, f11, f12, this.f5631a);
            canvas2.drawLine(f11, f12, 0.0f, f12, this.f5631a);
            canvas2.drawLine(0.0f, f12, 0.0f, 0.0f, this.f5631a);
        } else {
            canvas2 = canvas;
        }
        String str = this.f5636f;
        if (str == null || !this.f5635e) {
            return;
        }
        this.f5632b.getTextBounds(str, 0, str.length(), this.f5637g);
        float fWidth = (width - this.f5637g.width()) / 2.0f;
        float fHeight = ((height - this.f5637g.height()) / 2.0f) + this.f5637g.height();
        this.f5637g.offset((int) fWidth, (int) fHeight);
        Rect rect = this.f5637g;
        int i11 = rect.left;
        int i12 = this.f5641k;
        rect.set(i11 - i12, rect.top - i12, rect.right + i12, rect.bottom + i12);
        canvas2.drawRect(this.f5637g, this.f5633c);
        canvas2.drawText(this.f5636f, fWidth, fHeight, this.f5632b);
    }
}
