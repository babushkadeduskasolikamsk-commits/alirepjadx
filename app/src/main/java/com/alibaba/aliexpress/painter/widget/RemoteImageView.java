package com.alibaba.aliexpress.painter.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.util.AbstractC4096a;
import com.alibaba.aliexpress.painter.util.AbstractC4097b;
import com.alibaba.aliexpress.painter.util.C4099d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p670v7.C22424e;
import p735x7.InterfaceC22929i;
import p771y6.AbstractC23144a;
import p771y6.AbstractC23145b;
import p771y6.AbstractC23147d;

/* loaded from: classes4.dex */
public class RemoteImageView extends AppCompatImageView {

    /* renamed from: G */
    public static int f14035G;

    /* renamed from: H */
    public static int f14036H;

    /* renamed from: A */
    public InterfaceC22929i f14040A;

    /* renamed from: B */
    public int f14041B;

    /* renamed from: C */
    public boolean f14042C;

    /* renamed from: D */
    public ArrayList f14043D;

    /* renamed from: d */
    public int f14044d;

    /* renamed from: e */
    public String f14045e;

    /* renamed from: f */
    public RequestParams.Priority f14046f;

    /* renamed from: g */
    public List f14047g;

    /* renamed from: h */
    public boolean f14048h;

    /* renamed from: i */
    public boolean f14049i;

    /* renamed from: j */
    public boolean f14050j;

    /* renamed from: k */
    public boolean f14051k;

    /* renamed from: l */
    public boolean f14052l;

    /* renamed from: m */
    public int f14053m;

    /* renamed from: n */
    public int f14054n;

    /* renamed from: o */
    public ImageView.ScaleType f14055o;

    /* renamed from: p */
    public boolean f14056p;

    /* renamed from: q */
    public C4099d.b f14057q;

    /* renamed from: r */
    public boolean f14058r;

    /* renamed from: s */
    public Drawable f14059s;

    /* renamed from: t */
    public Drawable f14060t;

    /* renamed from: u */
    public boolean f14061u;

    /* renamed from: v */
    public Bitmap.Config f14062v;

    /* renamed from: w */
    public int f14063w;

    /* renamed from: x */
    public int f14064x;

    /* renamed from: y */
    public PainterScaleType f14065y;

    /* renamed from: z */
    public PainterShapeType f14066z;

    /* renamed from: E */
    public static final int f14033E = AbstractC23145b.f68638b;

    /* renamed from: F */
    public static final int f14034F = AbstractC23145b.f68637a;

    /* renamed from: I */
    public static final int[] f14037I = {R.attr.indeterminateDrawable};

    /* renamed from: J */
    public static final PainterScaleType[] f14038J = {PainterScaleType.FIT_XY, PainterScaleType.FIT_START, PainterScaleType.FIT_CENTER, PainterScaleType.FIT_END, PainterScaleType.CENTER, PainterScaleType.CENTER_INSIDE, PainterScaleType.CENTER_CROP, PainterScaleType.TOP_CROP};

    /* renamed from: K */
    public static final PainterShapeType[] f14039K = {PainterShapeType.CIRCLE, PainterShapeType.ROUND_CORNER};

    public RemoteImageView(Context context) {
        super(context);
        this.f14044d = Integer.MIN_VALUE;
        this.f14046f = RequestParams.Priority.NORMAL;
        this.f14048h = false;
        this.f14052l = false;
        this.f14055o = ImageView.ScaleType.CENTER_CROP;
        this.f14057q = C4099d.b.f13990I;
        this.f14058r = true;
        this.f14061u = true;
        this.f14062v = Bitmap.Config.RGB_565;
        this.f14065y = PainterScaleType.NONE;
        this.f14066z = PainterShapeType.NONE;
        if (isInEditMode()) {
            return;
        }
        m17334i(context, null);
    }

    /* renamed from: c */
    public RemoteImageView m17328c(boolean z11) {
        this.f14042C = z11;
        return this;
    }

    /* renamed from: d */
    public RequestParams mo17329d(String str) {
        Drawable drawable;
        RequestParams requestParamsM17221H = RequestParams.m17213m().m17251f0(str).m17244c(this.f14057q).m17221H(this.f14051k);
        requestParamsM17221H.m17253g0(this.f14050j);
        if (this.f14058r) {
            if (!this.f14048h || (drawable = this.f14059s) == null) {
                Drawable drawable2 = this.f14060t;
                if (drawable2 != null) {
                    requestParamsM17221H.m17260l(drawable2);
                } else {
                    int i11 = this.f14053m;
                    if (i11 > 0) {
                        requestParamsM17221H.m17259k(i11);
                    }
                }
            } else {
                requestParamsM17221H.m17260l(drawable);
            }
        }
        if (this.f14058r) {
            Drawable drawable3 = this.f14059s;
            if (drawable3 != null) {
                requestParamsM17221H.m17228O(drawable3);
            } else {
                int i12 = this.f14054n;
                if (i12 > 0) {
                    requestParamsM17221H.m17227N(i12);
                }
            }
        } else {
            requestParamsM17221H.m17224K();
        }
        int i13 = this.f14063w;
        if (i13 > 0 && this.f14064x > 0) {
            requestParamsM17221H.m17257i0(i13).m17214A(this.f14064x);
        }
        requestParamsM17221H.m17252g(this.f14062v);
        if (!this.f14049i) {
            requestParamsM17221H.m17258j();
        }
        List list = this.f14047g;
        if (list != null) {
            requestParamsM17221H.m17243b0(list);
            this.f14047g = null;
        }
        requestParamsM17221H.m17235V(this.f14066z);
        requestParamsM17221H.m17234U(this.f14065y);
        requestParamsM17221H.m17230Q(this.f14046f);
        requestParamsM17221H.m17249e0(this.f14044d);
        InterfaceC22929i interfaceC22929i = this.f14040A;
        if (interfaceC22929i != null) {
            requestParamsM17221H.m17233T(interfaceC22929i);
        }
        int i14 = this.f14041B;
        if (i14 > 0) {
            requestParamsM17221H.m17256i(i14);
        }
        requestParamsM17221H.m17246d(this.f14042C);
        ArrayList arrayList = this.f14043D;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                requestParamsM17221H.m17242b(null);
            }
        }
        requestParamsM17221H.m17248e(this.f14061u);
        return requestParamsM17221H;
    }

    /* renamed from: e */
    public RemoteImageView m17330e(int i11) {
        if (i11 > 0) {
            this.f14041B = i11;
        }
        return this;
    }

    /* renamed from: f */
    public final void m17331f(String str) {
        this.f14045e = str;
        C22424e.m71564s().m71566B(this, mo17329d(str));
    }

    /* renamed from: g */
    public PainterScaleType mo17332g(int i11) {
        if (i11 >= 0) {
            PainterScaleType[] painterScaleTypeArr = f14038J;
            if (i11 < painterScaleTypeArr.length) {
                return painterScaleTypeArr[i11];
            }
        }
        return PainterScaleType.NONE;
    }

    public C4099d.b getArea() {
        return this.f14057q;
    }

    public int getDefaultDrawableId() {
        return this.f14054n;
    }

    public int getErrorDrawableId() {
        return this.f14053m;
    }

    public int getErrorResource() {
        return this.f14053m;
    }

    public String getImageUrl() {
        return this.f14045e;
    }

    /* renamed from: h */
    public PainterShapeType mo17333h(int i11) {
        if (i11 >= 0) {
            PainterShapeType[] painterShapeTypeArr = f14039K;
            if (i11 < painterShapeTypeArr.length) {
                return painterShapeTypeArr[i11];
            }
        }
        return PainterShapeType.NONE;
    }

    /* renamed from: i */
    public final void m17334i(Context context, AttributeSet attributeSet) {
        this.f14055o = getScaleType();
        if (this.f14052l) {
            m17337l(300, 300);
        }
        if (this.f14048h) {
            this.f14059s = AbstractC4097b.m17286a();
        }
        int i11 = f14034F;
        this.f14054n = i11;
        int i12 = f14033E;
        this.f14053m = i12;
        this.f14056p = true;
        this.f14049i = true;
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC23147d.f68642a, 0, 0);
        this.f14053m = typedArrayObtainStyledAttributes.getResourceId(AbstractC23147d.f68645d, i12);
        this.f14054n = typedArrayObtainStyledAttributes.getResourceId(AbstractC23147d.f68644c, i11);
        this.f14058r = typedArrayObtainStyledAttributes.getBoolean(AbstractC23147d.f68651j, true);
        this.f14063w = AbstractC4096a.m17281a(context, typedArrayObtainStyledAttributes.getInt(AbstractC23147d.f68650i, 0));
        this.f14064x = AbstractC4096a.m17281a(context, typedArrayObtainStyledAttributes.getInt(AbstractC23147d.f68649h, 0));
        this.f14049i = typedArrayObtainStyledAttributes.getBoolean(AbstractC23147d.f68646e, true);
        this.f14052l = typedArrayObtainStyledAttributes.getBoolean(AbstractC23147d.f68653l, false);
        this.f14056p = typedArrayObtainStyledAttributes.getBoolean(AbstractC23147d.f68652k, true);
        this.f14048h = typedArrayObtainStyledAttributes.getBoolean(AbstractC23147d.f68643b, false);
        this.f14065y = mo17332g(typedArrayObtainStyledAttributes.getInt(AbstractC23147d.f68647f, -1));
        this.f14066z = mo17333h(typedArrayObtainStyledAttributes.getInt(AbstractC23147d.f68648g, -1));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: j */
    public void m17335j(String str) {
        m17336k(str, null);
    }

    /* renamed from: k */
    public void m17336k(String str, Drawable drawable) {
        System.currentTimeMillis();
        this.f14059s = drawable;
        m17331f(str);
        if (Log.isLoggable("Painter", 3)) {
            System.currentTimeMillis();
        }
    }

    /* renamed from: l */
    public RemoteImageView m17337l(int i11, int i12) {
        this.f14063w = i11;
        this.f14064x = i12;
        return this;
    }

    /* renamed from: m */
    public void m17338m() {
        setImageBitmap(null);
        Drawable drawable = this.f14059s;
        if (drawable != null) {
            drawable.setCallback(null);
            this.f14059s = null;
        }
        C22424e.m71564s().m71581k(this);
    }

    /* renamed from: n */
    public RemoteImageView m17339n(boolean z11) {
        this.f14049i = z11;
        return this;
    }

    /* renamed from: o */
    public RemoteImageView m17340o(InterfaceC22929i interfaceC22929i) {
        this.f14040A = interfaceC22929i;
        return this;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: p */
    public RemoteImageView m17341p(boolean z11) {
        this.f14051k = z11;
        return this;
    }

    /* renamed from: q */
    public RemoteImageView m17342q(boolean z11) {
        this.f14050j = z11;
        return this;
    }

    /* renamed from: r */
    public RemoteImageView m17343r(boolean z11) {
        this.f14061u = z11;
        return this;
    }

    public void setBitmapConfig(Bitmap.Config config) {
        this.f14062v = config;
    }

    public void setBox(Drawable drawable) {
        int iMax;
        int iMax2;
        if (!this.f14052l || drawable == null || (drawable instanceof NinePatchDrawable)) {
            return;
        }
        if (f14035G <= 0) {
            f14035G = getResources().getDimensionPixelSize(AbstractC23144a.f68635a);
        }
        if (f14036H <= 0) {
            f14036H = getResources().getDimensionPixelSize(AbstractC23144a.f68636b);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicHeight > intrinsicWidth) {
            iMax = f14035G;
            iMax2 = (int) (Math.max(Math.min((intrinsicWidth * 1.0f) / intrinsicHeight, 0.75f), 0.4f) * iMax);
        } else {
            int i11 = f14036H;
            iMax = (int) (Math.max(Math.min((intrinsicHeight * 1.0f) / intrinsicWidth, 0.75f), 0.4f) * i11);
            iMax2 = i11;
        }
        layoutParams.width = iMax2;
        layoutParams.height = iMax;
        super.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    public void setColorBackground(boolean z11) {
        this.f14048h = z11;
    }

    public void setDefaultDrawable(Drawable drawable) {
        this.f14059s = drawable;
    }

    public void setErrorDrawable(Drawable drawable) {
        this.f14060t = drawable;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof NinePatchDrawable) {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            } else {
                ImageView.ScaleType scaleType = this.f14055o;
                if (scaleType != null) {
                    super.setScaleType(scaleType);
                }
            }
        }
        try {
            super.setImageDrawable(drawable);
            setBox(drawable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void setPainterImageScaleType(PainterScaleType painterScaleType) {
        this.f14065y = painterScaleType;
    }

    public void setPainterImageShapeType(PainterShapeType painterShapeType) {
        this.f14066z = painterShapeType;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        this.f14055o = scaleType;
    }

    public RemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14044d = Integer.MIN_VALUE;
        this.f14046f = RequestParams.Priority.NORMAL;
        this.f14048h = false;
        this.f14052l = false;
        this.f14055o = ImageView.ScaleType.CENTER_CROP;
        this.f14057q = C4099d.b.f13990I;
        this.f14058r = true;
        this.f14061u = true;
        this.f14062v = Bitmap.Config.RGB_565;
        this.f14065y = PainterScaleType.NONE;
        this.f14066z = PainterShapeType.NONE;
        if (isInEditMode()) {
            return;
        }
        m17334i(context, attributeSet);
    }
}
