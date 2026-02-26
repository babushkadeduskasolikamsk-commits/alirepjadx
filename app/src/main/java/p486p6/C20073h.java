package p486p6;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.C1399m;
import com.airbnb.lottie.AbstractC3973d;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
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
import p699w6.C22681c;

/* renamed from: p6.h */
/* loaded from: classes3.dex */
public class C20073h implements InterfaceC20070e, AbstractC20371a.b, InterfaceC20076k {

    /* renamed from: a */
    public final String f58895a;

    /* renamed from: b */
    public final boolean f58896b;

    /* renamed from: c */
    public final BaseLayer f58897c;

    /* renamed from: d */
    public final C1399m f58898d = new C1399m();

    /* renamed from: e */
    public final C1399m f58899e = new C1399m();

    /* renamed from: f */
    public final Path f58900f;

    /* renamed from: g */
    public final Paint f58901g;

    /* renamed from: h */
    public final RectF f58902h;

    /* renamed from: i */
    public final List f58903i;

    /* renamed from: j */
    public final GradientType f58904j;

    /* renamed from: k */
    public final AbstractC20371a f58905k;

    /* renamed from: l */
    public final AbstractC20371a f58906l;

    /* renamed from: m */
    public final AbstractC20371a f58907m;

    /* renamed from: n */
    public final AbstractC20371a f58908n;

    /* renamed from: o */
    public AbstractC20371a f58909o;

    /* renamed from: p */
    public C20387q f58910p;

    /* renamed from: q */
    public final LottieDrawable f58911q;

    /* renamed from: r */
    public final int f58912r;

    /* renamed from: s */
    public AbstractC20371a f58913s;

    /* renamed from: t */
    public float f58914t;

    public C20073h(LottieDrawable lottieDrawable, C3983i c3983i, BaseLayer baseLayer, GradientFill gradientFill) {
        Path path = new Path();
        this.f58900f = path;
        this.f58901g = new C19577a(1);
        this.f58902h = new RectF();
        this.f58903i = new ArrayList();
        this.f58914t = 0.0f;
        this.f58897c = baseLayer;
        this.f58895a = gradientFill.getName();
        this.f58896b = gradientFill.isHidden();
        this.f58911q = lottieDrawable;
        this.f58904j = gradientFill.getGradientType();
        path.setFillType(gradientFill.getFillType());
        this.f58912r = (int) (c3983i.m16687d() / 32.0f);
        AbstractC20371a abstractC20371aCreateAnimation = gradientFill.getGradientColor().createAnimation();
        this.f58905k = abstractC20371aCreateAnimation;
        abstractC20371aCreateAnimation.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
        AbstractC20371a abstractC20371aCreateAnimation2 = gradientFill.getOpacity().createAnimation();
        this.f58906l = abstractC20371aCreateAnimation2;
        abstractC20371aCreateAnimation2.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation2);
        AbstractC20371a abstractC20371aCreateAnimation3 = gradientFill.getStartPoint().createAnimation();
        this.f58907m = abstractC20371aCreateAnimation3;
        abstractC20371aCreateAnimation3.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation3);
        AbstractC20371a abstractC20371aCreateAnimation4 = gradientFill.getEndPoint().createAnimation();
        this.f58908n = abstractC20371aCreateAnimation4;
        abstractC20371aCreateAnimation4.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation4);
        if (baseLayer.getBlurEffect() != null) {
            C20374d c20374dCreateAnimation = baseLayer.getBlurEffect().getBlurriness().createAnimation();
            this.f58913s = c20374dCreateAnimation;
            c20374dCreateAnimation.m65212a(this);
            baseLayer.addAnimation(this.f58913s);
        }
    }

    /* renamed from: c */
    private int[] m64402c(int[] iArr) {
        C20387q c20387q = this.f58910p;
        if (c20387q != null) {
            Integer[] numArr = (Integer[]) c20387q.mo65219h();
            int i11 = 0;
            if (iArr.length == numArr.length) {
                while (i11 < iArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i11 < numArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            }
        }
        return iArr;
    }

    /* renamed from: d */
    private int m64403d() {
        int iRound = Math.round(this.f58907m.m65217f() * this.f58912r);
        int iRound2 = Math.round(this.f58908n.m65217f() * this.f58912r);
        int iRound3 = Math.round(this.f58905k.m65217f() * this.f58912r);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    /* renamed from: e */
    private LinearGradient m64404e() {
        long jM64403d = m64403d();
        LinearGradient linearGradient = (LinearGradient) this.f58898d.m5562f(jM64403d);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f58907m.mo65219h();
        PointF pointF2 = (PointF) this.f58908n.mo65219h();
        GradientColor gradientColor = (GradientColor) this.f58905k.mo65219h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m64402c(gradientColor.getColors()), gradientColor.getPositions(), Shader.TileMode.CLAMP);
        this.f58898d.mo5566m(jM64403d, linearGradient2);
        return linearGradient2;
    }

    /* renamed from: f */
    private RadialGradient m64405f() {
        long jM64403d = m64403d();
        RadialGradient radialGradient = (RadialGradient) this.f58899e.m5562f(jM64403d);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f58907m.mo65219h();
        PointF pointF2 = (PointF) this.f58908n.mo65219h();
        GradientColor gradientColor = (GradientColor) this.f58905k.mo65219h();
        int[] iArrM64402c = m64402c(gradientColor.getColors());
        float[] positions = gradientColor.getPositions();
        float f11 = pointF.x;
        float f12 = pointF.y;
        float fHypot = (float) Math.hypot(pointF2.x - f11, pointF2.y - f12);
        RadialGradient radialGradient2 = new RadialGradient(f11, f12, fHypot <= 0.0f ? 0.001f : fHypot, iArrM64402c, positions, Shader.TileMode.CLAMP);
        this.f58899e.mo5566m(jM64403d, radialGradient2);
        return radialGradient2;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        if (obj == InterfaceC3992m0.f13495d) {
            this.f58906l.m65226o(c22681c);
            return;
        }
        if (obj == InterfaceC3992m0.f13486K) {
            AbstractC20371a abstractC20371a = this.f58909o;
            if (abstractC20371a != null) {
                this.f58897c.removeAnimation(abstractC20371a);
            }
            if (c22681c == null) {
                this.f58909o = null;
                return;
            }
            C20387q c20387q = new C20387q(c22681c);
            this.f58909o = c20387q;
            c20387q.m65212a(this);
            this.f58897c.addAnimation(this.f58909o);
            return;
        }
        if (obj != InterfaceC3992m0.f13487L) {
            if (obj == InterfaceC3992m0.f13501j) {
                AbstractC20371a abstractC20371a2 = this.f58913s;
                if (abstractC20371a2 != null) {
                    abstractC20371a2.m65226o(c22681c);
                    return;
                }
                C20387q c20387q2 = new C20387q(c22681c);
                this.f58913s = c20387q2;
                c20387q2.m65212a(this);
                this.f58897c.addAnimation(this.f58913s);
                return;
            }
            return;
        }
        C20387q c20387q3 = this.f58910p;
        if (c20387q3 != null) {
            this.f58897c.removeAnimation(c20387q3);
        }
        if (c22681c == null) {
            this.f58910p = null;
            return;
        }
        this.f58898d.m5559c();
        this.f58899e.m5559c();
        C20387q c20387q4 = new C20387q(c22681c);
        this.f58910p = c20387q4;
        c20387q4.m65212a(this);
        this.f58897c.addAnimation(this.f58910p);
    }

    @Override // p486p6.InterfaceC20070e
    public void draw(Canvas canvas, Matrix matrix, int i11, C4025a c4025a) {
        if (this.f58896b) {
            return;
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("GradientFillContent#draw");
        }
        this.f58900f.reset();
        for (int i12 = 0; i12 < this.f58903i.size(); i12++) {
            this.f58900f.addPath(((InterfaceC20078m) this.f58903i.get(i12)).getPath(), matrix);
        }
        this.f58900f.computeBounds(this.f58902h, false);
        Shader shaderM64404e = this.f58904j == GradientType.LINEAR ? m64404e() : m64405f();
        shaderM64404e.setLocalMatrix(matrix);
        this.f58901g.setShader(shaderM64404e);
        AbstractC20371a abstractC20371a = this.f58909o;
        if (abstractC20371a != null) {
            this.f58901g.setColorFilter((ColorFilter) abstractC20371a.mo65219h());
        }
        AbstractC20371a abstractC20371a2 = this.f58913s;
        if (abstractC20371a2 != null) {
            float fFloatValue = ((Float) abstractC20371a2.mo65219h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f58901g.setMaskFilter(null);
            } else if (fFloatValue != this.f58914t) {
                this.f58901g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f58914t = fFloatValue;
        }
        float fIntValue = ((Integer) this.f58906l.mo65219h()).intValue() / 100.0f;
        this.f58901g.setAlpha(AbstractC22416i.m71510c((int) (i11 * fIntValue), 0, KotlinVersion.MAX_COMPONENT_VALUE));
        if (c4025a != null) {
            c4025a.m16834c((int) (fIntValue * 255.0f), this.f58901g);
        }
        canvas.drawPath(this.f58900f, this.f58901g);
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("GradientFillContent#draw");
        }
    }

    @Override // p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        this.f58900f.reset();
        for (int i11 = 0; i11 < this.f58903i.size(); i11++) {
            this.f58900f.addPath(((InterfaceC20078m) this.f58903i.get(i11)).getPath(), matrix);
        }
        this.f58900f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58895a;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        this.f58911q.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List list, KeyPath keyPath2) {
        AbstractC22416i.m71518k(keyPath, i11, list, keyPath2, this);
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List list, List list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) list2.get(i11);
            if (interfaceC20068c instanceof InterfaceC20078m) {
                this.f58903i.add((InterfaceC20078m) interfaceC20068c);
            }
        }
    }
}
