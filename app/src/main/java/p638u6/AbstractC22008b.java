package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTextRangeSelector;
import com.airbnb.lottie.model.animatable.AnimatableTextStyle;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.Collections;
import p699w6.C22679a;

/* renamed from: u6.b */
/* loaded from: classes3.dex */
public abstract class AbstractC22008b {

    /* renamed from: a */
    public static final JsonReader.C4005a f65473a = JsonReader.C4005a.m16749a("s", "a");

    /* renamed from: b */
    public static final JsonReader.C4005a f65474b = JsonReader.C4005a.m16749a("s", "e", "o", "r");

    /* renamed from: c */
    public static final JsonReader.C4005a f65475c = JsonReader.C4005a.m16749a("fc", "sc", "sw", "t", "o");

    /* renamed from: a */
    public static AnimatableTextProperties m70203a(JsonReader jsonReader, C3983i c3983i) {
        jsonReader.mo16739c();
        AnimatableTextStyle animatableTextStyleM70205c = null;
        AnimatableTextRangeSelector animatableTextRangeSelectorM70204b = null;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65473a);
            if (iMo16734G == 0) {
                animatableTextRangeSelectorM70204b = m70204b(jsonReader, c3983i);
            } else if (iMo16734G != 1) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                animatableTextStyleM70205c = m70205c(jsonReader, c3983i);
            }
        }
        jsonReader.mo16741g();
        return new AnimatableTextProperties(animatableTextStyleM70205c, animatableTextRangeSelectorM70204b);
    }

    /* renamed from: b */
    public static AnimatableTextRangeSelector m70204b(JsonReader jsonReader, C3983i c3983i) {
        jsonReader.mo16739c();
        AnimatableIntegerValue animatableIntegerValue = null;
        AnimatableIntegerValue animatableIntegerValueM70222h = null;
        AnimatableIntegerValue animatableIntegerValueM70222h2 = null;
        TextRangeUnits textRangeUnits = null;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65474b);
            if (iMo16734G == 0) {
                animatableIntegerValue = AbstractC22012d.m70222h(jsonReader, c3983i);
            } else if (iMo16734G == 1) {
                animatableIntegerValueM70222h = AbstractC22012d.m70222h(jsonReader, c3983i);
            } else if (iMo16734G == 2) {
                animatableIntegerValueM70222h2 = AbstractC22012d.m70222h(jsonReader, c3983i);
            } else if (iMo16734G != 3) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                int iMo16745k = jsonReader.mo16745k();
                if (iMo16745k == 1 || iMo16745k == 2) {
                    textRangeUnits = iMo16745k == 1 ? TextRangeUnits.PERCENT : TextRangeUnits.INDEX;
                } else {
                    c3983i.m16684a("Unsupported text range units: " + iMo16745k);
                    textRangeUnits = TextRangeUnits.INDEX;
                }
            }
        }
        jsonReader.mo16741g();
        if (animatableIntegerValue == null && animatableIntegerValueM70222h != null) {
            animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new C22679a(0)));
        }
        return new AnimatableTextRangeSelector(animatableIntegerValue, animatableIntegerValueM70222h, animatableIntegerValueM70222h2, textRangeUnits);
    }

    /* renamed from: c */
    public static AnimatableTextStyle m70205c(JsonReader jsonReader, C3983i c3983i) {
        jsonReader.mo16739c();
        AnimatableColorValue animatableColorValueM70217c = null;
        AnimatableColorValue animatableColorValueM70217c2 = null;
        AnimatableFloatValue animatableFloatValueM70219e = null;
        AnimatableFloatValue animatableFloatValueM70219e2 = null;
        AnimatableIntegerValue animatableIntegerValueM70222h = null;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65475c);
            if (iMo16734G == 0) {
                animatableColorValueM70217c = AbstractC22012d.m70217c(jsonReader, c3983i);
            } else if (iMo16734G == 1) {
                animatableColorValueM70217c2 = AbstractC22012d.m70217c(jsonReader, c3983i);
            } else if (iMo16734G == 2) {
                animatableFloatValueM70219e = AbstractC22012d.m70219e(jsonReader, c3983i);
            } else if (iMo16734G == 3) {
                animatableFloatValueM70219e2 = AbstractC22012d.m70219e(jsonReader, c3983i);
            } else if (iMo16734G != 4) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                animatableIntegerValueM70222h = AbstractC22012d.m70222h(jsonReader, c3983i);
            }
        }
        jsonReader.mo16741g();
        return new AnimatableTextStyle(animatableColorValueM70217c, animatableColorValueM70217c2, animatableFloatValueM70219e, animatableFloatValueM70219e2, animatableIntegerValueM70222h);
    }
}
