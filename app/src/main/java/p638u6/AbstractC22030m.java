package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* renamed from: u6.m */
/* loaded from: classes3.dex */
public abstract class AbstractC22030m {

    /* renamed from: a */
    public static final JsonReader.C4005a f65511a = JsonReader.C4005a.m16749a("ch", "size", "w", "style", "fFamily", "data");

    /* renamed from: b */
    public static final JsonReader.C4005a f65512b = JsonReader.C4005a.m16749a("shapes");

    /* renamed from: a */
    public static FontCharacter m70249a(JsonReader jsonReader, C3983i c3983i) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo16739c();
        double dMo16744j = 0.0d;
        String strMo16747n = null;
        String strMo16747n2 = null;
        double dMo16744j2 = 0.0d;
        char cCharAt = 0;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65511a);
            if (iMo16734G == 0) {
                cCharAt = jsonReader.mo16747n().charAt(0);
            } else if (iMo16734G == 1) {
                dMo16744j2 = jsonReader.mo16744j();
            } else if (iMo16734G == 2) {
                dMo16744j = jsonReader.mo16744j();
            } else if (iMo16734G == 3) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 4) {
                strMo16747n2 = jsonReader.mo16747n();
            } else if (iMo16734G != 5) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                jsonReader.mo16739c();
                while (jsonReader.mo16742h()) {
                    if (jsonReader.mo16734G(f65512b) != 0) {
                        jsonReader.mo16735I();
                        jsonReader.mo16736K();
                    } else {
                        jsonReader.mo16738b();
                        while (jsonReader.mo16742h()) {
                            arrayList.add((ShapeGroup) AbstractC22020h.m70234a(jsonReader, c3983i));
                        }
                        jsonReader.mo16740e();
                    }
                }
                jsonReader.mo16741g();
            }
        }
        jsonReader.mo16741g();
        return new FontCharacter(arrayList, cCharAt, dMo16744j2, dMo16744j, strMo16747n, strMo16747n2);
    }
}
