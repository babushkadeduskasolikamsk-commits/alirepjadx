package p638u6;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.y */
/* loaded from: classes3.dex */
public abstract class AbstractC22044y {

    /* renamed from: a */
    public static final JsonReader.C4005a f65537a = JsonReader.C4005a.m16749a("nm", "mm", "hd");

    /* renamed from: a */
    public static MergePaths m70286a(JsonReader jsonReader) {
        String strMo16747n = null;
        MergePaths.MergePathsMode mergePathsModeForId = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65537a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                mergePathsModeForId = MergePaths.MergePathsMode.forId(jsonReader.mo16745k());
            } else if (iMo16734G != 2) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                zMo16743i = jsonReader.mo16743i();
            }
        }
        return new MergePaths(strMo16747n, mergePathsModeForId, zMo16743i);
    }
}
