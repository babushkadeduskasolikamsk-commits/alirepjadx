package p638u6;

import android.graphics.Rect;
import androidx.collection.C1392h0;
import androidx.collection.C1399m;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.C3984i0;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.p125uc.webview.export.internal.setup.C13194bt;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p669v6.AbstractC22411d;
import p669v6.AbstractC22418k;

/* renamed from: u6.w */
/* loaded from: classes3.dex */
public abstract class AbstractC22042w {

    /* renamed from: a */
    public static final JsonReader.C4005a f65533a = JsonReader.C4005a.m16749a("w", "h", "ip", "op", "fr", MtopJSBridge.MtopJSParam.f38572V, "layers", C13194bt.ASSETS_DIR, "fonts", "chars", "markers");

    /* renamed from: b */
    public static JsonReader.C4005a f65534b = JsonReader.C4005a.m16749a("id", "layers", "w", "h", "p", "u");

    /* renamed from: c */
    public static final JsonReader.C4005a f65535c = JsonReader.C4005a.m16749a("list");

    /* renamed from: d */
    public static final JsonReader.C4005a f65536d = JsonReader.C4005a.m16749a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    /* renamed from: a */
    public static C3983i m70279a(JsonReader jsonReader) {
        float f11;
        JsonReader jsonReader2 = jsonReader;
        float fM71524e = AbstractC22418k.m71524e();
        C1399m c1399m = new C1399m();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C1392h0 c1392h0 = new C1392h0();
        C3983i c3983i = new C3983i();
        jsonReader2.mo16739c();
        float fMo16744j = 0.0f;
        float fMo16744j2 = 0.0f;
        float fMo16744j3 = 0.0f;
        int iMo16744j = 0;
        int iMo16744j2 = 0;
        while (jsonReader2.mo16742h()) {
            switch (jsonReader2.mo16734G(f65533a)) {
                case 0:
                    f11 = fM71524e;
                    iMo16744j2 = (int) jsonReader.mo16744j();
                    jsonReader2 = jsonReader;
                    fM71524e = f11;
                    break;
                case 1:
                    f11 = fM71524e;
                    iMo16744j = (int) jsonReader.mo16744j();
                    jsonReader2 = jsonReader;
                    fM71524e = f11;
                    break;
                case 2:
                    f11 = fM71524e;
                    fMo16744j = (float) jsonReader.mo16744j();
                    jsonReader2 = jsonReader;
                    fM71524e = f11;
                    break;
                case 3:
                    f11 = fM71524e;
                    fMo16744j2 = ((float) jsonReader.mo16744j()) - 0.01f;
                    jsonReader2 = jsonReader;
                    fM71524e = f11;
                    break;
                case 4:
                    f11 = fM71524e;
                    fMo16744j3 = (float) jsonReader.mo16744j();
                    jsonReader2 = jsonReader;
                    fM71524e = f11;
                    break;
                case 5:
                    String[] strArrSplit = jsonReader2.mo16747n().split("\\.");
                    if (!AbstractC22418k.m71529j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c3983i.m16684a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    jsonReader2 = jsonReader;
                    break;
                case 6:
                    m70283e(jsonReader2, c3983i, arrayList, c1399m);
                    jsonReader2 = jsonReader;
                    break;
                case 7:
                    m70280b(jsonReader2, c3983i, map, map2);
                    jsonReader2 = jsonReader;
                    break;
                case 8:
                    m70282d(jsonReader2, map3);
                    jsonReader2 = jsonReader;
                    break;
                case 9:
                    m70281c(jsonReader2, c3983i, c1392h0);
                    jsonReader2 = jsonReader;
                    break;
                case 10:
                    m70284f(jsonReader2, arrayList2);
                    jsonReader2 = jsonReader;
                    break;
                default:
                    jsonReader2.mo16735I();
                    jsonReader2.mo16736K();
                    jsonReader2 = jsonReader;
                    break;
            }
        }
        float f12 = fM71524e;
        c3983i.m16702s(new Rect(0, 0, (int) (iMo16744j2 * f12), (int) (iMo16744j * f12)), fMo16744j, fMo16744j2, fMo16744j3, arrayList, c1399m, map, map2, AbstractC22418k.m71524e(), c1392h0, map3, arrayList2, iMo16744j2, iMo16744j);
        return c3983i;
    }

    /* renamed from: b */
    public static void m70280b(JsonReader jsonReader, C3983i c3983i, Map map, Map map2) {
        jsonReader.mo16738b();
        while (jsonReader.mo16742h()) {
            ArrayList arrayList = new ArrayList();
            C1399m c1399m = new C1399m();
            jsonReader.mo16739c();
            String strMo16747n = null;
            String strMo16747n2 = null;
            String strMo16747n3 = null;
            int iMo16745k = 0;
            int iMo16745k2 = 0;
            while (jsonReader.mo16742h()) {
                int iMo16734G = jsonReader.mo16734G(f65534b);
                if (iMo16734G == 0) {
                    strMo16747n = jsonReader.mo16747n();
                } else if (iMo16734G == 1) {
                    jsonReader.mo16738b();
                    while (jsonReader.mo16742h()) {
                        Layer layerM70278b = AbstractC22041v.m70278b(jsonReader, c3983i);
                        c1399m.mo5566m(layerM70278b.getId(), layerM70278b);
                        arrayList.add(layerM70278b);
                    }
                    jsonReader.mo16740e();
                } else if (iMo16734G == 2) {
                    iMo16745k = jsonReader.mo16745k();
                } else if (iMo16734G == 3) {
                    iMo16745k2 = jsonReader.mo16745k();
                } else if (iMo16734G == 4) {
                    strMo16747n2 = jsonReader.mo16747n();
                } else if (iMo16734G != 5) {
                    jsonReader.mo16735I();
                    jsonReader.mo16736K();
                } else {
                    strMo16747n3 = jsonReader.mo16747n();
                }
            }
            jsonReader.mo16741g();
            if (strMo16747n2 != null) {
                C3984i0 c3984i0 = new C3984i0(iMo16745k, iMo16745k2, strMo16747n, strMo16747n2, strMo16747n3);
                map2.put(c3984i0.m16710e(), c3984i0);
            } else {
                map.put(strMo16747n, arrayList);
            }
        }
        jsonReader.mo16740e();
    }

    /* renamed from: c */
    public static void m70281c(JsonReader jsonReader, C3983i c3983i, C1392h0 c1392h0) {
        jsonReader.mo16738b();
        while (jsonReader.mo16742h()) {
            FontCharacter fontCharacterM70249a = AbstractC22030m.m70249a(jsonReader, c3983i);
            c1392h0.m5535m(fontCharacterM70249a.hashCode(), fontCharacterM70249a);
        }
        jsonReader.mo16740e();
    }

    /* renamed from: d */
    public static void m70282d(JsonReader jsonReader, Map map) {
        jsonReader.mo16739c();
        while (jsonReader.mo16742h()) {
            if (jsonReader.mo16734G(f65535c) != 0) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                jsonReader.mo16738b();
                while (jsonReader.mo16742h()) {
                    Font fontM70251a = AbstractC22032n.m70251a(jsonReader);
                    map.put(fontM70251a.getName(), fontM70251a);
                }
                jsonReader.mo16740e();
            }
        }
        jsonReader.mo16741g();
    }

    /* renamed from: e */
    public static void m70283e(JsonReader jsonReader, C3983i c3983i, List list, C1399m c1399m) {
        jsonReader.mo16738b();
        int i11 = 0;
        while (jsonReader.mo16742h()) {
            Layer layerM70278b = AbstractC22041v.m70278b(jsonReader, c3983i);
            if (layerM70278b.getLayerType() == Layer.LayerType.IMAGE) {
                i11++;
            }
            list.add(layerM70278b);
            c1399m.mo5566m(layerM70278b.getId(), layerM70278b);
            if (i11 > 4) {
                AbstractC22411d.m71478c("You have " + i11 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.mo16740e();
    }

    /* renamed from: f */
    public static void m70284f(JsonReader jsonReader, List list) {
        jsonReader.mo16738b();
        while (jsonReader.mo16742h()) {
            jsonReader.mo16739c();
            float fMo16744j = 0.0f;
            String strMo16747n = null;
            float fMo16744j2 = 0.0f;
            while (jsonReader.mo16742h()) {
                int iMo16734G = jsonReader.mo16734G(f65536d);
                if (iMo16734G == 0) {
                    strMo16747n = jsonReader.mo16747n();
                } else if (iMo16734G == 1) {
                    fMo16744j = (float) jsonReader.mo16744j();
                } else if (iMo16734G != 2) {
                    jsonReader.mo16735I();
                    jsonReader.mo16736K();
                } else {
                    fMo16744j2 = (float) jsonReader.mo16744j();
                }
            }
            jsonReader.mo16741g();
            list.add(new Marker(strMo16747n, fMo16744j, fMo16744j2));
        }
        jsonReader.mo16740e();
    }
}
