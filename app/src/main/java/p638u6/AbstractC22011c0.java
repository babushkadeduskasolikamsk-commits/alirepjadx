package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.taobao.accs.common.Constants;

/* renamed from: u6.c0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22011c0 {

    /* renamed from: a */
    public static final JsonReader.C4005a f65479a = JsonReader.C4005a.m16749a("nm", "sy", "pt", "p", "r", "or", Constants.KEY_OS_VERSION, "ir", "is", "hd", "d");

    /* renamed from: a */
    public static PolystarShape m70214a(JsonReader jsonReader, C3983i c3983i, int i11) {
        boolean z11 = i11 == 3;
        String strMo16747n = null;
        PolystarShape.Type typeForValue = null;
        AnimatableFloatValue animatableFloatValueM70220f = null;
        AnimatableValue animatableValueM70200b = null;
        AnimatableFloatValue animatableFloatValueM70220f2 = null;
        AnimatableFloatValue animatableFloatValueM70219e = null;
        AnimatableFloatValue animatableFloatValueM70219e2 = null;
        AnimatableFloatValue animatableFloatValueM70220f3 = null;
        AnimatableFloatValue animatableFloatValueM70220f4 = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            switch (jsonReader.mo16734G(f65479a)) {
                case 0:
                    strMo16747n = jsonReader.mo16747n();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.mo16745k());
                    break;
                case 2:
                    animatableFloatValueM70220f = AbstractC22012d.m70220f(jsonReader, c3983i, false);
                    break;
                case 3:
                    animatableValueM70200b = AbstractC22006a.m70200b(jsonReader, c3983i);
                    break;
                case 4:
                    animatableFloatValueM70220f2 = AbstractC22012d.m70220f(jsonReader, c3983i, false);
                    break;
                case 5:
                    animatableFloatValueM70219e2 = AbstractC22012d.m70219e(jsonReader, c3983i);
                    break;
                case 6:
                    animatableFloatValueM70220f4 = AbstractC22012d.m70220f(jsonReader, c3983i, false);
                    break;
                case 7:
                    animatableFloatValueM70219e = AbstractC22012d.m70219e(jsonReader, c3983i);
                    break;
                case 8:
                    animatableFloatValueM70220f3 = AbstractC22012d.m70220f(jsonReader, c3983i, false);
                    break;
                case 9:
                    zMo16743i = jsonReader.mo16743i();
                    break;
                case 10:
                    if (jsonReader.mo16745k() != 3) {
                        z11 = false;
                        break;
                    } else {
                        z11 = true;
                        break;
                    }
                default:
                    jsonReader.mo16735I();
                    jsonReader.mo16736K();
                    break;
            }
        }
        return new PolystarShape(strMo16747n, typeForValue, animatableFloatValueM70220f, animatableValueM70200b, animatableFloatValueM70220f2, animatableFloatValueM70219e, animatableFloatValueM70219e2, animatableFloatValueM70220f3, animatableFloatValueM70220f4, zMo16743i, z11);
    }
}
