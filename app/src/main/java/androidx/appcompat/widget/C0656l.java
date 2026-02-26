package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import p613t2.InterfaceC21674c;

/* renamed from: androidx.appcompat.widget.l */
/* loaded from: classes3.dex */
public class C0656l {

    /* renamed from: c */
    public static final int[] f2411c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a */
    public final ProgressBar f2412a;

    /* renamed from: b */
    public Bitmap f2413b;

    /* renamed from: androidx.appcompat.widget.l$a */
    public static class a {
        /* renamed from: a */
        public static void m2329a(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i11) {
            layerDrawable2.setLayerGravity(i11, layerDrawable.getLayerGravity(i11));
            layerDrawable2.setLayerWidth(i11, layerDrawable.getLayerWidth(i11));
            layerDrawable2.setLayerHeight(i11, layerDrawable.getLayerHeight(i11));
            layerDrawable2.setLayerInsetLeft(i11, layerDrawable.getLayerInsetLeft(i11));
            layerDrawable2.setLayerInsetRight(i11, layerDrawable.getLayerInsetRight(i11));
            layerDrawable2.setLayerInsetTop(i11, layerDrawable.getLayerInsetTop(i11));
            layerDrawable2.setLayerInsetBottom(i11, layerDrawable.getLayerInsetBottom(i11));
            layerDrawable2.setLayerInsetStart(i11, layerDrawable.getLayerInsetStart(i11));
            layerDrawable2.setLayerInsetEnd(i11, layerDrawable.getLayerInsetEnd(i11));
        }
    }

    public C0656l(ProgressBar progressBar) {
        this.f2412a = progressBar;
    }

    /* renamed from: a */
    public final Shape m2324a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* renamed from: b */
    public Bitmap m2325b() {
        return this.f2413b;
    }

    /* renamed from: c */
    public void mo2326c(AttributeSet attributeSet, int i11) {
        C0663o0 c0663o0M2346v = C0663o0.m2346v(this.f2412a.getContext(), attributeSet, f2411c, i11, 0);
        Drawable drawableM2354h = c0663o0M2346v.m2354h(0);
        if (drawableM2354h != null) {
            this.f2412a.setIndeterminateDrawable(m2328e(drawableM2354h));
        }
        Drawable drawableM2354h2 = c0663o0M2346v.m2354h(1);
        if (drawableM2354h2 != null) {
            this.f2412a.setProgressDrawable(m2327d(drawableM2354h2, false));
        }
        c0663o0M2346v.m2367x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public Drawable m2327d(Drawable drawable, boolean z11) {
        if (drawable instanceof InterfaceC21674c) {
            InterfaceC21674c interfaceC21674c = (InterfaceC21674c) drawable;
            Drawable drawableMo69464a = interfaceC21674c.mo69464a();
            if (drawableMo69464a != null) {
                interfaceC21674c.mo69465b(m2327d(drawableMo69464a, z11));
                return drawable;
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i11 = 0; i11 < numberOfLayers; i11++) {
                    int id2 = layerDrawable.getId(i11);
                    drawableArr[i11] = m2327d(layerDrawable.getDrawable(i11), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i12 = 0; i12 < numberOfLayers; i12++) {
                    layerDrawable2.setId(i12, layerDrawable.getId(i12));
                    if (Build.VERSION.SDK_INT >= 23) {
                        a.m2329a(layerDrawable, layerDrawable2, i12);
                    }
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f2413b == null) {
                    this.f2413b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(m2324a());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z11 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    /* renamed from: e */
    public final Drawable m2328e(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i11 = 0; i11 < numberOfFrames; i11++) {
            Drawable drawableM2327d = m2327d(animationDrawable.getFrame(i11), true);
            drawableM2327d.setLevel(10000);
            animationDrawable2.addFrame(drawableM2327d, animationDrawable.getDuration(i11));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }
}
