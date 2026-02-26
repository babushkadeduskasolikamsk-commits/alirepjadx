package p638u6;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinVersion;

/* renamed from: u6.s */
/* loaded from: classes3.dex */
public abstract class AbstractC22038s {

    /* renamed from: a */
    public static final JsonReader.C4005a f65522a = JsonReader.C4005a.m16749a("x", "y");

    /* renamed from: u6.s$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f65523a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f65523a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65523a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65523a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public static PointF m70260a(JsonReader jsonReader, float f11) {
        jsonReader.mo16738b();
        float fMo16744j = (float) jsonReader.mo16744j();
        float fMo16744j2 = (float) jsonReader.mo16744j();
        while (jsonReader.mo16748t() != JsonReader.Token.END_ARRAY) {
            jsonReader.mo16736K();
        }
        jsonReader.mo16740e();
        return new PointF(fMo16744j * f11, fMo16744j2 * f11);
    }

    /* renamed from: b */
    public static PointF m70261b(JsonReader jsonReader, float f11) {
        float fMo16744j = (float) jsonReader.mo16744j();
        float fMo16744j2 = (float) jsonReader.mo16744j();
        while (jsonReader.mo16742h()) {
            jsonReader.mo16736K();
        }
        return new PointF(fMo16744j * f11, fMo16744j2 * f11);
    }

    /* renamed from: c */
    public static PointF m70262c(JsonReader jsonReader, float f11) {
        jsonReader.mo16739c();
        float fM70266g = 0.0f;
        float fM70266g2 = 0.0f;
        while (jsonReader.mo16742h()) {
            int iMo16734G = jsonReader.mo16734G(f65522a);
            if (iMo16734G == 0) {
                fM70266g = m70266g(jsonReader);
            } else if (iMo16734G != 1) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                fM70266g2 = m70266g(jsonReader);
            }
        }
        jsonReader.mo16741g();
        return new PointF(fM70266g * f11, fM70266g2 * f11);
    }

    /* renamed from: d */
    public static int m70263d(JsonReader jsonReader) {
        jsonReader.mo16738b();
        int iMo16744j = (int) (jsonReader.mo16744j() * 255.0d);
        int iMo16744j2 = (int) (jsonReader.mo16744j() * 255.0d);
        int iMo16744j3 = (int) (jsonReader.mo16744j() * 255.0d);
        while (jsonReader.mo16742h()) {
            jsonReader.mo16736K();
        }
        jsonReader.mo16740e();
        return Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, iMo16744j, iMo16744j2, iMo16744j3);
    }

    /* renamed from: e */
    public static PointF m70264e(JsonReader jsonReader, float f11) {
        int i11 = a.f65523a[jsonReader.mo16748t().ordinal()];
        if (i11 == 1) {
            return m70261b(jsonReader, f11);
        }
        if (i11 == 2) {
            return m70260a(jsonReader, f11);
        }
        if (i11 == 3) {
            return m70262c(jsonReader, f11);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.mo16748t());
    }

    /* renamed from: f */
    public static List m70265f(JsonReader jsonReader, float f11) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo16738b();
        while (jsonReader.mo16748t() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo16738b();
            arrayList.add(m70264e(jsonReader, f11));
            jsonReader.mo16740e();
        }
        jsonReader.mo16740e();
        return arrayList;
    }

    /* renamed from: g */
    public static float m70266g(JsonReader jsonReader) {
        JsonReader.Token tokenMo16748t = jsonReader.mo16748t();
        int i11 = a.f65523a[tokenMo16748t.ordinal()];
        if (i11 == 1) {
            return (float) jsonReader.mo16744j();
        }
        if (i11 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + tokenMo16748t);
        }
        jsonReader.mo16738b();
        float fMo16744j = (float) jsonReader.mo16744j();
        while (jsonReader.mo16742h()) {
            jsonReader.mo16736K();
        }
        jsonReader.mo16740e();
        return fMo16744j;
    }
}
