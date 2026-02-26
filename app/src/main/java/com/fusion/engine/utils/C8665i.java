package com.fusion.engine.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import androidx.core.content.res.AbstractC1576a;
import com.fusion.AbstractC8776h;
import com.fusion.nodes.standard.FontStyle;
import com.taobao.accs.AccsClientConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.utils.i */
/* loaded from: classes.dex */
public final class C8665i {

    /* renamed from: a */
    public static final C8665i f26824a = new C8665i();

    /* renamed from: b */
    public static final Map f26825b = new LinkedHashMap();

    /* renamed from: com.fusion.engine.utils.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26826a;

        static {
            int[] iArr = new int[FontStyle.values().length];
            try {
                iArr[FontStyle.Regular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FontStyle.Bold.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FontStyle.BoldItalic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FontStyle.ExtraBoldItalic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FontStyle.SemiBold.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FontStyle.Medium.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FontStyle.AliBold.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FontStyle.AliRegular.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FontStyle.AliLight.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f26826a = iArr;
        }
    }

    /* renamed from: a */
    public final Typeface m32810a(Context context, FontStyle fontStyle, String str) {
        if (str == null || Build.VERSION.SDK_INT < 26) {
            Typeface typefaceM7006h = AbstractC1576a.m7006h(context, m32812c(fontStyle));
            if (typefaceM7006h == null) {
                typefaceM7006h = Typeface.DEFAULT;
            }
            Intrinsics.checkNotNull(typefaceM7006h);
            return typefaceM7006h;
        }
        AbstractC8664h.m32809a();
        Typeface typefaceBuild = AbstractC8663g.m32808a(context.getAssets(), "fonts/inter_variable.ttf").setFontVariationSettings("'wght' " + str).build();
        if (typefaceBuild == null) {
            typefaceBuild = Typeface.DEFAULT;
        }
        Intrinsics.checkNotNull(typefaceBuild);
        return typefaceBuild;
    }

    /* renamed from: b */
    public final synchronized Typeface m32811b(Context context, FontStyle fontStyle, String str) {
        Object objM32810a;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
            String str2 = fontStyle + "-" + (str == null ? AccsClientConfig.DEFAULT_CONFIGTAG : str);
            Map map = f26825b;
            objM32810a = map.get(str2);
            if (objM32810a == null) {
                objM32810a = f26824a.m32810a(context, fontStyle, str);
                map.put(str2, objM32810a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Typeface) objM32810a;
    }

    /* renamed from: c */
    public final int m32812c(FontStyle fontStyle) {
        switch (a.f26826a[fontStyle.ordinal()]) {
            case 1:
                return AbstractC8776h.f27121h;
            case 2:
                return AbstractC8776h.f27117d;
            case 3:
                return AbstractC8776h.f27118e;
            case 4:
                return AbstractC8776h.f27119f;
            case 5:
                return AbstractC8776h.f27122i;
            case 6:
                return AbstractC8776h.f27120g;
            case 7:
                return AbstractC8776h.f27114a;
            case 8:
                return AbstractC8776h.f27116c;
            case 9:
                return AbstractC8776h.f27115b;
            default:
                return AbstractC8776h.f27121h;
        }
    }
}
