package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.utils.C4025a;
import java.util.Collections;
import java.util.List;
import p486p6.C20069d;
import p509q6.C20373c;
import p699w6.C22681c;

/* loaded from: classes3.dex */
public class ShapeLayer extends BaseLayer {
    private final CompositionLayer compositionLayer;
    private final C20069d contentGroup;

    @Nullable
    private C20373c dropShadowAnimation;

    public ShapeLayer(LottieDrawable lottieDrawable, Layer layer, CompositionLayer compositionLayer, C3983i c3983i) {
        super(lottieDrawable, layer);
        this.compositionLayer = compositionLayer;
        C20069d c20069d = new C20069d(lottieDrawable, this, new ShapeGroup("__container", layer.getShapes(), false), c3983i);
        this.contentGroup = c20069d;
        List list = Collections.EMPTY_LIST;
        c20069d.setContents(list, list);
        if (getDropShadowEffect() != null) {
            this.dropShadowAnimation = new C20373c(this, this, getDropShadowEffect());
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    @CallSuper
    public <T> void addValueCallback(T t11, @Nullable C22681c c22681c) {
        C20373c c20373c;
        C20373c c20373c2;
        C20373c c20373c3;
        C20373c c20373c4;
        C20373c c20373c5;
        super.addValueCallback(t11, c22681c);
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
        C20373c c20373c = this.dropShadowAnimation;
        if (c20373c != null) {
            c4025a = c20373c.m65237a(matrix, i11);
        }
        this.contentGroup.draw(canvas, matrix, i11, c4025a);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    @Nullable
    public BlurEffect getBlurEffect() {
        BlurEffect blurEffect = super.getBlurEffect();
        return blurEffect != null ? blurEffect : this.compositionLayer.getBlurEffect();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        super.getBounds(rectF, matrix, z11);
        this.contentGroup.getBounds(rectF, this.boundsMatrix, z11);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void resolveChildKeyPath(KeyPath keyPath, int i11, List<KeyPath> list, KeyPath keyPath2) {
        this.contentGroup.resolveKeyPath(keyPath, i11, list, keyPath2);
    }
}
