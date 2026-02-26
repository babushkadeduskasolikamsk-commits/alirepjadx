package p638u6;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* renamed from: u6.i */
/* loaded from: classes3.dex */
public class C22022i implements InterfaceC22033n0 {

    /* renamed from: a */
    public static final C22022i f65491a = new C22022i();

    /* renamed from: b */
    public static final JsonReader.C4005a f65492b = JsonReader.C4005a.m16749a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // p638u6.InterfaceC22033n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData mo70201a(JsonReader jsonReader, float f11) {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.mo16739c();
        DocumentData.Justification justification2 = justification;
        String strMo16747n = null;
        String strMo16747n2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fMo16744j = 0.0f;
        int iMo16745k = 0;
        float fMo16744j2 = 0.0f;
        float fMo16744j3 = 0.0f;
        int iM70263d = 0;
        int iM70263d2 = 0;
        float fMo16744j4 = 0.0f;
        boolean zMo16743i = true;
        while (jsonReader.mo16742h()) {
            switch (jsonReader.mo16734G(f65492b)) {
                case 0:
                    strMo16747n = jsonReader.mo16747n();
                    break;
                case 1:
                    strMo16747n2 = jsonReader.mo16747n();
                    break;
                case 2:
                    fMo16744j = (float) jsonReader.mo16744j();
                    break;
                case 3:
                    int iMo16745k2 = jsonReader.mo16745k();
                    justification2 = DocumentData.Justification.CENTER;
                    if (iMo16745k2 <= justification2.ordinal() && iMo16745k2 >= 0) {
                        justification2 = DocumentData.Justification.values()[iMo16745k2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case 4:
                    iMo16745k = jsonReader.mo16745k();
                    break;
                case 5:
                    fMo16744j2 = (float) jsonReader.mo16744j();
                    break;
                case 6:
                    fMo16744j3 = (float) jsonReader.mo16744j();
                    break;
                case 7:
                    iM70263d = AbstractC22038s.m70263d(jsonReader);
                    break;
                case 8:
                    iM70263d2 = AbstractC22038s.m70263d(jsonReader);
                    break;
                case 9:
                    fMo16744j4 = (float) jsonReader.mo16744j();
                    break;
                case 10:
                    zMo16743i = jsonReader.mo16743i();
                    break;
                case 11:
                    jsonReader.mo16738b();
                    PointF pointF3 = new PointF(((float) jsonReader.mo16744j()) * f11, ((float) jsonReader.mo16744j()) * f11);
                    jsonReader.mo16740e();
                    pointF = pointF3;
                    break;
                case 12:
                    jsonReader.mo16738b();
                    PointF pointF4 = new PointF(((float) jsonReader.mo16744j()) * f11, ((float) jsonReader.mo16744j()) * f11);
                    jsonReader.mo16740e();
                    pointF2 = pointF4;
                    break;
                default:
                    jsonReader.mo16735I();
                    jsonReader.mo16736K();
                    break;
            }
        }
        jsonReader.mo16741g();
        return new DocumentData(strMo16747n, strMo16747n2, fMo16744j, justification2, iMo16745k, fMo16744j2, fMo16744j3, iM70263d, iM70263d2, fMo16744j4, zMo16743i, pointF, pointF2);
    }
}
