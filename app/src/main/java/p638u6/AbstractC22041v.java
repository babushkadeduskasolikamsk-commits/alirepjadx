package p638u6;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p669v6.AbstractC22418k;
import p699w6.C22679a;

/* renamed from: u6.v */
/* loaded from: classes3.dex */
public abstract class AbstractC22041v {

    /* renamed from: a */
    public static final JsonReader.C4005a f65529a = JsonReader.C4005a.m16749a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* renamed from: b */
    public static final JsonReader.C4005a f65530b = JsonReader.C4005a.m16749a("d", "a");

    /* renamed from: c */
    public static final JsonReader.C4005a f65531c = JsonReader.C4005a.m16749a("ty", "nm");

    /* renamed from: u6.v$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f65532a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f65532a = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65532a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static Layer m70277a(C3983i c3983i) {
        Rect rectM16685b = c3983i.m16685b();
        List list = Collections.EMPTY_LIST;
        return new Layer(list, c3983i, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new AnimatableTransform(), 0, 0, 0, 0.0f, 0.0f, rectM16685b.width(), rectM16685b.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null, LBlendMode.NORMAL);
    }

    /* renamed from: b */
    public static Layer m70278b(JsonReader jsonReader, C3983i c3983i) {
        Float f11;
        boolean z11;
        float f12;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Layer.MatteType matteType = Layer.MatteType.NONE;
        LBlendMode lBlendMode = LBlendMode.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.mo16739c();
        boolean z12 = false;
        Layer.MatteType matteType2 = matteType;
        LBlendMode lBlendMode2 = lBlendMode;
        String strMo16747n = null;
        AnimatableTextFrame animatableTextFrameM70218d = null;
        AnimatableTextProperties animatableTextPropertiesM70203a = null;
        AnimatableFloatValue animatableFloatValueM70220f = null;
        BlurEffect blurEffectM70228b = null;
        C22024j c22024jM70245b = null;
        long jMo16745k = 0;
        long jMo16745k2 = -1;
        boolean z13 = false;
        float fMo16744j = 1.0f;
        float fMo16744j2 = 0.0f;
        float fM16689f = 0.0f;
        int iMo16745k = 0;
        int iMo16745k2 = 0;
        int color = 0;
        float fMo16744j3 = 0.0f;
        float fMo16744j4 = 0.0f;
        float fMo16744j5 = 0.0f;
        boolean zMo16743i = false;
        String strMo16747n2 = "UNSET";
        String strMo16747n3 = null;
        AnimatableTransform animatableTransform = null;
        Layer.LayerType layerType = null;
        while (jsonReader.mo16742h()) {
            switch (jsonReader.mo16734G(f65529a)) {
                case 0:
                    strMo16747n2 = jsonReader.mo16747n();
                    z12 = false;
                    break;
                case 1:
                    jMo16745k = jsonReader.mo16745k();
                    z12 = false;
                    break;
                case 2:
                    strMo16747n = jsonReader.mo16747n();
                    z12 = false;
                    break;
                case 3:
                    f12 = fMo16744j;
                    int iMo16745k3 = jsonReader.mo16745k();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iMo16745k3 < layerType.ordinal()) {
                        layerType = Layer.LayerType.values()[iMo16745k3];
                    }
                    fMo16744j = f12;
                    z12 = false;
                    break;
                case 4:
                    jMo16745k2 = jsonReader.mo16745k();
                    z12 = false;
                    break;
                case 5:
                    iMo16745k = (int) (jsonReader.mo16745k() * AbstractC22418k.m71524e());
                    z12 = false;
                    break;
                case 6:
                    iMo16745k2 = (int) (jsonReader.mo16745k() * AbstractC22418k.m71524e());
                    z12 = false;
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.mo16747n());
                    z12 = false;
                    break;
                case 8:
                    animatableTransform = AbstractC22010c.m70213g(jsonReader, c3983i);
                    z12 = false;
                    break;
                case 9:
                    f12 = fMo16744j;
                    int iMo16745k4 = jsonReader.mo16745k();
                    if (iMo16745k4 >= Layer.MatteType.values().length) {
                        c3983i.m16684a("Unsupported matte type: " + iMo16745k4);
                    } else {
                        matteType2 = Layer.MatteType.values()[iMo16745k4];
                        int i11 = a.f65532a[matteType2.ordinal()];
                        if (i11 == 1) {
                            c3983i.m16684a("Unsupported matte type: Luma");
                        } else if (i11 == 2) {
                            c3983i.m16684a("Unsupported matte type: Luma Inverted");
                        }
                        c3983i.m16701r(1);
                    }
                    fMo16744j = f12;
                    z12 = false;
                    break;
                case 10:
                    f12 = fMo16744j;
                    jsonReader.mo16738b();
                    while (jsonReader.mo16742h()) {
                        arrayList.add(AbstractC22043x.m70285a(jsonReader, c3983i));
                    }
                    c3983i.m16701r(arrayList.size());
                    jsonReader.mo16740e();
                    fMo16744j = f12;
                    z12 = false;
                    break;
                case 11:
                    f12 = fMo16744j;
                    jsonReader.mo16738b();
                    while (jsonReader.mo16742h()) {
                        ContentModel contentModelM70234a = AbstractC22020h.m70234a(jsonReader, c3983i);
                        if (contentModelM70234a != null) {
                            arrayList2.add(contentModelM70234a);
                        }
                    }
                    jsonReader.mo16740e();
                    fMo16744j = f12;
                    z12 = false;
                    break;
                case 12:
                    f12 = fMo16744j;
                    jsonReader.mo16739c();
                    while (jsonReader.mo16742h()) {
                        int iMo16734G = jsonReader.mo16734G(f65530b);
                        if (iMo16734G == 0) {
                            animatableTextFrameM70218d = AbstractC22012d.m70218d(jsonReader, c3983i);
                        } else if (iMo16734G != 1) {
                            jsonReader.mo16735I();
                            jsonReader.mo16736K();
                        } else {
                            jsonReader.mo16738b();
                            if (jsonReader.mo16742h()) {
                                animatableTextPropertiesM70203a = AbstractC22008b.m70203a(jsonReader, c3983i);
                            }
                            while (jsonReader.mo16742h()) {
                                jsonReader.mo16736K();
                            }
                            jsonReader.mo16740e();
                        }
                    }
                    jsonReader.mo16741g();
                    fMo16744j = f12;
                    z12 = false;
                    break;
                case 13:
                    f12 = fMo16744j;
                    jsonReader.mo16738b();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.mo16742h()) {
                        jsonReader.mo16739c();
                        while (jsonReader.mo16742h()) {
                            int iMo16734G2 = jsonReader.mo16734G(f65531c);
                            if (iMo16734G2 == 0) {
                                int iMo16745k5 = jsonReader.mo16745k();
                                if (iMo16745k5 == 29) {
                                    blurEffectM70228b = AbstractC22014e.m70228b(jsonReader, c3983i);
                                } else if (iMo16745k5 == 25) {
                                    c22024jM70245b = new C22026k().m70245b(jsonReader, c3983i);
                                }
                            } else if (iMo16734G2 != 1) {
                                jsonReader.mo16735I();
                                jsonReader.mo16736K();
                            } else {
                                arrayList3.add(jsonReader.mo16747n());
                            }
                        }
                        jsonReader.mo16741g();
                    }
                    jsonReader.mo16740e();
                    c3983i.m16684a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fMo16744j = f12;
                    z12 = false;
                    break;
                case 14:
                    fMo16744j = (float) jsonReader.mo16744j();
                    z12 = false;
                    break;
                case 15:
                    fMo16744j5 = (float) jsonReader.mo16744j();
                    z12 = false;
                    break;
                case 16:
                    f12 = fMo16744j;
                    fMo16744j3 = (float) (jsonReader.mo16744j() * AbstractC22418k.m71524e());
                    fMo16744j = f12;
                    z12 = false;
                    break;
                case 17:
                    f12 = fMo16744j;
                    fMo16744j4 = (float) (jsonReader.mo16744j() * AbstractC22418k.m71524e());
                    fMo16744j = f12;
                    z12 = false;
                    break;
                case 18:
                    fMo16744j2 = (float) jsonReader.mo16744j();
                    break;
                case 19:
                    fM16689f = (float) jsonReader.mo16744j();
                    break;
                case 20:
                    animatableFloatValueM70220f = AbstractC22012d.m70220f(jsonReader, c3983i, z12);
                    break;
                case 21:
                    strMo16747n3 = jsonReader.mo16747n();
                    break;
                case 22:
                    zMo16743i = jsonReader.mo16743i();
                    break;
                case 23:
                    if (jsonReader.mo16745k() != 1) {
                        z13 = false;
                        break;
                    } else {
                        z13 = true;
                        break;
                    }
                case 24:
                    int iMo16745k6 = jsonReader.mo16745k();
                    if (iMo16745k6 < LBlendMode.values().length) {
                        lBlendMode2 = LBlendMode.values()[iMo16745k6];
                        break;
                    } else {
                        c3983i.m16684a("Unsupported Blend Mode: " + iMo16745k6);
                        lBlendMode2 = LBlendMode.NORMAL;
                        break;
                    }
                default:
                    jsonReader.mo16735I();
                    jsonReader.mo16736K();
                    f12 = fMo16744j;
                    fMo16744j = f12;
                    z12 = false;
                    break;
            }
        }
        float f13 = fMo16744j;
        jsonReader.mo16741g();
        ArrayList arrayList4 = new ArrayList();
        if (fMo16744j2 > 0.0f) {
            z11 = z13;
            f11 = fValueOf;
            arrayList4.add(new C22679a(c3983i, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fMo16744j2)));
        } else {
            f11 = fValueOf;
            z11 = z13;
        }
        if (fM16689f <= 0.0f) {
            fM16689f = c3983i.m16689f();
        }
        arrayList4.add(new C22679a(c3983i, fValueOf2, fValueOf2, null, fMo16744j2, Float.valueOf(fM16689f)));
        arrayList4.add(new C22679a(c3983i, f11, f11, null, fM16689f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo16747n2.endsWith(".ai") || "ai".equals(strMo16747n3)) {
            c3983i.m16684a("Convert your Illustrator layers to shape layers.");
        }
        if (z11) {
            if (animatableTransform == null) {
                animatableTransform = new AnimatableTransform();
            }
            animatableTransform.setAutoOrient(z11);
        }
        return new Layer(arrayList2, c3983i, strMo16747n2, jMo16745k, layerType, jMo16745k2, strMo16747n, arrayList, animatableTransform, iMo16745k, iMo16745k2, color, f13, fMo16744j5, fMo16744j3, fMo16744j4, animatableTextFrameM70218d, animatableTextPropertiesM70203a, arrayList4, matteType2, animatableFloatValueM70220f, zMo16743i, blurEffectM70228b, c22024jM70245b, lBlendMode2);
    }
}
