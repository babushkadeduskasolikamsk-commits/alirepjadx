package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.m0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22031m0 {

    /* renamed from: a */
    public static final JsonReader.C4005a f65513a = JsonReader.C4005a.m16749a("s", "e", "o", "nm", "m", "hd");

    /* renamed from: a */
    public static ShapeTrimPath m70250a(JsonReader jsonReader, C3983i c3983i) {
        String strMo16747n = null;
        ShapeTrimPath.Type typeForId = null;
        AnimatableFloatValue animatableFloatValueM70220f = null;
        AnimatableFloatValue animatableFloatValueM70220f2 = null;
        AnimatableFloatValue animatableFloatValueM70220f3 = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65513a);
            if (iMo16734G == 0) {
                animatableFloatValueM70220f = AbstractC22012d.m70220f(jsonReader, c3983i, false);
            } else if (iMo16734G == 1) {
                animatableFloatValueM70220f2 = AbstractC22012d.m70220f(jsonReader, c3983i, false);
            } else if (iMo16734G == 2) {
                animatableFloatValueM70220f3 = AbstractC22012d.m70220f(jsonReader, c3983i, false);
            } else if (iMo16734G == 3) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 4) {
                typeForId = ShapeTrimPath.Type.forId(jsonReader.mo16745k());
            } else if (iMo16734G != 5) {
                jsonReader.mo16736K();
            } else {
                zMo16743i = jsonReader.mo16743i();
            }
        }
        return new ShapeTrimPath(strMo16747n, typeForId, animatableFloatValueM70220f, animatableFloatValueM70220f2, animatableFloatValueM70220f3, zMo16743i);
    }
}
