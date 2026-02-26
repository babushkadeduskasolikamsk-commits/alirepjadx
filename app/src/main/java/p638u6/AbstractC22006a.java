package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import p669v6.AbstractC22418k;
import p699w6.C22679a;

/* renamed from: u6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC22006a {

    /* renamed from: a */
    public static final JsonReader.C4005a f65471a = JsonReader.C4005a.m16749a("k", "x", "y");

    /* renamed from: a */
    public static AnimatablePathValue m70199a(JsonReader jsonReader, C3983i c3983i) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo16748t() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo16738b();
            while (jsonReader.mo16742h()) {
                arrayList.add(AbstractC22045z.m70287a(jsonReader, c3983i));
            }
            jsonReader.mo16740e();
            AbstractC22040u.m70276b(arrayList);
        } else {
            arrayList.add(new C22679a(AbstractC22038s.m70264e(jsonReader, AbstractC22418k.m71524e())));
        }
        return new AnimatablePathValue(arrayList);
    }

    /* renamed from: b */
    public static AnimatableValue m70200b(JsonReader jsonReader, C3983i c3983i) {
        jsonReader.mo16739c();
        AnimatablePathValue animatablePathValueM70199a = null;
        AnimatableFloatValue animatableFloatValueM70219e = null;
        AnimatableFloatValue animatableFloatValueM70219e2 = null;
        boolean z11 = false;
        while (jsonReader.mo16748t() != JsonReader.Token.END_OBJECT) {
            int iMo16734G = jsonReader.mo16734G(f65471a);
            if (iMo16734G == 0) {
                animatablePathValueM70199a = m70199a(jsonReader, c3983i);
            } else if (iMo16734G != 1) {
                if (iMo16734G != 2) {
                    jsonReader.mo16735I();
                    jsonReader.mo16736K();
                } else if (jsonReader.mo16748t() == JsonReader.Token.STRING) {
                    jsonReader.mo16736K();
                    z11 = true;
                } else {
                    animatableFloatValueM70219e2 = AbstractC22012d.m70219e(jsonReader, c3983i);
                }
            } else if (jsonReader.mo16748t() == JsonReader.Token.STRING) {
                jsonReader.mo16736K();
                z11 = true;
            } else {
                animatableFloatValueM70219e = AbstractC22012d.m70219e(jsonReader, c3983i);
            }
        }
        jsonReader.mo16741g();
        if (z11) {
            c3983i.m16684a("Lottie doesn't support expressions.");
        }
        return animatablePathValueM70199a != null ? animatablePathValueM70199a : new AnimatableSplitDimensionPathValue(animatableFloatValueM70219e, animatableFloatValueM70219e2);
    }
}
