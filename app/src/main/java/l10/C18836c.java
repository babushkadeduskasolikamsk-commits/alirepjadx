package l10;

import android.animation.TypeEvaluator;
import kotlin.KotlinVersion;

/* renamed from: l10.c */
/* loaded from: classes5.dex */
public class C18836c implements TypeEvaluator {

    /* renamed from: a */
    public static final C18836c f54918a = new C18836c();

    /* renamed from: b */
    public static C18836c m60538b() {
        return f54918a;
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer evaluate(float f11, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f12 = ((iIntValue >> 24) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f13 = ((iIntValue >> 16) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f14 = ((iIntValue >> 8) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f15 = ((iIntValue2 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f16 = ((iIntValue2 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float f17 = ((iIntValue2 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f;
        float fPow = (float) Math.pow(f13, 2.2d);
        float fPow2 = (float) Math.pow(f14, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(f16, 2.2d);
        float f18 = f12 + ((f15 - f12) * f11);
        float fPow5 = fPow2 + ((((float) Math.pow(f17, 2.2d)) - fPow2) * f11);
        float fPow6 = fPow3 + (f11 * (((float) Math.pow((iIntValue2 & KotlinVersion.MAX_COMPONENT_VALUE) / 255.0f, 2.2d)) - fPow3));
        return Integer.valueOf((Math.round(((float) Math.pow(fPow + ((fPow4 - fPow) * f11), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round(f18 * 255.0f) << 24) | (Math.round(((float) Math.pow(fPow5, 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(fPow6, 0.45454545454545453d)) * 255.0f));
    }
}
