package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Collections;
import p699w6.C22679a;

/* renamed from: u6.l0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22029l0 {

    /* renamed from: a */
    public static final JsonReader.C4005a f65509a = JsonReader.C4005a.m16749a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b */
    public static final JsonReader.C4005a f65510b = JsonReader.C4005a.m16749a("n", MtopJSBridge.MtopJSParam.f38572V);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.airbnb.lottie.model.animatable.AnimatableFloatValue] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* renamed from: a */
    public static ShapeStroke m70248a(JsonReader jsonReader, C3983i c3983i) {
        ?? M70219e;
        ArrayList arrayList = new ArrayList();
        String strMo16747n = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        AnimatableFloatValue animatableFloatValue = null;
        AnimatableColorValue animatableColorValueM70217c = null;
        AnimatableFloatValue animatableFloatValueM70219e = null;
        String str = null;
        float fMo16744j = 0.0f;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            switch (jsonReader.mo16734G(f65509a)) {
                case 0:
                    strMo16747n = jsonReader.mo16747n();
                    break;
                case 1:
                    animatableColorValueM70217c = AbstractC22012d.m70217c(jsonReader, c3983i);
                    break;
                case 2:
                    animatableFloatValueM70219e = AbstractC22012d.m70219e(jsonReader, c3983i);
                    break;
                case 3:
                    animatableIntegerValue = AbstractC22012d.m70222h(jsonReader, c3983i);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo16745k() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo16745k() - 1];
                    break;
                case 6:
                    fMo16744j = (float) jsonReader.mo16744j();
                    break;
                case 7:
                    zMo16743i = jsonReader.mo16743i();
                    break;
                case 8:
                    jsonReader.mo16738b();
                    while (jsonReader.mo16742h()) {
                        jsonReader.mo16739c();
                        String strMo16747n2 = str;
                        M70219e = strMo16747n2;
                        while (jsonReader.mo16742h()) {
                            int iMo16734G = jsonReader.mo16734G(f65510b);
                            if (iMo16734G == 0) {
                                strMo16747n2 = jsonReader.mo16747n();
                            } else if (iMo16734G != 1) {
                                jsonReader.mo16735I();
                                jsonReader.mo16736K();
                            } else {
                                M70219e = AbstractC22012d.m70219e(jsonReader, c3983i);
                            }
                            M70219e = M70219e;
                        }
                        jsonReader.mo16741g();
                        strMo16747n2.getClass();
                        switch (strMo16747n2) {
                            case "d":
                            case "g":
                                c3983i.m16704u(true);
                                arrayList.add(M70219e);
                                break;
                            case "o":
                                animatableFloatValue = M70219e;
                                break;
                        }
                        str = null;
                    }
                    jsonReader.mo16740e();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    jsonReader.mo16736K();
                    continue;
            }
            str = null;
        }
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new C22679a(100)));
        }
        if (lineCapType == null) {
            lineCapType = ShapeStroke.LineCapType.BUTT;
        }
        if (lineJoinType == null) {
            lineJoinType = ShapeStroke.LineJoinType.MITER;
        }
        return new ShapeStroke(strMo16747n, animatableFloatValue, arrayList, animatableColorValueM70217c, animatableIntegerValue, animatableFloatValueM70219e, lineCapType, lineJoinType, fMo16744j, zMo16743i);
    }
}
