package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* renamed from: u6.j0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22025j0 {

    /* renamed from: a */
    public static final JsonReader.C4005a f65499a = JsonReader.C4005a.m16749a("nm", "hd", "it");

    /* renamed from: a */
    public static ShapeGroup m70243a(JsonReader jsonReader, C3983i c3983i) {
        ArrayList arrayList = new ArrayList();
        String strMo16747n = null;
        boolean zMo16743i = false;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65499a);
            if (iMo16734G == 0) {
                strMo16747n = jsonReader.mo16747n();
            } else if (iMo16734G == 1) {
                zMo16743i = jsonReader.mo16743i();
            } else if (iMo16734G != 2) {
                jsonReader.mo16736K();
            } else {
                jsonReader.mo16738b();
                while (jsonReader.mo16742h()) {
                    ContentModel contentModelM70234a = AbstractC22020h.m70234a(jsonReader, c3983i);
                    if (contentModelM70234a != null) {
                        arrayList.add(contentModelM70234a);
                    }
                }
                jsonReader.mo16740e();
            }
        }
        return new ShapeGroup(strMo16747n, arrayList, zMo16743i);
    }
}
