package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.f */
/* loaded from: classes3.dex */
public abstract class AbstractC22016f {

    /* renamed from: a */
    public static final JsonReader.C4005a f65484a = JsonReader.C4005a.m16749a("nm", "p", "s", "hd", "d");

    /* renamed from: a */
    public static CircleShape m70230a(JsonReader jsonReader, C3983i c3983i, int i11) {
        boolean z11 = i11 == 3;
        String strMo16747n = null;
        AnimatableValue animatableValueM70200b = null;
        AnimatablePointValue animatablePointValueM70223i = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65484a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                animatableValueM70200b = AbstractC22006a.m70200b(jsonReader, c3983i);
            } else if (iMo16734G == 2) {
                animatablePointValueM70223i = AbstractC22012d.m70223i(jsonReader, c3983i);
            } else if (iMo16734G == 3) {
                zMo16743i = jsonReader.mo16743i();
            } else if (iMo16734G != 4) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                z11 = jsonReader.mo16745k() == 3;
            }
        }
        return new CircleShape(strMo16747n, animatableValueM70200b, animatablePointValueM70223i, z11, zMo16743i);
    }
}
