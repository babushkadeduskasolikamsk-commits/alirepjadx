package p638u6;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.b0 */
/* loaded from: classes3.dex */
public class C22009b0 implements InterfaceC22033n0 {

    /* renamed from: a */
    public static final C22009b0 f65476a = new C22009b0();

    @Override // p638u6.InterfaceC22033n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo70201a(JsonReader jsonReader, float f11) {
        JsonReader.Token tokenMo16748t = jsonReader.mo16748t();
        if (tokenMo16748t == JsonReader.Token.BEGIN_ARRAY) {
            return AbstractC22038s.m70264e(jsonReader, f11);
        }
        if (tokenMo16748t == JsonReader.Token.BEGIN_OBJECT) {
            return AbstractC22038s.m70264e(jsonReader, f11);
        }
        if (tokenMo16748t == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.mo16744j()) * f11, ((float) jsonReader.mo16744j()) * f11);
            while (jsonReader.mo16742h()) {
                jsonReader.mo16736K();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenMo16748t);
    }
}
