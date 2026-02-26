package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.List;
import p669v6.AbstractC22418k;
import p699w6.C22679a;

/* renamed from: u6.d */
/* loaded from: classes3.dex */
public abstract class AbstractC22012d {
    /* renamed from: a */
    public static List m70215a(JsonReader jsonReader, float f11, C3983i c3983i, InterfaceC22033n0 interfaceC22033n0) {
        return AbstractC22040u.m70275a(jsonReader, c3983i, f11, interfaceC22033n0, false);
    }

    /* renamed from: b */
    public static List m70216b(JsonReader jsonReader, C3983i c3983i, InterfaceC22033n0 interfaceC22033n0) {
        return AbstractC22040u.m70275a(jsonReader, c3983i, 1.0f, interfaceC22033n0, false);
    }

    /* renamed from: c */
    public static AnimatableColorValue m70217c(JsonReader jsonReader, C3983i c3983i) {
        return new AnimatableColorValue(m70216b(jsonReader, c3983i, C22018g.f65486a));
    }

    /* renamed from: d */
    public static AnimatableTextFrame m70218d(JsonReader jsonReader, C3983i c3983i) {
        return new AnimatableTextFrame(m70215a(jsonReader, AbstractC22418k.m71524e(), c3983i, C22022i.f65491a));
    }

    /* renamed from: e */
    public static AnimatableFloatValue m70219e(JsonReader jsonReader, C3983i c3983i) {
        return m70220f(jsonReader, c3983i, true);
    }

    /* renamed from: f */
    public static AnimatableFloatValue m70220f(JsonReader jsonReader, C3983i c3983i, boolean z11) {
        return new AnimatableFloatValue(m70215a(jsonReader, z11 ? AbstractC22418k.m71524e() : 1.0f, c3983i, C22028l.f65508a));
    }

    /* renamed from: g */
    public static AnimatableGradientColorValue m70221g(JsonReader jsonReader, C3983i c3983i, int i11) {
        return new AnimatableGradientColorValue(m70216b(jsonReader, c3983i, new C22034o(i11)));
    }

    /* renamed from: h */
    public static AnimatableIntegerValue m70222h(JsonReader jsonReader, C3983i c3983i) {
        return new AnimatableIntegerValue(m70216b(jsonReader, c3983i, C22037r.f65521a));
    }

    /* renamed from: i */
    public static AnimatablePointValue m70223i(JsonReader jsonReader, C3983i c3983i) {
        return new AnimatablePointValue(AbstractC22040u.m70275a(jsonReader, c3983i, AbstractC22418k.m71524e(), C22009b0.f65476a, true));
    }

    /* renamed from: j */
    public static AnimatableScaleValue m70224j(JsonReader jsonReader, C3983i c3983i) {
        return new AnimatableScaleValue((List<C22679a>) m70216b(jsonReader, c3983i, C22019g0.f65487a));
    }

    /* renamed from: k */
    public static AnimatableShapeValue m70225k(JsonReader jsonReader, C3983i c3983i) {
        return new AnimatableShapeValue(m70215a(jsonReader, AbstractC22418k.m71524e(), c3983i, C22021h0.f65489a));
    }
}
