package p638u6;

import android.graphics.Path;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.Collections;
import p699w6.C22679a;

/* renamed from: u6.p */
/* loaded from: classes3.dex */
public abstract class AbstractC22035p {

    /* renamed from: a */
    public static final JsonReader.C4005a f65516a = JsonReader.C4005a.m16749a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* renamed from: b */
    public static final JsonReader.C4005a f65517b = JsonReader.C4005a.m16749a("p", "k");

    /* renamed from: a */
    public static GradientFill m70257a(JsonReader jsonReader, C3983i c3983i) {
        AnimatableIntegerValue animatableIntegerValue = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo16747n = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValueM70221g = null;
        AnimatablePointValue animatablePointValueM70223i = null;
        AnimatablePointValue animatablePointValueM70223i2 = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            switch (jsonReader.mo16734G(f65516a)) {
                case 0:
                    strMo16747n = jsonReader.mo16747n();
                    break;
                case 1:
                    jsonReader.mo16739c();
                    int iMo16745k = -1;
                    while (jsonReader.mo16742h()) {
                        int iMo16734G = jsonReader.mo16734G(f65517b);
                        if (iMo16734G == 0) {
                            iMo16745k = jsonReader.mo16745k();
                        } else if (iMo16734G != 1) {
                            jsonReader.mo16735I();
                            jsonReader.mo16736K();
                        } else {
                            animatableGradientColorValueM70221g = AbstractC22012d.m70221g(jsonReader, c3983i, iMo16745k);
                        }
                    }
                    jsonReader.mo16741g();
                    break;
                case 2:
                    animatableIntegerValue = AbstractC22012d.m70222h(jsonReader, c3983i);
                    break;
                case 3:
                    gradientType = jsonReader.mo16745k() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    animatablePointValueM70223i = AbstractC22012d.m70223i(jsonReader, c3983i);
                    break;
                case 5:
                    animatablePointValueM70223i2 = AbstractC22012d.m70223i(jsonReader, c3983i);
                    break;
                case 6:
                    fillType = jsonReader.mo16745k() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo16743i = jsonReader.mo16743i();
                    break;
                default:
                    jsonReader.mo16735I();
                    jsonReader.mo16736K();
                    break;
            }
        }
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new C22679a(100)));
        }
        return new GradientFill(strMo16747n, gradientType, fillType, animatableGradientColorValueM70221g, animatableIntegerValue, animatablePointValueM70223i, animatablePointValueM70223i2, null, null, zMo16743i);
    }
}
