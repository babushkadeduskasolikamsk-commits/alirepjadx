package p638u6;

import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.n */
/* loaded from: classes3.dex */
public abstract class AbstractC22032n {

    /* renamed from: a */
    public static final JsonReader.C4005a f65514a = JsonReader.C4005a.m16749a("fFamily", "fName", "fStyle", "ascent");

    /* renamed from: a */
    public static Font m70251a(JsonReader jsonReader) {
        jsonReader.mo16739c();
        String strMo16747n = null;
        String strMo16747n2 = null;
        String strMo16747n3 = null;
        float fMo16744j = 0.0f;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65514a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                strMo16747n2 = jsonReader.mo16747n();
            } else if (iMo16734G == 2) {
                strMo16747n3 = jsonReader.mo16747n();
            } else if (iMo16734G != 3) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                fMo16744j = (float) jsonReader.mo16744j();
            }
        }
        jsonReader.mo16741g();
        return new Font(strMo16747n, strMo16747n2, strMo16747n3, fMo16744j);
    }
}
