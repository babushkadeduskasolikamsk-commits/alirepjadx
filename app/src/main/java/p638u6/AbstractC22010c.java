package p638u6;

import android.graphics.PointF;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import p699w6.C22679a;
import p699w6.C22682d;

/* renamed from: u6.c */
/* loaded from: classes3.dex */
public abstract class AbstractC22010c {

    /* renamed from: a */
    public static final JsonReader.C4005a f65477a = JsonReader.C4005a.m16749a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* renamed from: b */
    public static final JsonReader.C4005a f65478b = JsonReader.C4005a.m16749a("k");

    /* renamed from: a */
    public static boolean m70207a(AnimatablePathValue animatablePathValue) {
        if (animatablePathValue != null) {
            return animatablePathValue.isStatic() && ((PointF) animatablePathValue.getKeyframes().get(0).f67420b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m70208b(AnimatableValue animatableValue) {
        if (animatableValue != null) {
            return !(animatableValue instanceof AnimatableSplitDimensionPathValue) && animatableValue.isStatic() && ((PointF) animatableValue.getKeyframes().get(0).f67420b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m70209c(AnimatableFloatValue animatableFloatValue) {
        if (animatableFloatValue != null) {
            return animatableFloatValue.isStatic() && ((Float) ((C22679a) animatableFloatValue.getKeyframes().get(0)).f67420b).floatValue() == 0.0f;
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m70210d(AnimatableScaleValue animatableScaleValue) {
        if (animatableScaleValue != null) {
            return animatableScaleValue.isStatic() && ((C22682d) ((C22679a) animatableScaleValue.getKeyframes().get(0)).f67420b).m72256a(1.0f, 1.0f);
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m70211e(AnimatableFloatValue animatableFloatValue) {
        if (animatableFloatValue != null) {
            return animatableFloatValue.isStatic() && ((Float) ((C22679a) animatableFloatValue.getKeyframes().get(0)).f67420b).floatValue() == 0.0f;
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m70212f(AnimatableFloatValue animatableFloatValue) {
        if (animatableFloatValue != null) {
            return animatableFloatValue.isStatic() && ((Float) ((C22679a) animatableFloatValue.getKeyframes().get(0)).f67420b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.airbnb.lottie.model.animatable.AnimatableTransform m70213g(com.airbnb.lottie.parser.moshi.JsonReader r26, com.airbnb.lottie.C3983i r27) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p638u6.AbstractC22010c.m70213g(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.i):com.airbnb.lottie.model.animatable.AnimatableTransform");
    }
}
