package p638u6;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p669v6.AbstractC22416i;

/* renamed from: u6.h0 */
/* loaded from: classes3.dex */
public class C22021h0 implements InterfaceC22033n0 {

    /* renamed from: a */
    public static final C22021h0 f65489a = new C22021h0();

    /* renamed from: b */
    public static final JsonReader.C4005a f65490b = JsonReader.C4005a.m16749a("c", MtopJSBridge.MtopJSParam.f38572V, "i", "o");

    @Override // p638u6.InterfaceC22033n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ShapeData mo70201a(JsonReader jsonReader, float f11) {
        if (jsonReader.mo16748t() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo16738b();
        }
        jsonReader.mo16739c();
        List listM70265f = null;
        List listM70265f2 = null;
        List listM70265f3 = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65490b);
            if (iMo16734G == 0) {
                zMo16743i = jsonReader.mo16743i();
            } else if (iMo16734G == 1) {
                listM70265f = AbstractC22038s.m70265f(jsonReader, f11);
            } else if (iMo16734G == 2) {
                listM70265f2 = AbstractC22038s.m70265f(jsonReader, f11);
            } else if (iMo16734G != 3) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                listM70265f3 = AbstractC22038s.m70265f(jsonReader, f11);
            }
        }
        jsonReader.mo16741g();
        if (jsonReader.mo16748t() == JsonReader.Token.END_ARRAY) {
            jsonReader.mo16740e();
        }
        if (listM70265f == null || listM70265f2 == null || listM70265f3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM70265f.isEmpty()) {
            return new ShapeData(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listM70265f.size();
        PointF pointF = (PointF) listM70265f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 1; i11 < size; i11++) {
            PointF pointF2 = (PointF) listM70265f.get(i11);
            int i12 = i11 - 1;
            arrayList.add(new CubicCurveData(AbstractC22416i.m71508a((PointF) listM70265f.get(i12), (PointF) listM70265f3.get(i12)), AbstractC22416i.m71508a(pointF2, (PointF) listM70265f2.get(i11)), pointF2));
        }
        if (zMo16743i) {
            PointF pointF3 = (PointF) listM70265f.get(0);
            int i13 = size - 1;
            arrayList.add(new CubicCurveData(AbstractC22416i.m71508a((PointF) listM70265f.get(i13), (PointF) listM70265f3.get(i13)), AbstractC22416i.m71508a(pointF3, (PointF) listM70265f2.get(0)), pointF3));
        }
        return new ShapeData(pointF, zMo16743i, arrayList);
    }
}
