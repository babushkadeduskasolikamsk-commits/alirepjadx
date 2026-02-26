package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.e0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22015e0 {

    /* renamed from: a */
    public static final JsonReader.C4005a f65483a = JsonReader.C4005a.m16749a("nm", "c", "o", "tr", "hd");

    /* renamed from: a */
    public static Repeater m70229a(JsonReader jsonReader, C3983i c3983i) {
        String strMo16747n = null;
        AnimatableFloatValue animatableFloatValueM70220f = null;
        AnimatableFloatValue animatableFloatValueM70220f2 = null;
        AnimatableTransform animatableTransformM70213g = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65483a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                animatableFloatValueM70220f = AbstractC22012d.m70220f(jsonReader, c3983i, false);
            } else if (iMo16734G == 2) {
                animatableFloatValueM70220f2 = AbstractC22012d.m70220f(jsonReader, c3983i, false);
            } else if (iMo16734G == 3) {
                animatableTransformM70213g = AbstractC22010c.m70213g(jsonReader, c3983i);
            } else if (iMo16734G != 4) {
                jsonReader.mo16736K();
            } else {
                zMo16743i = jsonReader.mo16743i();
            }
        }
        return new Repeater(strMo16747n, animatableFloatValueM70220f, animatableFloatValueM70220f2, animatableTransformM70213g, zMo16743i);
    }
}
