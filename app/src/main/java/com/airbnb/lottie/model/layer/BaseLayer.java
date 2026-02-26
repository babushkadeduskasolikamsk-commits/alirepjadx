package com.airbnb.lottie.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.AbstractC3973d;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.utils.C4025a;
import com.p125uc.webview.export.extension.UCExtension;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import p450o6.C19577a;
import p486p6.InterfaceC20068c;
import p486p6.InterfaceC20070e;
import p509q6.AbstractC20371a;
import p509q6.C20374d;
import p509q6.C20378h;
import p509q6.C20386p;
import p598s2.AbstractC21375d;
import p638u6.C22024j;
import p669v6.AbstractC22411d;
import p669v6.AbstractC22418k;
import p699w6.C22681c;

/* loaded from: classes3.dex */
public abstract class BaseLayer implements InterfaceC20070e, AbstractC20371a.b, KeyPathElement {
    private static final int CLIP_SAVE_FLAG = 2;
    private static final int CLIP_TO_LAYER_SAVE_FLAG = 16;
    private static final int MATRIX_SAVE_FLAG = 1;
    private static final int SAVE_FLAGS = 19;
    private final List<AbstractC20371a> animations;

    @Nullable
    BlurMaskFilter blurMaskFilter;
    float blurMaskFilterRadius;
    protected final Matrix boundsMatrix;
    private final RectF canvasBounds;
    private final Paint clearPaint;
    private final String drawTraceName;
    private final Paint dstInPaint;
    private final Paint dstOutPaint;

    @Nullable
    private C20374d inOutAnimation;
    final Layer layerModel;
    final LottieDrawable lottieDrawable;

    @Nullable
    private C20378h mask;
    private final RectF maskBoundsRect;
    private final RectF matteBoundsRect;

    @Nullable
    private BaseLayer matteLayer;
    private final Paint mattePaint;
    private boolean outlineMasksAndMattes;

    @Nullable
    private Paint outlineMasksAndMattesPaint;

    @Nullable
    private BaseLayer parentLayer;
    private List<BaseLayer> parentLayers;
    private final RectF rect;

    @Nullable
    C19577a solidWhitePaint;
    private final RectF tempMaskBoundsRect;
    public final C20386p transform;
    private boolean visible;
    private final Path path = new Path();
    private final Matrix matrix = new Matrix();
    private final Matrix canvasMatrix = new Matrix();
    private final Paint contentPaint = new C19577a(1);

    /* renamed from: com.airbnb.lottie.model.layer.BaseLayer$1 */
    public static /* synthetic */ class C39931 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode;
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public BaseLayer(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.dstInPaint = new C19577a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.dstOutPaint = new C19577a(1, mode2);
        C19577a c19577a = new C19577a(1);
        this.mattePaint = c19577a;
        this.clearPaint = new C19577a(PorterDuff.Mode.CLEAR);
        this.rect = new RectF();
        this.canvasBounds = new RectF();
        this.maskBoundsRect = new RectF();
        this.matteBoundsRect = new RectF();
        this.tempMaskBoundsRect = new RectF();
        this.boundsMatrix = new Matrix();
        this.animations = new ArrayList();
        this.visible = true;
        this.blurMaskFilterRadius = 0.0f;
        this.lottieDrawable = lottieDrawable;
        this.layerModel = layer;
        this.drawTraceName = layer.getName() + "#draw";
        if (layer.getMatteType() == Layer.MatteType.INVERT) {
            c19577a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c19577a.setXfermode(new PorterDuffXfermode(mode));
        }
        C20386p c20386pCreateAnimation = layer.getTransform().createAnimation();
        this.transform = c20386pCreateAnimation;
        c20386pCreateAnimation.m65270b(this);
        if (layer.getMasks() != null && !layer.getMasks().isEmpty()) {
            C20378h c20378h = new C20378h(layer.getMasks());
            this.mask = c20378h;
            Iterator it = c20378h.m65251a().iterator();
            while (it.hasNext()) {
                ((AbstractC20371a) it.next()).m65212a(this);
            }
            for (AbstractC20371a abstractC20371a : this.mask.m65253c()) {
                addAnimation(abstractC20371a);
                abstractC20371a.m65212a(this);
            }
        }
        setupInOutAnimations();
    }

    private void applyAddMask(Canvas canvas, Matrix matrix, AbstractC20371a abstractC20371a, AbstractC20371a abstractC20371a2) {
        this.path.set((Path) abstractC20371a.mo65219h());
        this.path.transform(matrix);
        this.contentPaint.setAlpha((int) (((Integer) abstractC20371a2.mo65219h()).intValue() * 2.55f));
        canvas.drawPath(this.path, this.contentPaint);
    }

    private void applyIntersectMask(Canvas canvas, Matrix matrix, AbstractC20371a abstractC20371a, AbstractC20371a abstractC20371a2) {
        AbstractC22418k.m71533n(canvas, this.rect, this.dstInPaint);
        this.path.set((Path) abstractC20371a.mo65219h());
        this.path.transform(matrix);
        this.contentPaint.setAlpha((int) (((Integer) abstractC20371a2.mo65219h()).intValue() * 2.55f));
        canvas.drawPath(this.path, this.contentPaint);
        canvas.restore();
    }

    private void applyInvertedAddMask(Canvas canvas, Matrix matrix, AbstractC20371a abstractC20371a, AbstractC20371a abstractC20371a2) {
        AbstractC22418k.m71533n(canvas, this.rect, this.contentPaint);
        canvas.drawRect(this.rect, this.contentPaint);
        this.path.set((Path) abstractC20371a.mo65219h());
        this.path.transform(matrix);
        this.contentPaint.setAlpha((int) (((Integer) abstractC20371a2.mo65219h()).intValue() * 2.55f));
        canvas.drawPath(this.path, this.dstOutPaint);
        canvas.restore();
    }

    private void applyInvertedIntersectMask(Canvas canvas, Matrix matrix, AbstractC20371a abstractC20371a, AbstractC20371a abstractC20371a2) {
        AbstractC22418k.m71533n(canvas, this.rect, this.dstInPaint);
        canvas.drawRect(this.rect, this.contentPaint);
        this.dstOutPaint.setAlpha((int) (((Integer) abstractC20371a2.mo65219h()).intValue() * 2.55f));
        this.path.set((Path) abstractC20371a.mo65219h());
        this.path.transform(matrix);
        canvas.drawPath(this.path, this.dstOutPaint);
        canvas.restore();
    }

    private void applyInvertedSubtractMask(Canvas canvas, Matrix matrix, AbstractC20371a abstractC20371a, AbstractC20371a abstractC20371a2) {
        AbstractC22418k.m71533n(canvas, this.rect, this.dstOutPaint);
        canvas.drawRect(this.rect, this.contentPaint);
        this.dstOutPaint.setAlpha((int) (((Integer) abstractC20371a2.mo65219h()).intValue() * 2.55f));
        this.path.set((Path) abstractC20371a.mo65219h());
        this.path.transform(matrix);
        canvas.drawPath(this.path, this.dstOutPaint);
        canvas.restore();
    }

    private void applyMasks(Canvas canvas, Matrix matrix) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("Layer#saveLayer");
        }
        AbstractC22418k.m71534o(canvas, this.rect, this.dstInPaint, 19);
        if (Build.VERSION.SDK_INT < 28) {
            clearCanvas(canvas);
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("Layer#saveLayer");
        }
        for (int i11 = 0; i11 < this.mask.m65252b().size(); i11++) {
            Mask mask = (Mask) this.mask.m65252b().get(i11);
            AbstractC20371a abstractC20371a = (AbstractC20371a) this.mask.m65251a().get(i11);
            AbstractC20371a abstractC20371a2 = (AbstractC20371a) this.mask.m65253c().get(i11);
            int i12 = C39931.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[mask.getMaskMode().ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    if (i11 == 0) {
                        this.contentPaint.setColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
                        this.contentPaint.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                        canvas.drawRect(this.rect, this.contentPaint);
                    }
                    if (mask.isInverted()) {
                        applyInvertedSubtractMask(canvas, matrix, abstractC20371a, abstractC20371a2);
                    } else {
                        applySubtractMask(canvas, matrix, abstractC20371a);
                    }
                } else if (i12 != 3) {
                    if (i12 == 4) {
                        if (mask.isInverted()) {
                            applyInvertedAddMask(canvas, matrix, abstractC20371a, abstractC20371a2);
                        } else {
                            applyAddMask(canvas, matrix, abstractC20371a, abstractC20371a2);
                        }
                    }
                } else if (mask.isInverted()) {
                    applyInvertedIntersectMask(canvas, matrix, abstractC20371a, abstractC20371a2);
                } else {
                    applyIntersectMask(canvas, matrix, abstractC20371a, abstractC20371a2);
                }
            } else if (areAllMasksNone()) {
                this.contentPaint.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                canvas.drawRect(this.rect, this.contentPaint);
            }
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("Layer#restoreLayer");
        }
        canvas.restore();
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("Layer#restoreLayer");
        }
    }

    private void applySubtractMask(Canvas canvas, Matrix matrix, AbstractC20371a abstractC20371a) {
        this.path.set((Path) abstractC20371a.mo65219h());
        this.path.transform(matrix);
        canvas.drawPath(this.path, this.dstOutPaint);
    }

    private boolean areAllMasksNone() {
        if (this.mask.m65251a().isEmpty()) {
            return false;
        }
        for (int i11 = 0; i11 < this.mask.m65252b().size(); i11++) {
            if (((Mask) this.mask.m65252b().get(i11)).getMaskMode() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void buildParentLayerListIfNeeded() {
        if (this.parentLayers != null) {
            return;
        }
        if (this.parentLayer == null) {
            this.parentLayers = Collections.EMPTY_LIST;
            return;
        }
        this.parentLayers = new ArrayList();
        for (BaseLayer baseLayer = this.parentLayer; baseLayer != null; baseLayer = baseLayer.parentLayer) {
            this.parentLayers.add(baseLayer);
        }
    }

    private void clearCanvas(Canvas canvas) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("Layer#clearLayer");
        }
        RectF rectF = this.rect;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.clearPaint);
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("Layer#clearLayer");
        }
    }

    @Nullable
    public static BaseLayer forModel(CompositionLayer compositionLayer, Layer layer, LottieDrawable lottieDrawable, C3983i c3983i) {
        switch (C39931.$SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[layer.getLayerType().ordinal()]) {
            case 1:
                return new ShapeLayer(lottieDrawable, layer, compositionLayer, c3983i);
            case 2:
                return new CompositionLayer(lottieDrawable, layer, c3983i.m16698o(layer.getRefId()), c3983i);
            case 3:
                return new SolidLayer(lottieDrawable, layer);
            case 4:
                return new ImageLayer(lottieDrawable, layer);
            case 5:
                return new NullLayer(lottieDrawable, layer);
            case 6:
                return new TextLayer(lottieDrawable, layer);
            default:
                AbstractC22411d.m71478c("Unknown layer type " + layer.getLayerType());
                return null;
        }
    }

    private void intersectBoundsWithMask(RectF rectF, Matrix matrix) {
        this.maskBoundsRect.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (hasMasksOnThisLayer()) {
            int size = this.mask.m65252b().size();
            for (int i11 = 0; i11 < size; i11++) {
                Mask mask = (Mask) this.mask.m65252b().get(i11);
                Path path = (Path) ((AbstractC20371a) this.mask.m65251a().get(i11)).mo65219h();
                if (path != null) {
                    this.path.set(path);
                    this.path.transform(matrix);
                    int i12 = C39931.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[mask.getMaskMode().ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        return;
                    }
                    if ((i12 == 3 || i12 == 4) && mask.isInverted()) {
                        return;
                    }
                    this.path.computeBounds(this.tempMaskBoundsRect, false);
                    if (i11 == 0) {
                        this.maskBoundsRect.set(this.tempMaskBoundsRect);
                    } else {
                        RectF rectF2 = this.maskBoundsRect;
                        rectF2.set(Math.min(rectF2.left, this.tempMaskBoundsRect.left), Math.min(this.maskBoundsRect.top, this.tempMaskBoundsRect.top), Math.max(this.maskBoundsRect.right, this.tempMaskBoundsRect.right), Math.max(this.maskBoundsRect.bottom, this.tempMaskBoundsRect.bottom));
                    }
                }
            }
            if (rectF.intersect(this.maskBoundsRect)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void intersectBoundsWithMatte(RectF rectF, Matrix matrix) {
        if (hasMatteOnThisLayer() && this.layerModel.getMatteType() != Layer.MatteType.INVERT) {
            this.matteBoundsRect.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.matteLayer.getBounds(this.matteBoundsRect, matrix, true);
            if (rectF.intersect(this.matteBoundsRect)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void invalidateSelf() {
        this.lottieDrawable.invalidateSelf();
    }

    private void recordRenderTime(float f11) {
        this.lottieDrawable.getComposition().m16697n().m16811a(this.layerModel.getName(), f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisible(boolean z11) {
        if (z11 != this.visible) {
            this.visible = z11;
            invalidateSelf();
        }
    }

    private void setupInOutAnimations() {
        if (this.layerModel.getInOutKeyframes().isEmpty()) {
            setVisible(true);
            return;
        }
        C20374d c20374d = new C20374d(this.layerModel.getInOutKeyframes());
        this.inOutAnimation = c20374d;
        c20374d.m65224m();
        this.inOutAnimation.m65212a(new AbstractC20371a.b() { // from class: com.airbnb.lottie.model.layer.a
            @Override // p509q6.AbstractC20371a.b
            public final void onValueChanged() {
                BaseLayer baseLayer = this.f13518a;
                baseLayer.setVisible(baseLayer.inOutAnimation.m65245r() == 1.0f);
            }
        });
        setVisible(((Float) this.inOutAnimation.mo65219h()).floatValue() == 1.0f);
        addAnimation(this.inOutAnimation);
    }

    public void addAnimation(@Nullable AbstractC20371a abstractC20371a) {
        if (abstractC20371a == null) {
            return;
        }
        this.animations.add(abstractC20371a);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    @CallSuper
    public <T> void addValueCallback(T t11, @Nullable C22681c c22681c) {
        this.transform.m65271c(t11, c22681c);
    }

    @Override // p486p6.InterfaceC20070e
    public void draw(Canvas canvas, Matrix matrix, int i11, @Nullable C4025a c4025a) {
        Paint paint;
        Integer num;
        AbstractC3973d.m16673b(this.drawTraceName);
        if (!this.visible || this.layerModel.isHidden()) {
            AbstractC3973d.m16674c(this.drawTraceName);
            return;
        }
        buildParentLayerListIfNeeded();
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("Layer#parentMatrix");
        }
        this.matrix.reset();
        this.matrix.set(matrix);
        for (int size = this.parentLayers.size() - 1; size >= 0; size--) {
            this.matrix.preConcat(this.parentLayers.get(size).transform.m65274f());
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("Layer#parentMatrix");
        }
        AbstractC20371a abstractC20371aM65276h = this.transform.m65276h();
        int iIntValue = (int) ((((i11 / 255.0f) * ((abstractC20371aM65276h == null || (num = (Integer) abstractC20371aM65276h.mo65219h()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
        if (!hasMatteOnThisLayer() && !hasMasksOnThisLayer() && getBlendMode() == LBlendMode.NORMAL) {
            this.matrix.preConcat(this.transform.m65274f());
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16673b("Layer#drawLayer");
            }
            drawLayer(canvas, this.matrix, iIntValue, c4025a);
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("Layer#drawLayer");
            }
            recordRenderTime(AbstractC3973d.m16674c(this.drawTraceName));
            return;
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("Layer#computeBounds");
        }
        getBounds(this.rect, this.matrix, false);
        intersectBoundsWithMatte(this.rect, matrix);
        this.matrix.preConcat(this.transform.m65274f());
        intersectBoundsWithMask(this.rect, this.matrix);
        this.canvasBounds.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.canvasMatrix);
        if (!this.canvasMatrix.isIdentity()) {
            Matrix matrix2 = this.canvasMatrix;
            matrix2.invert(matrix2);
            this.canvasMatrix.mapRect(this.canvasBounds);
        }
        if (!this.rect.intersect(this.canvasBounds)) {
            this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("Layer#computeBounds");
        }
        if (this.rect.width() >= 1.0f && this.rect.height() >= 1.0f) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16673b("Layer#saveLayer");
            }
            this.contentPaint.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            AbstractC21375d.m68596c(this.contentPaint, getBlendMode().toNativeBlendMode());
            AbstractC22418k.m71533n(canvas, this.rect, this.contentPaint);
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("Layer#saveLayer");
            }
            if (getBlendMode() != LBlendMode.MULTIPLY) {
                clearCanvas(canvas);
            } else {
                if (this.solidWhitePaint == null) {
                    C19577a c19577a = new C19577a();
                    this.solidWhitePaint = c19577a;
                    c19577a.setColor(-1);
                }
                RectF rectF = this.rect;
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.solidWhitePaint);
            }
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16673b("Layer#drawLayer");
            }
            drawLayer(canvas, this.matrix, iIntValue, c4025a);
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("Layer#drawLayer");
            }
            if (hasMasksOnThisLayer()) {
                applyMasks(canvas, this.matrix);
            }
            if (hasMatteOnThisLayer()) {
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16673b("Layer#drawMatte");
                    AbstractC3973d.m16673b("Layer#saveLayer");
                }
                AbstractC22418k.m71534o(canvas, this.rect, this.mattePaint, 19);
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16674c("Layer#saveLayer");
                }
                clearCanvas(canvas);
                this.matteLayer.draw(canvas, matrix, i11, null);
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16673b("Layer#restoreLayer");
                }
                canvas.restore();
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16674c("Layer#restoreLayer");
                    AbstractC3973d.m16674c("Layer#drawMatte");
                }
            }
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16673b("Layer#restoreLayer");
            }
            canvas.restore();
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("Layer#restoreLayer");
            }
        }
        if (this.outlineMasksAndMattes && (paint = this.outlineMasksAndMattesPaint) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.outlineMasksAndMattesPaint.setColor(-251901);
            this.outlineMasksAndMattesPaint.setStrokeWidth(4.0f);
            canvas.drawRect(this.rect, this.outlineMasksAndMattesPaint);
            this.outlineMasksAndMattesPaint.setStyle(Paint.Style.FILL);
            this.outlineMasksAndMattesPaint.setColor(1357638635);
            canvas.drawRect(this.rect, this.outlineMasksAndMattesPaint);
        }
        recordRenderTime(AbstractC3973d.m16674c(this.drawTraceName));
    }

    public abstract void drawLayer(Canvas canvas, Matrix matrix, int i11, @Nullable C4025a c4025a);

    public LBlendMode getBlendMode() {
        return this.layerModel.getBlendMode();
    }

    @Nullable
    public BlurEffect getBlurEffect() {
        return this.layerModel.getBlurEffect();
    }

    public BlurMaskFilter getBlurMaskFilter(float f11) {
        if (this.blurMaskFilterRadius == f11) {
            return this.blurMaskFilter;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f11 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.blurMaskFilter = blurMaskFilter;
        this.blurMaskFilterRadius = f11;
        return blurMaskFilter;
    }

    @Override // p486p6.InterfaceC20070e
    @CallSuper
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        buildParentLayerListIfNeeded();
        this.boundsMatrix.set(matrix);
        if (z11) {
            List<BaseLayer> list = this.parentLayers;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.boundsMatrix.preConcat(this.parentLayers.get(size).transform.m65274f());
                }
            } else {
                BaseLayer baseLayer = this.parentLayer;
                if (baseLayer != null) {
                    this.boundsMatrix.preConcat(baseLayer.transform.m65274f());
                }
            }
        }
        this.boundsMatrix.preConcat(this.transform.m65274f());
    }

    @Nullable
    public C22024j getDropShadowEffect() {
        return this.layerModel.getDropShadowEffect();
    }

    public Layer getLayerModel() {
        return this.layerModel;
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.layerModel.getName();
    }

    public boolean hasMasksOnThisLayer() {
        C20378h c20378h = this.mask;
        return (c20378h == null || c20378h.m65251a().isEmpty()) ? false : true;
    }

    public boolean hasMatteOnThisLayer() {
        return this.matteLayer != null;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        invalidateSelf();
    }

    public void removeAnimation(AbstractC20371a abstractC20371a) {
        this.animations.remove(abstractC20371a);
    }

    public void resolveChildKeyPath(KeyPath keyPath, int i11, List<KeyPath> list, KeyPath keyPath2) {
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List<KeyPath> list, KeyPath keyPath2) {
        BaseLayer baseLayer = this.matteLayer;
        if (baseLayer != null) {
            KeyPath keyPathAddKey = keyPath2.addKey(baseLayer.getName());
            if (keyPath.fullyResolvesTo(this.matteLayer.getName(), i11)) {
                list.add(keyPathAddKey.resolve(this.matteLayer));
            }
            if (keyPath.matches(this.matteLayer.getName(), i11) && keyPath.propagateToChildren(getName(), i11)) {
                this.matteLayer.resolveChildKeyPath(keyPath, keyPath.incrementDepthBy(this.matteLayer.getName(), i11) + i11, list, keyPathAddKey);
            }
        }
        if (keyPath.matches(getName(), i11)) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.addKey(getName());
                if (keyPath.fullyResolvesTo(getName(), i11)) {
                    list.add(keyPath2.resolve(this));
                }
            }
            if (keyPath.propagateToChildren(getName(), i11)) {
                resolveChildKeyPath(keyPath, i11 + keyPath.incrementDepthBy(getName(), i11), list, keyPath2);
            }
        }
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List<InterfaceC20068c> list, List<InterfaceC20068c> list2) {
    }

    public void setMatteLayer(@Nullable BaseLayer baseLayer) {
        this.matteLayer = baseLayer;
    }

    public void setOutlineMasksAndMattes(boolean z11) {
        if (z11 && this.outlineMasksAndMattesPaint == null) {
            this.outlineMasksAndMattesPaint = new C19577a();
        }
        this.outlineMasksAndMattes = z11;
    }

    public void setParentLayer(@Nullable BaseLayer baseLayer) {
        this.parentLayer = baseLayer;
    }

    public void setProgress(@FloatRange float f11) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("BaseLayer#setProgress");
            AbstractC3973d.m16673b("BaseLayer#setProgress.transform");
        }
        this.transform.m65278j(f11);
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("BaseLayer#setProgress.transform");
        }
        if (this.mask != null) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16673b("BaseLayer#setProgress.mask");
            }
            for (int i11 = 0; i11 < this.mask.m65251a().size(); i11++) {
                ((AbstractC20371a) this.mask.m65251a().get(i11)).mo65225n(f11);
            }
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("BaseLayer#setProgress.mask");
            }
        }
        if (this.inOutAnimation != null) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16673b("BaseLayer#setProgress.inout");
            }
            this.inOutAnimation.mo65225n(f11);
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("BaseLayer#setProgress.inout");
            }
        }
        if (this.matteLayer != null) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16673b("BaseLayer#setProgress.matte");
            }
            this.matteLayer.setProgress(f11);
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("BaseLayer#setProgress.matte");
            }
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("BaseLayer#setProgress.animations." + this.animations.size());
        }
        for (int i12 = 0; i12 < this.animations.size(); i12++) {
            this.animations.get(i12).mo65225n(f11);
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("BaseLayer#setProgress.animations." + this.animations.size());
            AbstractC3973d.m16674c("BaseLayer#setProgress");
        }
    }
}
