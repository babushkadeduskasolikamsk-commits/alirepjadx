package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.f0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22017f0 {

    /* renamed from: a */
    public static final JsonReader.C4005a f65485a = JsonReader.C4005a.m16749a("nm", "r", "hd");

    /* renamed from: a */
    public static RoundedCorners m70231a(JsonReader jsonReader, C3983i c3983i) {
        boolean zMo16743i = false;
        String strMo16747n = null;
        AnimatableFloatValue animatableFloatValueM70220f = null;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65485a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                animatableFloatValueM70220f = AbstractC22012d.m70220f(jsonReader, c3983i, true);
            } else if (iMo16734G != 2) {
                jsonReader.mo16736K();
            } else {
                zMo16743i = jsonReader.mo16743i();
            }
        }
        if (zMo16743i) {
            return null;
        }
        return new RoundedCorners(strMo16747n, animatableFloatValueM70220f);
    }
}
