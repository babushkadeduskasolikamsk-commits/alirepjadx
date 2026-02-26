package p509q6;

import com.airbnb.lottie.model.content.GradientColor;
import java.util.List;
import p699w6.C22679a;

/* renamed from: q6.e */
/* loaded from: classes3.dex */
public class C20375e extends AbstractC20377g {

    /* renamed from: i */
    public final GradientColor f59995i;

    public C20375e(List list) {
        super(list);
        int iMax = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            GradientColor gradientColor = (GradientColor) ((C22679a) list.get(i11)).f67420b;
            if (gradientColor != null) {
                iMax = Math.max(iMax, gradientColor.getSize());
            }
        }
        this.f59995i = new GradientColor(new float[iMax], new int[iMax]);
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public GradientColor mo65220i(C22679a c22679a, float f11) {
        this.f59995i.lerp((GradientColor) c22679a.f67420b, (GradientColor) c22679a.f67421c, f11);
        return this.f59995i;
    }
}
