package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.List;
import p509q6.C20379i;
import p699w6.C22679a;

/* renamed from: u6.u */
/* loaded from: classes3.dex */
public abstract class AbstractC22040u {

    /* renamed from: a */
    public static JsonReader.C4005a f65528a = JsonReader.C4005a.m16749a("k");

    /* renamed from: a */
    public static List m70275a(JsonReader jsonReader, C3983i c3983i, float f11, InterfaceC22033n0 interfaceC22033n0, boolean z11) {
        JsonReader jsonReader2;
        C3983i c3983i2;
        float f12;
        InterfaceC22033n0 interfaceC22033n02;
        boolean z12;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo16748t() == JsonReader.Token.STRING) {
            c3983i.m16684a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.mo16739c();
        while (jsonReader.mo16742h()) {
            if (jsonReader.mo16734G(f65528a) != 0) {
                jsonReader.mo16736K();
            } else if (jsonReader.mo16748t() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.mo16738b();
                if (jsonReader.mo16748t() == JsonReader.Token.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    C3983i c3983i3 = c3983i;
                    float f13 = f11;
                    InterfaceC22033n0 interfaceC22033n03 = interfaceC22033n0;
                    boolean z13 = z11;
                    C22679a c22679aM70269c = AbstractC22039t.m70269c(jsonReader3, c3983i3, f13, interfaceC22033n03, false, z13);
                    jsonReader2 = jsonReader3;
                    c3983i2 = c3983i3;
                    f12 = f13;
                    interfaceC22033n02 = interfaceC22033n03;
                    z12 = z13;
                    arrayList.add(c22679aM70269c);
                } else {
                    jsonReader2 = jsonReader;
                    c3983i2 = c3983i;
                    f12 = f11;
                    interfaceC22033n02 = interfaceC22033n0;
                    z12 = z11;
                    while (jsonReader2.mo16742h()) {
                        arrayList.add(AbstractC22039t.m70269c(jsonReader2, c3983i2, f12, interfaceC22033n02, true, z12));
                    }
                }
                jsonReader2.mo16740e();
                jsonReader = jsonReader2;
                c3983i = c3983i2;
                f11 = f12;
                interfaceC22033n0 = interfaceC22033n02;
                z11 = z12;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(AbstractC22039t.m70269c(jsonReader4, c3983i, f11, interfaceC22033n0, false, z11));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.mo16741g();
        m70276b(arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public static void m70276b(List list) {
        int i11;
        Object obj;
        int size = list.size();
        int i12 = 0;
        while (true) {
            i11 = size - 1;
            if (i12 >= i11) {
                break;
            }
            C22679a c22679a = (C22679a) list.get(i12);
            i12++;
            C22679a c22679a2 = (C22679a) list.get(i12);
            c22679a.f67426h = Float.valueOf(c22679a2.f67425g);
            if (c22679a.f67421c == null && (obj = c22679a2.f67420b) != null) {
                c22679a.f67421c = obj;
                if (c22679a instanceof C20379i) {
                    ((C20379i) c22679a).m65254j();
                }
            }
        }
        C22679a c22679a3 = (C22679a) list.get(i11);
        if ((c22679a3.f67420b == null || c22679a3.f67421c == null) && list.size() > 1) {
            list.remove(c22679a3);
        }
    }
}
