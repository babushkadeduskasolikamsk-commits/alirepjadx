package p638u6;

import android.graphics.Path;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.Collections;
import p699w6.C22679a;

/* renamed from: u6.i0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22023i0 {

    /* renamed from: a */
    public static final JsonReader.C4005a f65493a = JsonReader.C4005a.m16749a("nm", "c", "o", "fillEnabled", "r", "hd");

    /* renamed from: a */
    public static ShapeFill m70237a(JsonReader jsonReader, C3983i c3983i) {
        AnimatableIntegerValue animatableIntegerValue = null;
        String strMo16747n = null;
        AnimatableColorValue animatableColorValueM70217c = null;
        int iMo16745k = 1;
        boolean zMo16743i = false;
        boolean zMo16743i2 = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65493a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                animatableColorValueM70217c = AbstractC22012d.m70217c(jsonReader, c3983i);
            } else if (iMo16734G == 2) {
                animatableIntegerValue = AbstractC22012d.m70222h(jsonReader, c3983i);
            } else if (iMo16734G == 3) {
                zMo16743i = jsonReader.mo16743i();
            } else if (iMo16734G == 4) {
                iMo16745k = jsonReader.mo16745k();
            } else if (iMo16734G != 5) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                zMo16743i2 = jsonReader.mo16743i();
            }
        }
        if (animatableIntegerValue == null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new C22679a(100)));
        }
        return new ShapeFill(strMo16747n, zMo16743i, iMo16745k == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, animatableColorValueM70217c, animatableIntegerValue, zMo16743i2);
    }
}
