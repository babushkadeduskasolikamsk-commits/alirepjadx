package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.k0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22027k0 {

    /* renamed from: a */
    public static JsonReader.C4005a f65507a = JsonReader.C4005a.m16749a("nm", "ind", "ks", "hd");

    /* renamed from: a */
    public static ShapePath m70246a(JsonReader jsonReader, C3983i c3983i) {
        String strMo16747n = null;
        AnimatableShapeValue animatableShapeValueM70225k = null;
        int iMo16745k = 0;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65507a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                iMo16745k = jsonReader.mo16745k();
            } else if (iMo16734G == 2) {
                animatableShapeValueM70225k = AbstractC22012d.m70225k(jsonReader, c3983i);
            } else if (iMo16734G != 3) {
                jsonReader.mo16736K();
            } else {
                zMo16743i = jsonReader.mo16743i();
            }
        }
        return new ShapePath(strMo16747n, iMo16745k, animatableShapeValueM70225k, zMo16743i);
    }
}
