package p638u6;

import com.airbnb.lottie.parser.moshi.JsonReader;
import p699w6.C22682d;

/* renamed from: u6.g0 */
/* loaded from: classes3.dex */
public class C22019g0 implements InterfaceC22033n0 {

    /* renamed from: a */
    public static final C22019g0 f65487a = new C22019g0();

    @Override // p638u6.InterfaceC22033n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C22682d mo70201a(JsonReader jsonReader, float f11) {
        boolean z11 = jsonReader.mo16748t() == JsonReader.Token.BEGIN_ARRAY;
        if (z11) {
            jsonReader.mo16738b();
        }
        float fMo16744j = (float) jsonReader.mo16744j();
        float fMo16744j2 = (float) jsonReader.mo16744j();
        while (jsonReader.mo16742h()) {
            jsonReader.mo16736K();
        }
        if (z11) {
            jsonReader.mo16740e();
        }
        return new C22682d((fMo16744j / 100.0f) * f11, (fMo16744j2 / 100.0f) * f11);
    }
}
