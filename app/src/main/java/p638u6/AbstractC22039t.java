package p638u6;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.C1392h0;
import com.airbnb.lottie.AbstractC3973d;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.lang.ref.WeakReference;
import p031b3.AbstractC3280a;
import p669v6.AbstractC22416i;
import p669v6.AbstractC22418k;
import p699w6.C22679a;

/* renamed from: u6.t */
/* loaded from: classes3.dex */
public abstract class AbstractC22039t {

    /* renamed from: b */
    public static C1392h0 f65525b;

    /* renamed from: a */
    public static final Interpolator f65524a = new LinearInterpolator();

    /* renamed from: c */
    public static JsonReader.C4005a f65526c = JsonReader.C4005a.m16749a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* renamed from: d */
    public static JsonReader.C4005a f65527d = JsonReader.C4005a.m16749a("x", "y");

    /* renamed from: a */
    public static WeakReference m70267a(int i11) {
        WeakReference weakReference;
        synchronized (AbstractC22039t.class) {
            weakReference = (WeakReference) m70273g().m5530e(i11);
        }
        return weakReference;
    }

    /* renamed from: b */
    public static Interpolator m70268b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorM14921a;
        pointF.x = AbstractC22416i.m71509b(pointF.x, -1.0f, 1.0f);
        pointF.y = AbstractC22416i.m71509b(pointF.y, -100.0f, 100.0f);
        pointF2.x = AbstractC22416i.m71509b(pointF2.x, -1.0f, 1.0f);
        float fM71509b = AbstractC22416i.m71509b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM71509b;
        int iM71528i = AbstractC22418k.m71528i(pointF.x, pointF.y, pointF2.x, fM71509b);
        WeakReference weakReferenceM70267a = AbstractC3973d.m16676e() ? null : m70267a(iM71528i);
        Interpolator interpolator = weakReferenceM70267a != null ? (Interpolator) weakReferenceM70267a.get() : null;
        if (weakReferenceM70267a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorM14921a = AbstractC3280a.m14921a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e11) {
            interpolatorM14921a = "The Path cannot loop back on itself.".equals(e11.getMessage()) ? AbstractC3280a.m14921a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!AbstractC3973d.m16676e()) {
            try {
                m70274h(iM71528i, new WeakReference(interpolatorM14921a));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorM14921a;
    }

    /* renamed from: c */
    public static C22679a m70269c(JsonReader jsonReader, C3983i c3983i, float f11, InterfaceC22033n0 interfaceC22033n0, boolean z11, boolean z12) {
        return (z11 && z12) ? m70271e(c3983i, jsonReader, f11, interfaceC22033n0) : z11 ? m70270d(c3983i, jsonReader, f11, interfaceC22033n0) : m70272f(jsonReader, f11, interfaceC22033n0);
    }

    /* renamed from: d */
    public static C22679a m70270d(C3983i c3983i, JsonReader jsonReader, float f11, InterfaceC22033n0 interfaceC22033n0) {
        Interpolator interpolatorM70268b;
        Object obj;
        jsonReader.mo16739c();
        PointF pointFM70264e = null;
        PointF pointFM70264e2 = null;
        Object objMo70201a = null;
        Object objMo70201a2 = null;
        PointF pointFM70264e3 = null;
        PointF pointFM70264e4 = null;
        boolean z11 = false;
        float fMo16744j = 0.0f;
        while (jsonReader.mo16742h()) {
            switch (jsonReader.mo16734G(f65526c)) {
                case 0:
                    fMo16744j = (float) jsonReader.mo16744j();
                    break;
                case 1:
                    objMo70201a2 = interfaceC22033n0.mo70201a(jsonReader, f11);
                    break;
                case 2:
                    objMo70201a = interfaceC22033n0.mo70201a(jsonReader, f11);
                    break;
                case 3:
                    pointFM70264e = AbstractC22038s.m70264e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFM70264e2 = AbstractC22038s.m70264e(jsonReader, 1.0f);
                    break;
                case 5:
                    if (jsonReader.mo16745k() != 1) {
                        z11 = false;
                        break;
                    } else {
                        z11 = true;
                        break;
                    }
                case 6:
                    pointFM70264e3 = AbstractC22038s.m70264e(jsonReader, f11);
                    break;
                case 7:
                    pointFM70264e4 = AbstractC22038s.m70264e(jsonReader, f11);
                    break;
                default:
                    jsonReader.mo16736K();
                    break;
            }
        }
        jsonReader.mo16741g();
        if (z11) {
            interpolatorM70268b = f65524a;
            obj = objMo70201a2;
        } else {
            interpolatorM70268b = (pointFM70264e == null || pointFM70264e2 == null) ? f65524a : m70268b(pointFM70264e, pointFM70264e2);
            obj = objMo70201a;
        }
        C22679a c22679a = new C22679a(c3983i, objMo70201a2, obj, interpolatorM70268b, fMo16744j, null);
        c22679a.f67433o = pointFM70264e3;
        c22679a.f67434p = pointFM70264e4;
        return c22679a;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p699w6.C22679a m70271e(com.airbnb.lottie.C3983i r21, com.airbnb.lottie.parser.moshi.JsonReader r22, float r23, p638u6.InterfaceC22033n0 r24) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p638u6.AbstractC22039t.m70271e(com.airbnb.lottie.i, com.airbnb.lottie.parser.moshi.JsonReader, float, u6.n0):w6.a");
    }

    /* renamed from: f */
    public static C22679a m70272f(JsonReader jsonReader, float f11, InterfaceC22033n0 interfaceC22033n0) {
        return new C22679a(interfaceC22033n0.mo70201a(jsonReader, f11));
    }

    /* renamed from: g */
    public static C1392h0 m70273g() {
        if (f65525b == null) {
            f65525b = new C1392h0();
        }
        return f65525b;
    }

    /* renamed from: h */
    public static void m70274h(int i11, WeakReference weakReference) {
        synchronized (AbstractC22039t.class) {
            f65525b.m5535m(i11, weakReference);
        }
    }
}
