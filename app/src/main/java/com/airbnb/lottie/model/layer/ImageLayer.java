package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3984i0;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.utils.C4025a;
import com.airbnb.lottie.utils.OffscreenLayer;
import p450o6.C19577a;
import p509q6.AbstractC20371a;
import p509q6.C20373c;
import p509q6.C20387q;
import p669v6.AbstractC22418k;
import p699w6.C22681c;

/* loaded from: classes3.dex */
public class ImageLayer extends BaseLayer {

    @Nullable
    private AbstractC20371a colorFilterAnimation;

    @Nullable
    private C20373c dropShadowAnimation;
    private final Rect dst;

    @Nullable
    private AbstractC20371a imageAnimation;
    private final RectF layerBounds;

    @Nullable
    private final C3984i0 lottieImageAsset;

    @Nullable
    private OffscreenLayer offscreenLayer;

    @Nullable
    private OffscreenLayer.C4024a offscreenOp;
    private final Paint paint;
    private final Rect src;

    public ImageLayer(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.paint = new C19577a(3);
        this.src = new Rect();
        this.dst = new Rect();
        this.layerBounds = new RectF();
        this.lottieImageAsset = lottieDrawable.m16637F(layer.getRefId());
        if (getDropShadowEffect() != null) {
            this.dropShadowAnimation = new C20373c(this, this, getDropShadowEffect());
        }
    }

    @Nullable
    private Bitmap getBitmap() {
        Bitmap bitmap;
        AbstractC20371a abstractC20371a = this.imageAnimation;
        if (abstractC20371a != null && (bitmap = (Bitmap) abstractC20371a.mo65219h()) != null) {
            return bitmap;
        }
        Bitmap bitmapM16636E = this.lottieDrawable.m16636E(this.layerModel.getRefId());
        if (bitmapM16636E != null) {
            return bitmapM16636E;
        }
        C3984i0 c3984i0 = this.lottieImageAsset;
        if (c3984i0 != null) {
            return c3984i0.m16707b();
        }
        return null;
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t11, @Nullable C22681c c22681c) {
        C20373c c20373c;
        C20373c c20373c2;
        C20373c c20373c3;
        C20373c c20373c4;
        C20373c c20373c5;
        super.addValueCallback(t11, c22681c);
        if (t11 == InterfaceC3992m0.f13486K) {
            if (c22681c == null) {
                this.colorFilterAnimation = null;
                return;
            } else {
                this.colorFilterAnimation = new C20387q(c22681c);
                return;
            }
        }
        if (t11 == InterfaceC3992m0.f13489N) {
            if (c22681c == null) {
                this.imageAnimation = null;
                return;
            } else {
                this.imageAnimation = new C20387q(c22681c);
                return;
            }
        }
        if (t11 == InterfaceC3992m0.f13496e && (c20373c5 = this.dropShadowAnimation) != null) {
            c20373c5.m65238b(c22681c);
            return;
        }
        if (t11 == InterfaceC3992m0.f13482G && (c20373c4 = this.dropShadowAnimation) != null) {
            c20373c4.m65241e(c22681c);
            return;
        }
        if (t11 == InterfaceC3992m0.f13483H && (c20373c3 = this.dropShadowAnimation) != null) {
            c20373c3.m65239c(c22681c);
            return;
        }
        if (t11 == InterfaceC3992m0.f13484I && (c20373c2 = this.dropShadowAnimation) != null) {
            c20373c2.m65240d(c22681c);
        } else {
            if (t11 != InterfaceC3992m0.f13485J || (c20373c = this.dropShadowAnimation) == null) {
                return;
            }
            c20373c.m65242f(c22681c);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void drawLayer(@NonNull Canvas canvas, Matrix matrix, int i11, @Nullable C4025a c4025a) {
        Bitmap bitmap = getBitmap();
        if (bitmap == null || bitmap.isRecycled() || this.lottieImageAsset == null) {
            return;
        }
        float fM71524e = AbstractC22418k.m71524e();
        this.paint.setAlpha(i11);
        AbstractC20371a abstractC20371a = this.colorFilterAnimation;
        if (abstractC20371a != null) {
            this.paint.setColorFilter((ColorFilter) abstractC20371a.mo65219h());
        }
        C20373c c20373c = this.dropShadowAnimation;
        if (c20373c != null) {
            c4025a = c20373c.m65237a(matrix, i11);
        }
        this.src.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        if (this.lottieDrawable.getMaintainOriginalImageBounds()) {
            this.dst.set(0, 0, (int) (this.lottieImageAsset.m16711f() * fM71524e), (int) (this.lottieImageAsset.m16709d() * fM71524e));
        } else {
            this.dst.set(0, 0, (int) (bitmap.getWidth() * fM71524e), (int) (bitmap.getHeight() * fM71524e));
        }
        boolean z11 = c4025a != null;
        if (z11) {
            if (this.offscreenLayer == null) {
                this.offscreenLayer = new OffscreenLayer();
            }
            if (this.offscreenOp == null) {
                this.offscreenOp = new OffscreenLayer.C4024a();
            }
            this.offscreenOp.m16831f();
            c4025a.m16835d(i11, this.offscreenOp);
            RectF rectF = this.layerBounds;
            Rect rect = this.dst;
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            matrix.mapRect(this.layerBounds);
            canvas = this.offscreenLayer.m16825i(canvas, this.layerBounds, this.offscreenOp);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, this.src, this.dst, this.paint);
        if (z11) {
            this.offscreenLayer.m16821e();
        }
        canvas.restore();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        super.getBounds(rectF, matrix, z11);
        if (this.lottieImageAsset != null) {
            float fM71524e = AbstractC22418k.m71524e();
            if (this.lottieDrawable.getMaintainOriginalImageBounds()) {
                rectF.set(0.0f, 0.0f, this.lottieImageAsset.m16711f() * fM71524e, this.lottieImageAsset.m16709d() * fM71524e);
            } else {
                rectF.set(0.0f, 0.0f, getBitmap().getWidth() * fM71524e, getBitmap().getHeight() * fM71524e);
            }
            this.boundsMatrix.mapRect(rectF);
        }
    }
}
