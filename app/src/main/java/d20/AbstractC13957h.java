package d20;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import p695w2.AbstractC22626a;

/* renamed from: d20.h */
/* loaded from: classes5.dex */
public abstract class AbstractC13957h {
    /* renamed from: a */
    public static Typeface m49426a(Context context, Typeface typeface) {
        return m49427b(context.getResources().getConfiguration(), typeface);
    }

    /* renamed from: b */
    public static Typeface m49427b(Configuration configuration, Typeface typeface) {
        int i11;
        if (Build.VERSION.SDK_INT < 31 || (i11 = configuration.fontWeightAdjustment) == Integer.MAX_VALUE || i11 == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, AbstractC22626a.m72048c(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }
}
