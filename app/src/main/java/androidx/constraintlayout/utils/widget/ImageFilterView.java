package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageView;
import p352k2.AbstractC17649d;

/* loaded from: classes3.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: d */
    public C1490c f5612d;

    /* renamed from: e */
    public boolean f5613e;

    /* renamed from: f */
    public float f5614f;

    /* renamed from: g */
    public float f5615g;

    /* renamed from: h */
    public float f5616h;

    /* renamed from: i */
    public Path f5617i;

    /* renamed from: j */
    public ViewOutlineProvider f5618j;

    /* renamed from: k */
    public RectF f5619k;

    /* renamed from: l */
    public Drawable[] f5620l;

    /* renamed from: m */
    public LayerDrawable f5621m;

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$a */
    public class C1488a extends ViewOutlineProvider {
        public C1488a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), (Math.min(r3, r4) * ImageFilterView.this.f5615g) / 2.0f);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$b */
    public class C1489b extends ViewOutlineProvider {
        public C1489b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f5616h);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$c */
    public static class C1490c {

        /* renamed from: a */
        public float[] f5624a = new float[20];

        /* renamed from: b */
        public ColorMatrix f5625b = new ColorMatrix();

        /* renamed from: c */
        public ColorMatrix f5626c = new ColorMatrix();

        /* renamed from: d */
        public float f5627d = 1.0f;

        /* renamed from: e */
        public float f5628e = 1.0f;

        /* renamed from: f */
        public float f5629f = 1.0f;

        /* renamed from: g */
        public float f5630g = 1.0f;

        /* renamed from: a */
        public final void m6362a(float f11) {
            float[] fArr = this.f5624a;
            fArr[0] = f11;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f11;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f11;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* renamed from: b */
        public final void m6363b(float f11) {
            float f12 = 1.0f - f11;
            float f13 = 0.2999f * f12;
            float f14 = 0.587f * f12;
            float f15 = f12 * 0.114f;
            float[] fArr = this.f5624a;
            fArr[0] = f13 + f11;
            fArr[1] = f14;
            fArr[2] = f15;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f13;
            fArr[6] = f14 + f11;
            fArr[7] = f15;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f13;
            fArr[11] = f14;
            fArr[12] = f15 + f11;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* renamed from: c */
        public void m6364c(ImageView imageView) {
            boolean z11;
            this.f5625b.reset();
            float f11 = this.f5628e;
            boolean z12 = true;
            if (f11 != 1.0f) {
                m6363b(f11);
                this.f5625b.set(this.f5624a);
                z11 = true;
            } else {
                z11 = false;
            }
            float f12 = this.f5629f;
            if (f12 != 1.0f) {
                this.f5626c.setScale(f12, f12, f12, 1.0f);
                this.f5625b.postConcat(this.f5626c);
                z11 = true;
            }
            float f13 = this.f5630g;
            if (f13 != 1.0f) {
                m6365d(f13);
                this.f5626c.set(this.f5624a);
                this.f5625b.postConcat(this.f5626c);
                z11 = true;
            }
            float f14 = this.f5627d;
            if (f14 != 1.0f) {
                m6362a(f14);
                this.f5626c.set(this.f5624a);
                this.f5625b.postConcat(this.f5626c);
            } else {
                z12 = z11;
            }
            if (z12) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f5625b));
            } else {
                imageView.clearColorFilter();
            }
        }

        /* renamed from: d */
        public final void m6365d(float f11) {
            float fLog;
            float fPow;
            if (f11 <= 0.0f) {
                f11 = 0.01f;
            }
            float f12 = (5000.0f / f11) / 100.0f;
            if (f12 > 66.0f) {
                double d11 = f12 - 60.0f;
                fPow = ((float) Math.pow(d11, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d11, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f12)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            float fLog2 = f12 < 66.0f ? f12 > 19.0f ? (((float) Math.log(f12 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            float[] fArr = this.f5624a;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5612d = new C1490c();
        this.f5613e = true;
        this.f5614f = 0.0f;
        this.f5615g = 0.0f;
        this.f5616h = Float.NaN;
        m6361e(context, attributeSet);
    }

    /* renamed from: e */
    private void m6361e(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52331s3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC17649d.f52339t3);
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52355v3) {
                    this.f5614f = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == AbstractC17649d.f51993A3) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == AbstractC17649d.f52387z3) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == AbstractC17649d.f52347u3) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == AbstractC17649d.f52371x3) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == AbstractC17649d.f52379y3) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == AbstractC17649d.f52363w3) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f5613e));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f5620l = drawableArr;
                drawableArr[0] = getDrawable();
                this.f5620l[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f5620l);
                this.f5621m = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f5614f * 255.0f));
                super.setImageDrawable(this.f5621m);
            }
        }
    }

    private void setOverlay(boolean z11) {
        this.f5613e = z11;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f5612d.f5627d;
    }

    public float getContrast() {
        return this.f5612d.f5629f;
    }

    public float getCrossfade() {
        return this.f5614f;
    }

    public float getRound() {
        return this.f5616h;
    }

    public float getRoundPercent() {
        return this.f5615g;
    }

    public float getSaturation() {
        return this.f5612d.f5628e;
    }

    public float getWarmth() {
        return this.f5612d.f5630g;
    }

    public void setBrightness(float f11) {
        C1490c c1490c = this.f5612d;
        c1490c.f5627d = f11;
        c1490c.m6364c(this);
    }

    public void setContrast(float f11) {
        C1490c c1490c = this.f5612d;
        c1490c.f5629f = f11;
        c1490c.m6364c(this);
    }

    public void setCrossfade(float f11) {
        this.f5614f = f11;
        if (this.f5620l != null) {
            if (!this.f5613e) {
                this.f5621m.getDrawable(0).setAlpha((int) ((1.0f - this.f5614f) * 255.0f));
            }
            this.f5621m.getDrawable(1).setAlpha((int) (this.f5614f * 255.0f));
            super.setImageDrawable(this.f5621m);
        }
    }

    @RequiresApi
    public void setRound(float f11) {
        if (Float.isNaN(f11)) {
            this.f5616h = f11;
            float f12 = this.f5615g;
            this.f5615g = -1.0f;
            setRoundPercent(f12);
            return;
        }
        boolean z11 = this.f5616h != f11;
        this.f5616h = f11;
        if (f11 != 0.0f) {
            if (this.f5617i == null) {
                this.f5617i = new Path();
            }
            if (this.f5619k == null) {
                this.f5619k = new RectF();
            }
            if (this.f5618j == null) {
                C1489b c1489b = new C1489b();
                this.f5618j = c1489b;
                setOutlineProvider(c1489b);
            }
            setClipToOutline(true);
            this.f5619k.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f5617i.reset();
            Path path = this.f5617i;
            RectF rectF = this.f5619k;
            float f13 = this.f5616h;
            path.addRoundRect(rectF, f13, f13, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z11) {
            invalidateOutline();
        }
    }

    @RequiresApi
    public void setRoundPercent(float f11) {
        boolean z11 = this.f5615g != f11;
        this.f5615g = f11;
        if (f11 != 0.0f) {
            if (this.f5617i == null) {
                this.f5617i = new Path();
            }
            if (this.f5619k == null) {
                this.f5619k = new RectF();
            }
            if (this.f5618j == null) {
                C1488a c1488a = new C1488a();
                this.f5618j = c1488a;
                setOutlineProvider(c1488a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f5615g) / 2.0f;
            this.f5619k.set(0.0f, 0.0f, width, height);
            this.f5617i.reset();
            this.f5617i.addRoundRect(this.f5619k, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z11) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f11) {
        C1490c c1490c = this.f5612d;
        c1490c.f5628e = f11;
        c1490c.m6364c(this);
    }

    public void setWarmth(float f11) {
        C1490c c1490c = this.f5612d;
        c1490c.f5630g = f11;
        c1490c.m6364c(this);
    }
}
