package p486p6;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;
import p509q6.AbstractC20371a;

/* renamed from: p6.q */
/* loaded from: classes3.dex */
public class C20082q implements InterfaceC20084s, AbstractC20371a.b {

    /* renamed from: a */
    public final LottieDrawable f58973a;

    /* renamed from: b */
    public final String f58974b;

    /* renamed from: c */
    public final AbstractC20371a f58975c;

    /* renamed from: d */
    public ShapeData f58976d;

    public C20082q(LottieDrawable lottieDrawable, BaseLayer baseLayer, RoundedCorners roundedCorners) {
        this.f58973a = lottieDrawable;
        this.f58974b = roundedCorners.getName();
        AbstractC20371a abstractC20371aCreateAnimation = roundedCorners.getCornerRadius().createAnimation();
        this.f58975c = abstractC20371aCreateAnimation;
        baseLayer.addAnimation(abstractC20371aCreateAnimation);
        abstractC20371aCreateAnimation.m65212a(this);
    }

    /* renamed from: c */
    public static int m64417c(int i11, int i12) {
        int i13 = i11 / i12;
        return ((i11 ^ i12) >= 0 || i12 * i13 == i11) ? i13 : i13 - 1;
    }

    /* renamed from: d */
    public static int m64418d(int i11, int i12) {
        return i11 - (m64417c(i11, i12) * i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    @Override // p486p6.InterfaceC20084s
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.airbnb.lottie.model.content.ShapeData mo64419a(com.airbnb.lottie.model.content.ShapeData r19) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p486p6.C20082q.mo64419a(com.airbnb.lottie.model.content.ShapeData):com.airbnb.lottie.model.content.ShapeData");
    }

    @Override // p486p6.InterfaceC20084s
    /* renamed from: b */
    public void mo64420b(AbstractC20371a.b bVar) {
        this.f58975c.m65212a(bVar);
    }

    /* renamed from: e */
    public AbstractC20371a m64421e() {
        return this.f58975c;
    }

    /* renamed from: f */
    public final ShapeData m64422f(ShapeData shapeData) {
        List<CubicCurveData> curves = shapeData.getCurves();
        boolean zIsClosed = shapeData.isClosed();
        int size = curves.size() - 1;
        int i11 = 0;
        while (size >= 0) {
            CubicCurveData cubicCurveData = curves.get(size);
            CubicCurveData cubicCurveData2 = curves.get(m64418d(size - 1, curves.size()));
            PointF vertex = (size != 0 || zIsClosed) ? cubicCurveData2.getVertex() : shapeData.getInitialPoint();
            i11 = (((size != 0 || zIsClosed) ? cubicCurveData2.getControlPoint2() : vertex).equals(vertex) && cubicCurveData.getControlPoint1().equals(vertex) && !(!shapeData.isClosed() && (size == 0 || size == curves.size() - 1))) ? i11 + 2 : i11 + 1;
            size--;
        }
        ShapeData shapeData2 = this.f58976d;
        if (shapeData2 == null || shapeData2.getCurves().size() != i11) {
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.add(new CubicCurveData());
            }
            this.f58976d = new ShapeData(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f58976d.setClosed(zIsClosed);
        return this.f58976d;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        this.f58973a.invalidateSelf();
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List list, List list2) {
    }
}
