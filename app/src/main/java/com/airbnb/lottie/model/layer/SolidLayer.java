package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.utils.C4025a;
import p450o6.C19577a;
import p509q6.AbstractC20371a;
import p509q6.C20387q;
import p699w6.C22681c;

/* loaded from: classes3.dex */
public class SolidLayer extends BaseLayer {

    @Nullable
    private AbstractC20371a colorAnimation;

    @Nullable
    private AbstractC20371a colorFilterAnimation;
    private final Layer layerModel;
    private final Paint paint;
    private final Path path;
    private final float[] points;
    private final RectF rect;

    public SolidLayer(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.rect = new RectF();
        C19577a c19577a = new C19577a();
        this.paint = c19577a;
        this.points = new float[8];
        this.path = new Path();
        this.layerModel = layer;
        c19577a.setAlpha(0);
        c19577a.setStyle(Paint.Style.FILL);
        c19577a.setColor(layer.getSolidColor());
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t11, @Nullable C22681c c22681c) {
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
        if (t11 == InterfaceC3992m0.f13492a) {
            if (c22681c != null) {
                this.colorAnimation = new C20387q(c22681c);
            } else {
                this.colorAnimation = null;
                this.paint.setColor(this.layerModel.getSolidColor());
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void drawLayer(Canvas canvas, Matrix matrix, int i11, @Nullable C4025a c4025a) {
        int iAlpha = Color.alpha(this.layerModel.getSolidColor());
        if (iAlpha == 0) {
            return;
        }
        AbstractC20371a abstractC20371a = this.colorAnimation;
        Integer num = abstractC20371a == null ? null : (Integer) abstractC20371a.mo65219h();
        if (num != null) {
            this.paint.setColor(num.intValue());
        } else {
            this.paint.setColor(this.layerModel.getSolidColor());
        }
        int iIntValue = (int) ((i11 / 255.0f) * (((iAlpha / 255.0f) * (this.transform.m65276h() == null ? 100 : ((Integer) this.transform.m65276h().mo65219h()).intValue())) / 100.0f) * 255.0f);
        this.paint.setAlpha(iIntValue);
        if (c4025a != null) {
            c4025a.m16832a(this.paint);
        } else {
            this.paint.clearShadowLayer();
        }
        AbstractC20371a abstractC20371a2 = this.colorFilterAnimation;
        if (abstractC20371a2 != null) {
            this.paint.setColorFilter((ColorFilter) abstractC20371a2.mo65219h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.points;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.layerModel.getSolidWidth();
            float[] fArr2 = this.points;
            fArr2[3] = 0.0f;
            fArr2[4] = this.layerModel.getSolidWidth();
            this.points[5] = this.layerModel.getSolidHeight();
            float[] fArr3 = this.points;
            fArr3[6] = 0.0f;
            fArr3[7] = this.layerModel.getSolidHeight();
            matrix.mapPoints(this.points);
            this.path.reset();
            Path path = this.path;
            float[] fArr4 = this.points;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.path;
            float[] fArr5 = this.points;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.path;
            float[] fArr6 = this.points;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.path;
            float[] fArr7 = this.points;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.path;
            float[] fArr8 = this.points;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.path.close();
            canvas.drawPath(this.path, this.paint);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        super.getBounds(rectF, matrix, z11);
        this.rect.set(0.0f, 0.0f, this.layerModel.getSolidWidth(), this.layerModel.getSolidHeight());
        this.boundsMatrix.mapRect(this.rect);
        rectF.set(this.rect);
    }
}
