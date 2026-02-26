package p509q6;

import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.List;
import p486p6.InterfaceC20084s;
import p669v6.AbstractC22416i;
import p699w6.C22679a;
import p699w6.C22681c;

/* renamed from: q6.m */
/* loaded from: classes3.dex */
public class C20383m extends AbstractC20371a {

    /* renamed from: i */
    public final ShapeData f60008i;

    /* renamed from: j */
    public final Path f60009j;

    /* renamed from: k */
    public Path f60010k;

    /* renamed from: l */
    public Path f60011l;

    /* renamed from: m */
    public List f60012m;

    public C20383m(List list) {
        super(list);
        this.f60008i = new ShapeData();
        this.f60009j = new Path();
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: p */
    public boolean mo65227p() {
        List list = this.f60012m;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Path mo65220i(C22679a c22679a, float f11) {
        ShapeData shapeData = (ShapeData) c22679a.f67420b;
        ShapeData shapeData2 = (ShapeData) c22679a.f67421c;
        this.f60008i.interpolateBetween(shapeData, shapeData2 == null ? shapeData : shapeData2, f11);
        ShapeData shapeDataMo64419a = this.f60008i;
        List list = this.f60012m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                shapeDataMo64419a = ((InterfaceC20084s) this.f60012m.get(size)).mo64419a(shapeDataMo64419a);
            }
        }
        AbstractC22416i.m71515h(shapeDataMo64419a, this.f60009j);
        if (this.f59975e == null) {
            return this.f60009j;
        }
        if (this.f60010k == null) {
            this.f60010k = new Path();
            this.f60011l = new Path();
        }
        AbstractC22416i.m71515h(shapeData, this.f60010k);
        if (shapeData2 != null) {
            AbstractC22416i.m71515h(shapeData2, this.f60011l);
        }
        C22681c c22681c = this.f59975e;
        float f12 = c22679a.f67425g;
        float fFloatValue = c22679a.f67426h.floatValue();
        Path path = this.f60010k;
        return (Path) c22681c.m72254b(f12, fFloatValue, path, shapeData2 == null ? path : this.f60011l, f11, m65216e(), m65217f());
    }

    /* renamed from: s */
    public void m65261s(List list) {
        this.f60012m = list;
    }
}
