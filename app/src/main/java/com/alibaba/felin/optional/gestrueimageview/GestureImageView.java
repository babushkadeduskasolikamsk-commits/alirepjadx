package com.alibaba.felin.optional.gestrueimageview;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinVersion;
import ua.C22064b;
import ua.InterfaceC22063a;
import ua.InterfaceC22068f;
import ua.ViewOnTouchListenerC22069g;

/* loaded from: classes4.dex */
public class GestureImageView extends RemoteImageView {

    /* renamed from: A0 */
    public int f15747A0;

    /* renamed from: B0 */
    public int f15748B0;

    /* renamed from: C0 */
    public int f15749C0;

    /* renamed from: D0 */
    public ColorFilter f15750D0;

    /* renamed from: E0 */
    public int f15751E0;

    /* renamed from: F0 */
    public int f15752F0;

    /* renamed from: G0 */
    public ViewOnTouchListenerC22069g f15753G0;

    /* renamed from: H0 */
    public View.OnTouchListener f15754H0;

    /* renamed from: I0 */
    public View.OnClickListener f15755I0;

    /* renamed from: L */
    public final Semaphore f15756L;

    /* renamed from: M */
    public C22064b f15757M;

    /* renamed from: N */
    public Drawable f15758N;

    /* renamed from: O */
    public float f15759O;

    /* renamed from: P */
    public float f15760P;

    /* renamed from: Q */
    public boolean f15761Q;

    /* renamed from: R */
    public float f15762R;

    /* renamed from: S */
    public float f15763S;

    /* renamed from: V */
    public float f15764V;

    /* renamed from: W */
    public float f15765W;

    /* renamed from: c0 */
    public float f15766c0;

    /* renamed from: k0 */
    public float f15767k0;

    /* renamed from: p0 */
    public float f15768p0;

    /* renamed from: q0 */
    public float f15769q0;

    /* renamed from: r0 */
    public float f15770r0;

    /* renamed from: s0 */
    public float f15771s0;

    /* renamed from: t0 */
    public Float f15772t0;

    /* renamed from: u0 */
    public Float f15773u0;

    /* renamed from: v0 */
    public int f15774v0;

    /* renamed from: w0 */
    public int f15775w0;

    /* renamed from: x0 */
    public int f15776x0;

    /* renamed from: y0 */
    public boolean f15777y0;

    /* renamed from: z0 */
    public boolean f15778z0;

    /* renamed from: com.alibaba.felin.optional.gestrueimageview.GestureImageView$a */
    public class ViewOnTouchListenerC4449a implements View.OnTouchListener {
        public ViewOnTouchListenerC4449a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (GestureImageView.this.f15754H0 != null) {
                GestureImageView.this.f15754H0.onTouch(view, motionEvent);
            }
            return GestureImageView.this.f15753G0.onTouch(view, motionEvent);
        }
    }

    /* renamed from: com.alibaba.felin.optional.gestrueimageview.GestureImageView$b */
    public static /* synthetic */ class C4450b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15780a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f15780a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15780a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15780a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.gestrueimageview.GestureImageView$c */
    public interface InterfaceC4451c {
    }

    public GestureImageView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet);
        this.f14054n = R.drawable.ic_menu_gallery;
    }

    /* renamed from: A */
    public boolean m18669A() {
        Bitmap bitmap;
        Drawable drawable = this.f15758N;
        if (drawable == null || !(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null) {
            return false;
        }
        return bitmap.isRecycled();
    }

    /* renamed from: B */
    public void m18670B() {
        Drawable drawable;
        if (this.f15777y0 && (drawable = this.f15758N) != null && (drawable instanceof BitmapDrawable)) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: C */
    public void m18671C() {
        postInvalidate();
    }

    /* renamed from: D */
    public void m18672D() {
        this.f15759O = this.f15770r0;
        this.f15760P = this.f15771s0;
        this.f15762R = this.f15763S;
        m18671C();
    }

    /* renamed from: E */
    public void m18673E(float f11, float f12) {
        this.f15759O = f11;
        this.f15760P = f12;
    }

    /* renamed from: F */
    public void m18674F(int i11, int i12, int i13) {
        if (this.f15751E0 != i13) {
            this.f15761Q = false;
            this.f15751E0 = i13;
        }
        if (this.f15758N == null || this.f15761Q) {
            return;
        }
        int imageWidth = getImageWidth();
        int imageHeight = getImageHeight();
        this.f15774v0 = Math.round(imageWidth / 2.0f);
        this.f15775w0 = Math.round(imageHeight / 2.0f);
        int paddingLeft = i11 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i12 - (getPaddingTop() + getPaddingBottom());
        m18678w(imageWidth, imageHeight, paddingLeft, paddingTop);
        if (this.f15763S <= 0.0f) {
            m18679x(imageWidth, imageHeight, paddingLeft, paddingTop);
        }
        this.f15762R = this.f15763S;
        float f11 = paddingLeft / 2.0f;
        this.f15770r0 = f11;
        this.f15771s0 = paddingTop / 2.0f;
        Float f12 = this.f15772t0;
        if (f12 == null) {
            this.f15759O = f11;
        } else {
            this.f15759O = f12.floatValue();
        }
        Float f13 = this.f15773u0;
        if (f13 == null) {
            this.f15760P = this.f15771s0;
        } else {
            this.f15760P = f13.floatValue();
        }
        ViewOnTouchListenerC22069g viewOnTouchListenerC22069g = new ViewOnTouchListenerC22069g(this, paddingLeft, paddingTop);
        this.f15753G0 = viewOnTouchListenerC22069g;
        viewOnTouchListenerC22069g.m70377v(this.f15766c0 * Math.min(this.f15767k0, this.f15768p0));
        this.f15753G0.m70376u(this.f15765W * this.f15763S);
        this.f15753G0.m70374s(this.f15767k0);
        this.f15753G0.m70375t(this.f15768p0);
        this.f15753G0.m70373r(paddingLeft);
        this.f15753G0.m70372q(paddingTop);
        this.f15753G0.m70378w(this.f15755I0);
        Drawable drawable = this.f15758N;
        int i14 = this.f15774v0;
        int i15 = this.f15775w0;
        drawable.setBounds(-i14, -i15, i14, i15);
        super.setOnTouchListener(new ViewOnTouchListenerC4449a());
        this.f15761Q = true;
    }

    /* renamed from: G */
    public boolean m18675G(long j11) {
        return this.f15756L.tryAcquire(j11, TimeUnit.MILLISECONDS);
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    /* renamed from: d */
    public RequestParams mo17329d(String str) {
        return super.mo17329d(str).m17258j();
    }

    public float getCenterX() {
        return this.f15770r0;
    }

    public float getCenterY() {
        return this.f15771s0;
    }

    public Drawable getDefaultImageDrawable() {
        Drawable drawable = this.f14059s;
        return drawable == null ? getContext().getDrawable(RemoteImageView.f14034F) : drawable;
    }

    public int getDeviceOrientation() {
        return this.f15751E0;
    }

    @Override // android.widget.ImageView
    public Drawable getDrawable() {
        return this.f15758N;
    }

    public InterfaceC22068f getGestureImageViewListener() {
        return null;
    }

    public int getImageHeight() {
        Drawable drawable = this.f15758N;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
        return super.getImageMatrix();
    }

    public int getImageWidth() {
        Drawable drawable = this.f15758N;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 0;
    }

    public float getImageX() {
        return this.f15759O;
    }

    public float getImageY() {
        return this.f15760P;
    }

    public float getScale() {
        return this.f15762R;
    }

    public int getScaledHeight() {
        return Math.round(getImageHeight() * getScale());
    }

    public int getScaledWidth() {
        return Math.round(getImageWidth() * getScale());
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        C22064b c22064b = new C22064b(this, "GestureImageViewAnimator");
        this.f15757M = c22064b;
        c22064b.start();
        int i11 = this.f15776x0;
        if (i11 >= 0 && this.f15758N == null) {
            setImageResource(i11);
        }
        super.onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
        return super.onCreateDrawableState(i11);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        C22064b c22064b = this.f15757M;
        if (c22064b != null) {
            c22064b.m70348c();
        }
        if (this.f15777y0 && this.f15758N != null && !m18669A()) {
            m18670B();
            this.f15758N = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f15761Q) {
            if (this.f15758N != null && !m18669A()) {
                canvas.save();
                float f11 = this.f15764V * this.f15762R;
                canvas.translate(this.f15759O, this.f15760P);
                float f12 = this.f15769q0;
                if (f12 != 0.0f) {
                    canvas.rotate(f12);
                }
                if (f11 != 1.0f) {
                    canvas.scale(f11, f11);
                }
                try {
                    this.f15758N.draw(canvas);
                } catch (Throwable unused) {
                }
                Drawable drawable = this.f15758N;
                if (drawable instanceof TransitionDrawable) {
                    ((TransitionDrawable) drawable).startTransition(200);
                }
                canvas.restore();
            }
            if (this.f15756L.availablePermits() <= 0) {
                this.f15756L.release();
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11 || !this.f15761Q) {
            m18674F(this.f15748B0, this.f15747A0, getResources().getConfiguration().orientation);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f15758N == null) {
            this.f15747A0 = View.MeasureSpec.getSize(i12);
            this.f15748B0 = View.MeasureSpec.getSize(i11);
        } else if (getResources().getConfiguration().orientation == 2) {
            this.f15747A0 = View.MeasureSpec.getSize(i12);
            if (getLayoutParams().width == -2) {
                this.f15748B0 = Math.round(this.f15747A0 * (getImageWidth() / getImageHeight()));
            } else {
                this.f15748B0 = View.MeasureSpec.getSize(i11);
            }
        } else {
            this.f15748B0 = View.MeasureSpec.getSize(i11);
            if (getLayoutParams().height == -2) {
                this.f15747A0 = Math.round(this.f15748B0 * (getImageHeight() / getImageWidth()));
            } else {
                this.f15747A0 = View.MeasureSpec.getSize(i12);
            }
        }
        setMeasuredDimension(this.f15748B0, this.f15747A0);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z11) {
        if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
        super.setAdjustViewBounds(z11);
    }

    @Override // android.widget.ImageView
    public void setAlpha(int i11) {
        this.f15749C0 = i11;
        Drawable drawable = this.f15758N;
        if (drawable != null) {
            drawable.setAlpha(i11);
        }
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15750D0 = colorFilter;
        Drawable drawable = this.f15758N;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f15758N = new BitmapDrawable(getResources(), bitmap);
        m18680y();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        Drawable drawable2 = this.f15758N;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        if (drawable != null) {
            this.f15758N = drawable.getConstantState().newDrawable().mutate();
        }
        m18680y();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageLevel(int i11) {
        if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
        super.setImageLevel(i11);
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        if (this.f15758N != null) {
            m18670B();
        }
        if (i11 >= 0) {
            this.f15776x0 = i11;
            setImageDrawable(getContext().getResources().getDrawable(i11));
        }
    }

    @Override // android.widget.ImageView
    public void setImageState(int[] iArr, boolean z11) {
        if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setImageURI(android.net.Uri r11) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = "content"
            java.lang.String r1 = r11.getScheme()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L9f
            java.lang.String r0 = "orientation"
            java.lang.String[] r3 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L9a
            android.content.Context r0 = r10.getContext()     // Catch: java.lang.Exception -> L9a
            android.content.ContentResolver r1 = r0.getContentResolver()     // Catch: java.lang.Exception -> L9a
            r5 = 0
            r6 = 0
            r4 = 0
            r2 = r11
            android.database.Cursor r11 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L9b
            if (r11 == 0) goto L37
            boolean r0 = r11.moveToFirst()     // Catch: java.lang.Exception -> L9b
            if (r0 == 0) goto L37
            r0 = 0
            r0 = r3[r0]     // Catch: java.lang.Exception -> L9b
            int r0 = r11.getColumnIndex(r0)     // Catch: java.lang.Exception -> L9b
            int r0 = r11.getInt(r0)     // Catch: java.lang.Exception -> L9b
            r10.f15752F0 = r0     // Catch: java.lang.Exception -> L9b
        L37:
            r1 = 0
            android.content.Context r0 = r10.getContext()     // Catch: java.lang.Throwable -> L76
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L76
            java.io.InputStream r1 = r0.openInputStream(r2)     // Catch: java.lang.Throwable -> L76
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeStream(r1)     // Catch: java.lang.Throwable -> L76
            int r0 = r10.f15752F0     // Catch: java.lang.Throwable -> L76
            if (r0 == 0) goto L78
            android.graphics.Matrix r8 = new android.graphics.Matrix     // Catch: java.lang.Throwable -> L76
            r8.<init>()     // Catch: java.lang.Throwable -> L76
            int r0 = r10.f15752F0     // Catch: java.lang.Throwable -> L76
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L76
            r8.postRotate(r0)     // Catch: java.lang.Throwable -> L76
            int r6 = r3.getWidth()     // Catch: java.lang.Throwable -> L76
            int r7 = r3.getHeight()     // Catch: java.lang.Throwable -> L76
            r9 = 1
            r4 = 0
            r5 = 0
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L76
            r3.recycle()     // Catch: java.lang.Throwable -> L76
            android.graphics.drawable.BitmapDrawable r3 = new android.graphics.drawable.BitmapDrawable     // Catch: java.lang.Throwable -> L76
            android.content.res.Resources r4 = r10.getResources()     // Catch: java.lang.Throwable -> L76
            r3.<init>(r4, r0)     // Catch: java.lang.Throwable -> L76
            r10.setImageDrawable(r3)     // Catch: java.lang.Throwable -> L76
            goto L84
        L76:
            r0 = move-exception
            goto L8f
        L78:
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable     // Catch: java.lang.Throwable -> L76
            android.content.res.Resources r4 = r10.getResources()     // Catch: java.lang.Throwable -> L76
            r0.<init>(r4, r3)     // Catch: java.lang.Throwable -> L76
            r10.setImageDrawable(r0)     // Catch: java.lang.Throwable -> L76
        L84:
            if (r1 == 0) goto L89
            r1.close()     // Catch: java.lang.Exception -> L9b
        L89:
            if (r11 == 0) goto Lab
            r11.close()     // Catch: java.lang.Exception -> L9b
            goto Lab
        L8f:
            if (r1 == 0) goto L94
            r1.close()     // Catch: java.lang.Exception -> L9b
        L94:
            if (r11 == 0) goto L99
            r11.close()     // Catch: java.lang.Exception -> L9b
        L99:
            throw r0     // Catch: java.lang.Exception -> L9b
        L9a:
            r2 = r11
        L9b:
            r2.toString()
            goto Lab
        L9f:
            r2 = r11
            java.lang.String r11 = r2.toString()
            android.graphics.drawable.Drawable r11 = android.graphics.drawable.Drawable.createFromPath(r11)
            r10.setImageDrawable(r11)
        Lab:
            android.graphics.drawable.Drawable r11 = r10.f15758N
            if (r11 != 0) goto Lc5
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "resolveUri failed on bad bitmap uri: "
            r11.append(r0)
            r11.append(r2)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "GestureImageView"
            android.util.Log.e(r0, r11)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.felin.optional.gestrueimageview.GestureImageView.setImageURI(android.net.Uri):void");
    }

    public void setMaxScale(float f11) {
        this.f15765W = f11;
        ViewOnTouchListenerC22069g viewOnTouchListenerC22069g = this.f15753G0;
        if (viewOnTouchListenerC22069g != null) {
            viewOnTouchListenerC22069g.m70376u(f11 * this.f15763S);
        }
    }

    public void setMinScale(float f11) {
        this.f15766c0 = f11;
        ViewOnTouchListenerC22069g viewOnTouchListenerC22069g = this.f15753G0;
        if (viewOnTouchListenerC22069g != null) {
            viewOnTouchListenerC22069g.m70377v(f11 * Math.min(this.f15767k0, this.f15768p0));
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f15755I0 = onClickListener;
        ViewOnTouchListenerC22069g viewOnTouchListenerC22069g = this.f15753G0;
        if (viewOnTouchListenerC22069g != null) {
            viewOnTouchListenerC22069g.m70378w(onClickListener);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f15754H0 = onTouchListener;
    }

    public void setRecycle(boolean z11) {
        this.f15777y0 = z11;
    }

    @Override // android.view.View
    public void setRotation(float f11) {
        this.f15769q0 = f11;
    }

    public void setScale(float f11) {
        this.f15762R = f11;
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.CENTER_CROP || scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            super.setScaleType(scaleType);
        } else if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setSelected(boolean z11) {
        if (this.f15778z0) {
            throw new UnsupportedOperationException("Not supported");
        }
        super.setSelected(z11);
    }

    public void setStartingScale(float f11) {
        this.f15763S = f11;
    }

    public void setStrict(boolean z11) {
        this.f15778z0 = z11;
    }

    public void setZoomedLister(InterfaceC4451c interfaceC4451c) {
    }

    /* renamed from: u */
    public void m18676u(InterfaceC22063a interfaceC22063a) {
        C22064b c22064b = this.f15757M;
        if (c22064b != null) {
            c22064b.m70349d(interfaceC22063a);
        }
    }

    /* renamed from: v */
    public void m18677v() {
        C22064b c22064b = this.f15757M;
        if (c22064b != null) {
            c22064b.m70347b();
        }
    }

    /* renamed from: w */
    public void m18678w(int i11, int i12, int i13, int i14) {
        this.f15767k0 = i13 / i11;
        this.f15768p0 = i14 / i12;
    }

    /* renamed from: x */
    public void m18679x(int i11, int i12, int i13, int i14) {
        int i15 = C4450b.f15780a[getScaleType().ordinal()];
        if (i15 == 1) {
            this.f15763S = 1.0f;
        } else if (i15 == 2) {
            this.f15763S = Math.max(i14 / i12, i13 / i11);
        } else {
            if (i15 != 3) {
                return;
            }
            this.f15763S = Math.min(this.f15767k0, this.f15768p0);
        }
    }

    /* renamed from: y */
    public void m18680y() {
        Drawable drawable = this.f15758N;
        if (drawable != null) {
            drawable.setAlpha(this.f15749C0);
            this.f15758N.setFilterBitmap(true);
            ColorFilter colorFilter = this.f15750D0;
            if (colorFilter != null) {
                this.f15758N.setColorFilter(colorFilter);
            }
            this.f15761Q = false;
            this.f15763S = -1.0f;
        }
        if (this.f15761Q) {
            return;
        }
        requestLayout();
        m18672D();
    }

    /* renamed from: z */
    public boolean m18681z() {
        return getImageWidth() >= getImageHeight();
    }

    public GestureImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15756L = new Semaphore(0);
        this.f15759O = 0.0f;
        this.f15760P = 0.0f;
        this.f15761Q = false;
        this.f15762R = 1.0f;
        this.f15763S = -1.0f;
        this.f15764V = 1.0f;
        this.f15765W = 10.0f;
        this.f15766c0 = 0.75f;
        this.f15767k0 = 1.0f;
        this.f15768p0 = 1.0f;
        this.f15769q0 = 0.0f;
        this.f15776x0 = -1;
        this.f15777y0 = false;
        this.f15778z0 = false;
        this.f15749C0 = KotlinVersion.MAX_COMPONENT_VALUE;
        this.f15751E0 = -1;
        this.f14054n = R.drawable.ic_menu_gallery;
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleType");
        if (attributeValue == null || attributeValue.trim().length() == 0) {
            setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        String attributeValue2 = attributeSet.getAttributeValue("http://schemas.polites.com/android", "start-x");
        String attributeValue3 = attributeSet.getAttributeValue("http://schemas.polites.com/android", "start-y");
        if (attributeValue2 != null && attributeValue2.trim().length() > 0) {
            this.f15772t0 = Float.valueOf(Float.parseFloat(attributeValue2));
        }
        if (attributeValue3 != null && attributeValue3.trim().length() > 0) {
            this.f15773u0 = Float.valueOf(Float.parseFloat(attributeValue3));
        }
        setStartingScale(attributeSet.getAttributeFloatValue("http://schemas.polites.com/android", "start-scale", this.f15763S));
        setMinScale(attributeSet.getAttributeFloatValue("http://schemas.polites.com/android", "min-scale", this.f15766c0));
        setMaxScale(attributeSet.getAttributeFloatValue("http://schemas.polites.com/android", "max-scale", this.f15765W));
        setStrict(attributeSet.getAttributeBooleanValue("http://schemas.polites.com/android", "strict", this.f15778z0));
        setRecycle(attributeSet.getAttributeBooleanValue("http://schemas.polites.com/android", "recycle", this.f15777y0));
        m18680y();
    }

    public void setGestureImageViewListener(InterfaceC22068f interfaceC22068f) {
    }
}
