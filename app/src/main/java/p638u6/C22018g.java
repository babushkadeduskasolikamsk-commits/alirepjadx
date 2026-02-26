package p638u6;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.g */
/* loaded from: classes3.dex */
public class C22018g implements InterfaceC22033n0 {

    /* renamed from: a */
    public static final C22018g f65486a = new C22018g();

    @Override // p638u6.InterfaceC22033n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo70201a(JsonReader jsonReader, float f11) {
        boolean z11 = jsonReader.mo16748t() == JsonReader.Token.BEGIN_ARRAY;
        if (z11) {
            jsonReader.mo16738b();
        }
        double dMo16744j = jsonReader.mo16744j();
        double dMo16744j2 = jsonReader.mo16744j();
        double dMo16744j3 = jsonReader.mo16744j();
        double dMo16744j4 = jsonReader.mo16748t() == JsonReader.Token.NUMBER ? jsonReader.mo16744j() : 1.0d;
        if (z11) {
            jsonReader.mo16740e();
        }
        if (dMo16744j <= 1.0d && dMo16744j2 <= 1.0d && dMo16744j3 <= 1.0d) {
            dMo16744j *= 255.0d;
            dMo16744j2 *= 255.0d;
            dMo16744j3 *= 255.0d;
            if (dMo16744j4 <= 1.0d) {
                dMo16744j4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo16744j4, (int) dMo16744j, (int) dMo16744j2, (int) dMo16744j3));
    }
}
