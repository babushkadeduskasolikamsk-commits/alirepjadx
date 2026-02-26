package p486p6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.AbstractC3973d;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.C4025a;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinVersion;
import p450o6.C19577a;
import p509q6.AbstractC20371a;
import p509q6.C20374d;
import p509q6.C20387q;
import p669v6.AbstractC22416i;
import p669v6.AbstractC22418k;
import p699w6.C22681c;

/* renamed from: p6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20066a implements AbstractC20371a.b, InterfaceC20076k, InterfaceC20070e {

    /* renamed from: e */
    public final LottieDrawable f58848e;

    /* renamed from: f */
    public final BaseLayer f58849f;

    /* renamed from: h */
    public final float[] f58851h;

    /* renamed from: i */
    public final Paint f58852i;

    /* renamed from: j */
    public final AbstractC20371a f58853j;

    /* renamed from: k */
    public final AbstractC20371a f58854k;

    /* renamed from: l */
    public final List f58855l;

    /* renamed from: m */
    public final AbstractC20371a f58856m;

    /* renamed from: n */
    public AbstractC20371a f58857n;

    /* renamed from: o */
    public AbstractC20371a f58858o;

    /* renamed from: p */
    public float f58859p;

    /* renamed from: a */
    public final PathMeasure f58844a = new PathMeasure();

    /* renamed from: b */
    public final Path f58845b = new Path();

    /* renamed from: c */
    public final Path f58846c = new Path();

    /* renamed from: d */
    public final RectF f58847d = new RectF();

    /* renamed from: g */
    public final List f58850g = new ArrayList();

    /* renamed from: p6.a$b */
    public static final class b {

        /* renamed from: a */
        public final List f58860a;

        /* renamed from: b */
        public final C20086u f58861b;

        public b(C20086u c20086u) {
            this.f58860a = new ArrayList();
            this.f58861b = c20086u;
        }
    }

    public AbstractC20066a(LottieDrawable lottieDrawable, BaseLayer baseLayer, Paint.Cap cap, Paint.Join join, float f11, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List list, AnimatableFloatValue animatableFloatValue2) {
        C19577a c19577a = new C19577a(1);
        this.f58852i = c19577a;
        this.f58859p = 0.0f;
        this.f58848e = lottieDrawable;
        this.f58849f = baseLayer;
        c19577a.setStyle(Paint.Style.STROKE);
        c19577a.setStrokeCap(cap);
        c19577a.setStrokeJoin(join);
        c19577a.setStrokeMiter(f11);
        this.f58854k = animatableIntegerValue.createAnimation();
        this.f58853j = animatableFloatValue.createAnimation();
        if (animatableFloatValue2 == null) {
            this.f58856m = null;
        } else {
            this.f58856m = animatableFloatValue2.createAnimation();
        }
        this.f58855l = new ArrayList(list.size());
        this.f58851h = new float[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f58855l.add(((AnimatableFloatValue) list.get(i11)).createAnimation());
        }
        baseLayer.addAnimation(this.f58854k);
        baseLayer.addAnimation(this.f58853j);
        for (int i12 = 0; i12 < this.f58855l.size(); i12++) {
            baseLayer.addAnimation((AbstractC20371a) this.f58855l.get(i12));
        }
        AbstractC20371a abstractC20371a = this.f58856m;
        if (abstractC20371a != null) {
            baseLayer.addAnimation(abstractC20371a);
        }
        this.f58854k.m65212a(this);
        this.f58853j.m65212a(this);
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((AbstractC20371a) this.f58855l.get(i13)).m65212a(this);
        }
        AbstractC20371a abstractC20371a2 = this.f58856m;
        if (abstractC20371a2 != null) {
            abstractC20371a2.m65212a(this);
        }
        if (baseLayer.getBlurEffect() != null) {
            C20374d c20374dCreateAnimation = baseLayer.getBlurEffect().getBlurriness().createAnimation();
            this.f58858o = c20374dCreateAnimation;
            c20374dCreateAnimation.m65212a(this);
            baseLayer.addAnimation(this.f58858o);
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        if (obj == InterfaceC3992m0.f13495d) {
            this.f58854k.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13510s) {
            this.f58853j.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13486K) {
            AbstractC20371a abstractC20371a = this.f58857n;
            if (abstractC20371a != null) {
                this.f58849f.removeAnimation(abstractC20371a);
            }
            if (c22681c == null) {
                this.f58857n = null;
                return;
            }
            C20387q c20387q = new C20387q(c22681c);
            this.f58857n = c20387q;
            c20387q.m65212a(this);
            this.f58849f.addAnimation(this.f58857n);
            return;
        }
        if (obj == InterfaceC3992m0.f13501j) {
            AbstractC20371a abstractC20371a2 = this.f58858o;
            if (abstractC20371a2 != null) {
                abstractC20371a2.m65226o(c22681c);
                return;
            }
            C20387q c20387q2 = new C20387q(c22681c);
            this.f58858o = c20387q2;
            c20387q2.m65212a(this);
            this.f58849f.addAnimation(this.f58858o);
        }
    }

    /* renamed from: c */
    public final void m64389c() {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("StrokeContent#applyDashPattern");
        }
        if (this.f58855l.isEmpty()) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i11 = 0; i11 < this.f58855l.size(); i11++) {
            this.f58851h[i11] = ((Float) ((AbstractC20371a) this.f58855l.get(i11)).mo65219h()).floatValue();
            if (i11 % 2 == 0) {
                float[] fArr = this.f58851h;
                if (fArr[i11] < 1.0f) {
                    fArr[i11] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f58851h;
                if (fArr2[i11] < 0.1f) {
                    fArr2[i11] = 0.1f;
                }
            }
        }
        AbstractC20371a abstractC20371a = this.f58856m;
        this.f58852i.setPathEffect(new DashPathEffect(this.f58851h, abstractC20371a == null ? 0.0f : ((Float) abstractC20371a.mo65219h()).floatValue()));
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("StrokeContent#applyDashPattern");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0126  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m64390d(android.graphics.Canvas r14, p486p6.AbstractC20066a.b r15) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p486p6.AbstractC20066a.m64390d(android.graphics.Canvas, p6.a$b):void");
    }

    @Override // p486p6.InterfaceC20070e
    public void draw(Canvas canvas, Matrix matrix, int i11, C4025a c4025a) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("StrokeContent#draw");
        }
        if (AbstractC22418k.m71527h(matrix)) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("StrokeContent#draw");
                return;
            }
            return;
        }
        float fIntValue = ((Integer) this.f58854k.mo65219h()).intValue() / 100.0f;
        this.f58852i.setAlpha(AbstractC22416i.m71510c((int) (i11 * fIntValue), 0, KotlinVersion.MAX_COMPONENT_VALUE));
        this.f58852i.setStrokeWidth(((C20374d) this.f58853j).m65245r());
        if (this.f58852i.getStrokeWidth() <= 0.0f) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("StrokeContent#draw");
                return;
            }
            return;
        }
        m64389c();
        AbstractC20371a abstractC20371a = this.f58857n;
        if (abstractC20371a != null) {
            this.f58852i.setColorFilter((ColorFilter) abstractC20371a.mo65219h());
        }
        AbstractC20371a abstractC20371a2 = this.f58858o;
        if (abstractC20371a2 != null) {
            float fFloatValue = ((Float) abstractC20371a2.mo65219h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f58852i.setMaskFilter(null);
            } else if (fFloatValue != this.f58859p) {
                this.f58852i.setMaskFilter(this.f58849f.getBlurMaskFilter(fFloatValue));
            }
            this.f58859p = fFloatValue;
        }
        if (c4025a != null) {
            c4025a.m16834c((int) (fIntValue * 255.0f), this.f58852i);
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i12 = 0; i12 < this.f58850g.size(); i12++) {
            b bVar = (b) this.f58850g.get(i12);
            if (bVar.f58861b != null) {
                m64390d(canvas, bVar);
            } else {
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16673b("StrokeContent#buildPath");
                }
                this.f58845b.reset();
                for (int size = bVar.f58860a.size() - 1; size >= 0; size--) {
                    this.f58845b.addPath(((InterfaceC20078m) bVar.f58860a.get(size)).getPath());
                }
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16674c("StrokeContent#buildPath");
                    AbstractC3973d.m16673b("StrokeContent#drawPath");
                }
                canvas.drawPath(this.f58845b, this.f58852i);
                if (AbstractC3973d.m16679h()) {
                    AbstractC3973d.m16674c("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("StrokeContent#draw");
        }
    }

    @Override // p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("StrokeContent#getBounds");
        }
        this.f58845b.reset();
        for (int i11 = 0; i11 < this.f58850g.size(); i11++) {
            b bVar = (b) this.f58850g.get(i11);
            for (int i12 = 0; i12 < bVar.f58860a.size(); i12++) {
                this.f58845b.addPath(((InterfaceC20078m) bVar.f58860a.get(i12)).getPath(), matrix);
            }
        }
        this.f58845b.computeBounds(this.f58847d, false);
        float fM65245r = ((C20374d) this.f58853j).m65245r();
        RectF rectF2 = this.f58847d;
        float f11 = fM65245r / 2.0f;
        rectF2.set(rectF2.left - f11, rectF2.top - f11, rectF2.right + f11, rectF2.bottom + f11);
        rectF.set(this.f58847d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("StrokeContent#getBounds");
        }
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        this.f58848e.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List list, KeyPath keyPath2) {
        AbstractC22416i.m71518k(keyPath, i11, list, keyPath2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // p486p6.InterfaceC20068c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setContents(java.util.List r8, java.util.List r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            p6.c r3 = (p486p6.InterfaceC20068c) r3
            boolean r4 = r3 instanceof p486p6.C20086u
            if (r4 == 0) goto L1f
            p6.u r3 = (p486p6.C20086u) r3
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r4 = r3.m64428g()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r5 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.m64424c(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            p6.c r3 = (p486p6.InterfaceC20068c) r3
            boolean r4 = r3 instanceof p486p6.C20086u
            if (r4 == 0) goto L55
            r4 = r3
            p6.u r4 = (p486p6.C20086u) r4
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r5 = r4.m64428g()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r6 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List r3 = r7.f58850g
            r3.add(r0)
        L4c:
            p6.a$b r0 = new p6.a$b
            r0.<init>(r4)
            r4.m64424c(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof p486p6.InterfaceC20078m
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            p6.a$b r0 = new p6.a$b
            r0.<init>(r2)
        L60:
            java.util.List r4 = p486p6.AbstractC20066a.b.m64391a(r0)
            p6.m r3 = (p486p6.InterfaceC20078m) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List r8 = r7.f58850g
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p486p6.AbstractC20066a.setContents(java.util.List, java.util.List):void");
    }
}
