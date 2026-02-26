package p486p6;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.C1399m;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.C4025a;
import p509q6.AbstractC20371a;
import p509q6.C20387q;
import p699w6.C22681c;

/* renamed from: p6.i */
/* loaded from: classes3.dex */
public class C20074i extends AbstractC20066a {

    /* renamed from: A */
    public C20387q f58915A;

    /* renamed from: q */
    public final String f58916q;

    /* renamed from: r */
    public final boolean f58917r;

    /* renamed from: s */
    public final C1399m f58918s;

    /* renamed from: t */
    public final C1399m f58919t;

    /* renamed from: u */
    public final RectF f58920u;

    /* renamed from: v */
    public final GradientType f58921v;

    /* renamed from: w */
    public final int f58922w;

    /* renamed from: x */
    public final AbstractC20371a f58923x;

    /* renamed from: y */
    public final AbstractC20371a f58924y;

    /* renamed from: z */
    public final AbstractC20371a f58925z;

    public C20074i(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientStroke gradientStroke) {
        super(lottieDrawable, baseLayer, gradientStroke.getCapType().toPaintCap(), gradientStroke.getJoinType().toPaintJoin(), gradientStroke.getMiterLimit(), gradientStroke.getOpacity(), gradientStroke.getWidth(), gradientStroke.getLineDashPattern(), gradientStroke.getDashOffset());
        this.f58918s = new C1399m();
        this.f58919t = new C1399m();
        this.f58920u = new RectF();
        this.f58916q = gradientStroke.getName();
        this.f58921v = gradientStroke.getGradientType();
        this.f58917r = gradientStroke.isHidden();
        this.f58922w = (int) (lottieDrawable.getComposition().m16687d() / 32.0f);
        AbstractC20371a abstractC20371aCreateAnimation = gradientStroke.getGradientColor().createAnimation();
        this.f58923x = abstractC20371aCreateAnimation;
        abstractC20371aCreateAnimation.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
        AbstractC20371a abstractC20371aCreateAnimation2 = gradientStroke.getStartPoint().createAnimation();
        this.f58924y = abstractC20371aCreateAnimation2;
        abstractC20371aCreateAnimation2.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation2);
        AbstractC20371a abstractC20371aCreateAnimation3 = gradientStroke.getEndPoint().createAnimation();
        this.f58925z = abstractC20371aCreateAnimation3;
        abstractC20371aCreateAnimation3.m65212a(this);
        baseLayer.addAnimation(abstractC20371aCreateAnimation3);
    }

    @Override // p486p6.AbstractC20066a, com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        super.addValueCallback(obj, c22681c);
        if (obj == InterfaceC3992m0.f13487L) {
            C20387q c20387q = this.f58915A;
            if (c20387q != null) {
                this.f58849f.removeAnimation(c20387q);
            }
            if (c22681c == null) {
                this.f58915A = null;
                return;
            }
            C20387q c20387q2 = new C20387q(c22681c);
            this.f58915A = c20387q2;
            c20387q2.m65212a(this);
            this.f58849f.addAnimation(this.f58915A);
        }
    }

    @Override // p486p6.AbstractC20066a, p486p6.InterfaceC20070e
    public void draw(Canvas canvas, Matrix matrix, int i11, C4025a c4025a) {
        if (this.f58917r) {
            return;
        }
        getBounds(this.f58920u, matrix, false);
        this.f58852i.setShader(this.f58921v == GradientType.LINEAR ? m64408g() : m64409h());
        super.draw(canvas, matrix, i11, c4025a);
    }

    /* renamed from: e */
    public final int[] m64406e(int[] iArr) {
        C20387q c20387q = this.f58915A;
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

    /* renamed from: f */
    public final int m64407f() {
        int iRound = Math.round(this.f58924y.m65217f() * this.f58922w);
        int iRound2 = Math.round(this.f58925z.m65217f() * this.f58922w);
        int iRound3 = Math.round(this.f58923x.m65217f() * this.f58922w);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    /* renamed from: g */
    public final LinearGradient m64408g() {
        long jM64407f = m64407f();
        LinearGradient linearGradient = (LinearGradient) this.f58918s.m5562f(jM64407f);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f58924y.mo65219h();
        PointF pointF2 = (PointF) this.f58925z.mo65219h();
        GradientColor gradientColor = (GradientColor) this.f58923x.mo65219h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m64406e(gradientColor.getColors()), gradientColor.getPositions(), Shader.TileMode.CLAMP);
        this.f58918s.mo5566m(jM64407f, linearGradient2);
        return linearGradient2;
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58916q;
    }

    /* renamed from: h */
    public final RadialGradient m64409h() {
        long jM64407f = m64407f();
        RadialGradient radialGradient = (RadialGradient) this.f58919t.m5562f(jM64407f);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f58924y.mo65219h();
        PointF pointF2 = (PointF) this.f58925z.mo65219h();
        GradientColor gradientColor = (GradientColor) this.f58923x.mo65219h();
        int[] iArrM64406e = m64406e(gradientColor.getColors());
        float[] positions = gradientColor.getPositions();
        RadialGradient radialGradient2 = new RadialGradient(pointF.x, pointF.y, (float) Math.hypot(pointF2.x - r7, pointF2.y - r8), iArrM64406e, positions, Shader.TileMode.CLAMP);
        this.f58919t.mo5566m(jM64407f, radialGradient2);
        return radialGradient2;
    }
}
