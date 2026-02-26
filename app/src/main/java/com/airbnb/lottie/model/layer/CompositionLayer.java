package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.C1399m;
import com.airbnb.lottie.AbstractC3973d;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.utils.C4025a;
import com.airbnb.lottie.utils.OffscreenLayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import p509q6.AbstractC20371a;
import p509q6.C20373c;
import p509q6.C20374d;
import p509q6.C20387q;
import p699w6.C22681c;

/* loaded from: classes3.dex */
public class CompositionLayer extends BaseLayer {
    private boolean clipToCompositionBounds;

    @Nullable
    private C20373c dropShadowAnimation;

    @Nullable
    private Boolean hasMasks;

    @Nullable
    private Boolean hasMatte;
    private final RectF layerBounds;
    private final List<BaseLayer> layers;
    private final RectF newClipRect;
    private final OffscreenLayer offscreenLayer;
    private final OffscreenLayer.C4024a offscreenOp;
    private float progress;
    private final RectF rect;

    @Nullable
    private AbstractC20371a timeRemapping;

    /* renamed from: com.airbnb.lottie.model.layer.CompositionLayer$1 */
    public static /* synthetic */ class C39941 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            $SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public CompositionLayer(LottieDrawable lottieDrawable, Layer layer, List<Layer> list, C3983i c3983i) {
        int i11;
        BaseLayer baseLayer;
        super(lottieDrawable, layer);
        this.layers = new ArrayList();
        this.rect = new RectF();
        this.newClipRect = new RectF();
        this.layerBounds = new RectF();
        this.offscreenLayer = new OffscreenLayer();
        this.offscreenOp = new OffscreenLayer.C4024a();
        this.clipToCompositionBounds = true;
        AnimatableFloatValue timeRemapping = layer.getTimeRemapping();
        if (timeRemapping != null) {
            C20374d c20374dCreateAnimation = timeRemapping.createAnimation();
            this.timeRemapping = c20374dCreateAnimation;
            addAnimation(c20374dCreateAnimation);
            this.timeRemapping.m65212a(this);
        } else {
            this.timeRemapping = null;
        }
        C1399m c1399m = new C1399m(c3983i.m16694k().size());
        int size = list.size() - 1;
        BaseLayer baseLayer2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = list.get(size);
            BaseLayer baseLayerForModel = BaseLayer.forModel(this, layer2, lottieDrawable, c3983i);
            if (baseLayerForModel != null) {
                c1399m.mo5566m(baseLayerForModel.getLayerModel().getId(), baseLayerForModel);
                if (baseLayer2 != null) {
                    baseLayer2.setMatteLayer(baseLayerForModel);
                    baseLayer2 = null;
                } else {
                    this.layers.add(0, baseLayerForModel);
                    int i12 = C39941.$SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType[layer2.getMatteType().ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        baseLayer2 = baseLayerForModel;
                    }
                }
            }
            size--;
        }
        for (i11 = 0; i11 < c1399m.m5569p(); i11++) {
            BaseLayer baseLayer3 = (BaseLayer) c1399m.m5562f(c1399m.m5565l(i11));
            if (baseLayer3 != null && (baseLayer = (BaseLayer) c1399m.m5562f(baseLayer3.getLayerModel().getParentId())) != null) {
                baseLayer3.setParentLayer(baseLayer);
            }
        }
        if (getDropShadowEffect() != null) {
            this.dropShadowAnimation = new C20373c(this, this, getDropShadowEffect());
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t11, @Nullable C22681c c22681c) {
        C20373c c20373c;
        C20373c c20373c2;
        C20373c c20373c3;
        C20373c c20373c4;
        C20373c c20373c5;
        super.addValueCallback(t11, c22681c);
        if (t11 == InterfaceC3992m0.f13480E) {
            if (c22681c == null) {
                AbstractC20371a abstractC20371a = this.timeRemapping;
                if (abstractC20371a != null) {
                    abstractC20371a.m65226o(null);
                    return;
                }
                return;
            }
            C20387q c20387q = new C20387q(c22681c);
            this.timeRemapping = c20387q;
            c20387q.m65212a(this);
            addAnimation(this.timeRemapping);
            return;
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
    public void drawLayer(Canvas canvas, Matrix matrix, int i11, @Nullable C4025a c4025a) {
        Canvas canvasM16825i;
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("CompositionLayer#draw");
        }
        boolean z11 = false;
        boolean z12 = (c4025a == null && this.dropShadowAnimation == null) ? false : true;
        boolean zM16642K = this.lottieDrawable.m16642K();
        int i12 = KotlinVersion.MAX_COMPONENT_VALUE;
        if ((zM16642K && this.layers.size() > 1 && i11 != 255) || (z12 && this.lottieDrawable.m16643L())) {
            z11 = true;
        }
        if (!z11) {
            i12 = i11;
        }
        C20373c c20373c = this.dropShadowAnimation;
        if (c20373c != null) {
            c4025a = c20373c.m65237a(matrix, i12);
        }
        if (this.clipToCompositionBounds || !"__container".equals(this.layerModel.getName())) {
            this.newClipRect.set(0.0f, 0.0f, this.layerModel.getPreCompWidth(), this.layerModel.getPreCompHeight());
            matrix.mapRect(this.newClipRect);
        } else {
            this.newClipRect.setEmpty();
            Iterator<BaseLayer> it = this.layers.iterator();
            while (it.hasNext()) {
                it.next().getBounds(this.layerBounds, matrix, true);
                this.newClipRect.union(this.layerBounds);
            }
        }
        if (z11) {
            this.offscreenOp.m16831f();
            OffscreenLayer.C4024a c4024a = this.offscreenOp;
            c4024a.f13653a = i11;
            if (c4025a != null) {
                c4025a.m16833b(c4024a);
                c4025a = null;
            }
            canvasM16825i = this.offscreenLayer.m16825i(canvas, this.newClipRect, this.offscreenOp);
        } else {
            canvasM16825i = canvas;
        }
        canvas.save();
        if (canvas.clipRect(this.newClipRect)) {
            for (int size = this.layers.size() - 1; size >= 0; size--) {
                this.layers.get(size).draw(canvasM16825i, matrix, i12, c4025a);
            }
        }
        if (z11) {
            this.offscreenLayer.m16821e();
        }
        canvas.restore();
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("CompositionLayer#draw");
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        super.getBounds(rectF, matrix, z11);
        for (int size = this.layers.size() - 1; size >= 0; size--) {
            this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.layers.get(size).getBounds(this.rect, this.boundsMatrix, true);
            rectF.union(this.rect);
        }
    }

    public float getProgress() {
        return this.progress;
    }

    public boolean hasMasks() {
        if (this.hasMasks == null) {
            for (int size = this.layers.size() - 1; size >= 0; size--) {
                BaseLayer baseLayer = this.layers.get(size);
                if (baseLayer instanceof ShapeLayer) {
                    if (baseLayer.hasMasksOnThisLayer()) {
                        this.hasMasks = Boolean.TRUE;
                        return true;
                    }
                } else if ((baseLayer instanceof CompositionLayer) && ((CompositionLayer) baseLayer).hasMasks()) {
                    this.hasMasks = Boolean.TRUE;
                    return true;
                }
            }
            this.hasMasks = Boolean.FALSE;
        }
        return this.hasMasks.booleanValue();
    }

    public boolean hasMatte() {
        if (this.hasMatte == null) {
            if (hasMatteOnThisLayer()) {
                this.hasMatte = Boolean.TRUE;
                return true;
            }
            for (int size = this.layers.size() - 1; size >= 0; size--) {
                if (this.layers.get(size).hasMatteOnThisLayer()) {
                    this.hasMatte = Boolean.TRUE;
                    return true;
                }
            }
            this.hasMatte = Boolean.FALSE;
        }
        return this.hasMatte.booleanValue();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void resolveChildKeyPath(KeyPath keyPath, int i11, List<KeyPath> list, KeyPath keyPath2) {
        for (int i12 = 0; i12 < this.layers.size(); i12++) {
            this.layers.get(i12).resolveKeyPath(keyPath, i11, list, keyPath2);
        }
    }

    public void setClipToCompositionBounds(boolean z11) {
        this.clipToCompositionBounds = z11;
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void setOutlineMasksAndMattes(boolean z11) {
        super.setOutlineMasksAndMattes(z11);
        Iterator<BaseLayer> it = this.layers.iterator();
        while (it.hasNext()) {
            it.next().setOutlineMasksAndMattes(z11);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void setProgress(@FloatRange float f11) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("CompositionLayer#setProgress");
        }
        this.progress = f11;
        super.setProgress(f11);
        if (this.timeRemapping != null) {
            f11 = ((((Float) this.timeRemapping.mo65219h()).floatValue() * this.layerModel.getComposition().m16692i()) - this.layerModel.getComposition().m16699p()) / (this.lottieDrawable.getComposition().m16688e() + 0.01f);
        }
        if (this.timeRemapping == null) {
            f11 -= this.layerModel.getStartProgress();
        }
        if (this.layerModel.getTimeStretch() != 0.0f && !"__container".equals(this.layerModel.getName())) {
            f11 /= this.layerModel.getTimeStretch();
        }
        for (int size = this.layers.size() - 1; size >= 0; size--) {
            this.layers.get(size).setProgress(f11);
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("CompositionLayer#setProgress");
        }
    }
}
