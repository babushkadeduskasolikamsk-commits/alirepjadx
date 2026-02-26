package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import p352k2.AbstractC17649d;

/* loaded from: classes3.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: d */
    public ImageFilterView.C1490c f5600d;

    /* renamed from: e */
    public float f5601e;

    /* renamed from: f */
    public float f5602f;

    /* renamed from: g */
    public float f5603g;

    /* renamed from: h */
    public Path f5604h;

    /* renamed from: i */
    public ViewOutlineProvider f5605i;

    /* renamed from: j */
    public RectF f5606j;

    /* renamed from: k */
    public Drawable[] f5607k;

    /* renamed from: l */
    public LayerDrawable f5608l;

    /* renamed from: m */
    public boolean f5609m;

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterButton$a */
    public class C1486a extends ViewOutlineProvider {
        public C1486a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.f5602f) / 2.0f);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterButton$b */
    public class C1487b extends ViewOutlineProvider {
        public C1487b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f5603g);
        }
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5600d = new ImageFilterView.C1490c();
        this.f5601e = 0.0f;
        this.f5602f = 0.0f;
        this.f5603g = Float.NaN;
        this.f5609m = true;
        m6358c(context, attributeSet);
    }

    private void setOverlay(boolean z11) {
        this.f5609m = z11;
    }

    /* renamed from: c */
    public final void m6358c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52331s3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC17649d.f52339t3);
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52355v3) {
                    this.f5601e = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f5609m));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f5607k = drawableArr;
                drawableArr[0] = getDrawable();
                this.f5607k[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f5607k);
                this.f5608l = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f5601e * 255.0f));
                super.setImageDrawable(this.f5608l);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f5600d.f5629f;
    }

    public float getCrossfade() {
        return this.f5601e;
    }

    public float getRound() {
        return this.f5603g;
    }

    public float getRoundPercent() {
        return this.f5602f;
    }

    public float getSaturation() {
        return this.f5600d.f5628e;
    }

    public float getWarmth() {
        return this.f5600d.f5630g;
    }

    public void setBrightness(float f11) {
        ImageFilterView.C1490c c1490c = this.f5600d;
        c1490c.f5627d = f11;
        c1490c.m6364c(this);
    }

    public void setContrast(float f11) {
        ImageFilterView.C1490c c1490c = this.f5600d;
        c1490c.f5629f = f11;
        c1490c.m6364c(this);
    }

    public void setCrossfade(float f11) {
        this.f5601e = f11;
        if (this.f5607k != null) {
            if (!this.f5609m) {
                this.f5608l.getDrawable(0).setAlpha((int) ((1.0f - this.f5601e) * 255.0f));
            }
            this.f5608l.getDrawable(1).setAlpha((int) (this.f5601e * 255.0f));
            super.setImageDrawable(this.f5608l);
        }
    }

    @RequiresApi
    public void setRound(float f11) {
        if (Float.isNaN(f11)) {
            this.f5603g = f11;
            float f12 = this.f5602f;
            this.f5602f = -1.0f;
            setRoundPercent(f12);
            return;
        }
        boolean z11 = this.f5603g != f11;
        this.f5603g = f11;
        if (f11 != 0.0f) {
            if (this.f5604h == null) {
                this.f5604h = new Path();
            }
            if (this.f5606j == null) {
                this.f5606j = new RectF();
            }
            if (this.f5605i == null) {
                C1487b c1487b = new C1487b();
                this.f5605i = c1487b;
                setOutlineProvider(c1487b);
            }
            setClipToOutline(true);
            this.f5606j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f5604h.reset();
            Path path = this.f5604h;
            RectF rectF = this.f5606j;
            float f13 = this.f5603g;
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
        boolean z11 = this.f5602f != f11;
        this.f5602f = f11;
        if (f11 != 0.0f) {
            if (this.f5604h == null) {
                this.f5604h = new Path();
            }
            if (this.f5606j == null) {
                this.f5606j = new RectF();
            }
            if (this.f5605i == null) {
                C1486a c1486a = new C1486a();
                this.f5605i = c1486a;
                setOutlineProvider(c1486a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f5602f) / 2.0f;
            this.f5606j.set(0.0f, 0.0f, width, height);
            this.f5604h.reset();
            this.f5604h.addRoundRect(this.f5606j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z11) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f11) {
        ImageFilterView.C1490c c1490c = this.f5600d;
        c1490c.f5628e = f11;
        c1490c.m6364c(this);
    }

    public void setWarmth(float f11) {
        ImageFilterView.C1490c c1490c = this.f5600d;
        c1490c.f5630g = f11;
        c1490c.m6364c(this);
    }
}
