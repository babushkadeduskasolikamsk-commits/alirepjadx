package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.d0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22013d0 {

    /* renamed from: a */
    public static final JsonReader.C4005a f65480a = JsonReader.C4005a.m16749a("nm", "p", "s", "r", "hd");

    /* renamed from: a */
    public static RectangleShape m70226a(JsonReader jsonReader, C3983i c3983i) {
        String strMo16747n = null;
        AnimatableValue animatableValueM70200b = null;
        AnimatablePointValue animatablePointValueM70223i = null;
        AnimatableFloatValue animatableFloatValueM70219e = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65480a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                animatableValueM70200b = AbstractC22006a.m70200b(jsonReader, c3983i);
            } else if (iMo16734G == 2) {
                animatablePointValueM70223i = AbstractC22012d.m70223i(jsonReader, c3983i);
            } else if (iMo16734G == 3) {
                animatableFloatValueM70219e = AbstractC22012d.m70219e(jsonReader, c3983i);
            } else if (iMo16734G != 4) {
                jsonReader.mo16736K();
            } else {
                zMo16743i = jsonReader.mo16743i();
            }
        }
        return new RectangleShape(strMo16747n, animatableValueM70200b, animatablePointValueM70223i, animatableFloatValueM70219e, zMo16743i);
    }
}
