package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;

/* renamed from: u6.e */
/* loaded from: classes3.dex */
public abstract class AbstractC22014e {

    /* renamed from: a */
    public static final JsonReader.C4005a f65481a = JsonReader.C4005a.m16749a("ef");

    /* renamed from: b */
    public static final JsonReader.C4005a f65482b = JsonReader.C4005a.m16749a("ty", MtopJSBridge.MtopJSParam.f38572V);

    /* renamed from: a */
    public static BlurEffect m70227a(JsonReader jsonReader, C3983i c3983i) {
        jsonReader.mo16739c();
        BlurEffect blurEffect = null;
        while (true) {
            boolean z11 = false;
            while (jsonReader.mo16742h()) {
                int iMo16734G = jsonReader.mo16734G(f65482b);
                if (iMo16734G != 0) {
                    if (iMo16734G != 1) {
                        jsonReader.mo16735I();
                        jsonReader.mo16736K();
                    } else if (z11) {
                        blurEffect = new BlurEffect(AbstractC22012d.m70219e(jsonReader, c3983i));
                    } else {
                        jsonReader.mo16736K();
                    }
                } else if (jsonReader.mo16745k() == 0) {
                    z11 = true;
                }
            }
            jsonReader.mo16741g();
            return blurEffect;
        }
    }

    /* renamed from: b */
    public static BlurEffect m70228b(JsonReader jsonReader, C3983i c3983i) {
        BlurEffect blurEffect = null;
        while (jsonReader.mo16742h()) {
            if (jsonReader.mo16734G(f65481a) != 0) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                jsonReader.mo16738b();
                while (jsonReader.mo16742h()) {
                    BlurEffect blurEffectM70227a = m70227a(jsonReader, c3983i);
                    if (blurEffectM70227a != null) {
                        blurEffect = blurEffectM70227a;
                    }
                }
                jsonReader.mo16740e();
            }
        }
        return blurEffect;
    }
}
