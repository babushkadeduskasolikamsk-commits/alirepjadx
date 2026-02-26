package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Collections;
import p699w6.C22679a;

/* renamed from: u6.q */
/* loaded from: classes3.dex */
public abstract class AbstractC22036q {

    /* renamed from: a */
    public static final JsonReader.C4005a f65518a = JsonReader.C4005a.m16749a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b */
    public static final JsonReader.C4005a f65519b = JsonReader.C4005a.m16749a("p", "k");

    /* renamed from: c */
    public static final JsonReader.C4005a f65520c = JsonReader.C4005a.m16749a("n", MtopJSBridge.MtopJSParam.f38572V);

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0026. Please report as an issue. */
    /* renamed from: a */
    public static GradientStroke m70258a(JsonReader jsonReader, C3983i c3983i) {
        AnimatableIntegerValue animatableIntegerValue;
        ArrayList arrayList = new ArrayList();
        GradientType gradientType = null;
        AnimatableIntegerValue animatableIntegerValueM70222h = null;
        String strMo16747n = null;
        AnimatableGradientColorValue animatableGradientColorValueM70221g = null;
        AnimatablePointValue animatablePointValueM70223i = null;
        AnimatablePointValue animatablePointValueM70223i2 = null;
        AnimatableFloatValue animatableFloatValueM70219e = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        AnimatableFloatValue animatableFloatValue = null;
        float fMo16744j = 0.0f;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            GradientType gradientType2 = gradientType;
            switch (jsonReader.mo16734G(f65518a)) {
                case 0:
                    strMo16747n = jsonReader.mo16747n();
                    gradientType = gradientType2;
                    break;
                case 1:
                    animatableIntegerValue = animatableIntegerValueM70222h;
                    jsonReader.mo16739c();
                    int iMo16745k = -1;
                    while (jsonReader.mo16742h()) {
                        int iMo16734G = jsonReader.mo16734G(f65519b);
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
                    gradientType = gradientType2;
                    animatableIntegerValueM70222h = animatableIntegerValue;
                    break;
                case 2:
                    animatableIntegerValueM70222h = AbstractC22012d.m70222h(jsonReader, c3983i);
                    gradientType = gradientType2;
                    break;
                case 3:
                    animatableIntegerValue = animatableIntegerValueM70222h;
                    gradientType = jsonReader.mo16745k() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    animatableIntegerValueM70222h = animatableIntegerValue;
                    break;
                case 4:
                    animatablePointValueM70223i = AbstractC22012d.m70223i(jsonReader, c3983i);
                    gradientType = gradientType2;
                    break;
                case 5:
                    animatablePointValueM70223i2 = AbstractC22012d.m70223i(jsonReader, c3983i);
                    gradientType = gradientType2;
                    break;
                case 6:
                    animatableFloatValueM70219e = AbstractC22012d.m70219e(jsonReader, c3983i);
                    gradientType = gradientType2;
                    break;
                case 7:
                    animatableIntegerValue = animatableIntegerValueM70222h;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo16745k() - 1];
                    gradientType = gradientType2;
                    animatableIntegerValueM70222h = animatableIntegerValue;
                    break;
                case 8:
                    animatableIntegerValue = animatableIntegerValueM70222h;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo16745k() - 1];
                    gradientType = gradientType2;
                    animatableIntegerValueM70222h = animatableIntegerValue;
                    break;
                case 9:
                    animatableIntegerValue = animatableIntegerValueM70222h;
                    fMo16744j = (float) jsonReader.mo16744j();
                    gradientType = gradientType2;
                    animatableIntegerValueM70222h = animatableIntegerValue;
                    break;
                case 10:
                    zMo16743i = jsonReader.mo16743i();
                    gradientType = gradientType2;
                    break;
                case 11:
                    jsonReader.mo16738b();
                    while (jsonReader.mo16742h()) {
                        jsonReader.mo16739c();
                        String strMo16747n2 = null;
                        AnimatableFloatValue animatableFloatValueM70219e2 = null;
                        while (jsonReader.mo16742h()) {
                            int iMo16734G2 = jsonReader.mo16734G(f65520c);
                            if (iMo16734G2 != 0) {
                                AnimatableIntegerValue animatableIntegerValue2 = animatableIntegerValueM70222h;
                                if (iMo16734G2 != 1) {
                                    jsonReader.mo16735I();
                                    jsonReader.mo16736K();
                                } else {
                                    animatableFloatValueM70219e2 = AbstractC22012d.m70219e(jsonReader, c3983i);
                                }
                                animatableIntegerValueM70222h = animatableIntegerValue2;
                            } else {
                                strMo16747n2 = jsonReader.mo16747n();
                            }
                        }
                        AnimatableIntegerValue animatableIntegerValue3 = animatableIntegerValueM70222h;
                        jsonReader.mo16741g();
                        if (strMo16747n2.equals("o")) {
                            animatableFloatValue = animatableFloatValueM70219e2;
                        } else {
                            if (strMo16747n2.equals("d") || strMo16747n2.equals("g")) {
                                c3983i.m16704u(true);
                                arrayList.add(animatableFloatValueM70219e2);
                            }
                            animatableIntegerValueM70222h = animatableIntegerValue3;
                        }
                        animatableIntegerValueM70222h = animatableIntegerValue3;
                    }
                    animatableIntegerValue = animatableIntegerValueM70222h;
                    jsonReader.mo16740e();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                    }
                    gradientType = gradientType2;
                    animatableIntegerValueM70222h = animatableIntegerValue;
                    break;
                default:
                    jsonReader.mo16735I();
                    jsonReader.mo16736K();
                    gradientType = gradientType2;
                    break;
            }
        }
        AnimatableIntegerValue animatableIntegerValue4 = animatableIntegerValueM70222h;
        return new GradientStroke(strMo16747n, gradientType, animatableGradientColorValueM70221g, animatableIntegerValue4 == null ? new AnimatableIntegerValue(Collections.singletonList(new C22679a(100))) : animatableIntegerValue4, animatablePointValueM70223i, animatablePointValueM70223i2, animatableFloatValueM70219e, lineCapType, lineJoinType, fMo16744j, arrayList, animatableFloatValue, zMo16743i);
    }
}
