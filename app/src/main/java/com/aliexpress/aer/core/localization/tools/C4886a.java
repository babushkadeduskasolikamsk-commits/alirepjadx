package com.aliexpress.aer.core.localization.tools;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.framework.pojo.MailingAddress;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.core.localization.tools.a */
/* loaded from: classes.dex */
public final class C4886a {

    /* renamed from: a */
    public static final C4886a f17396a = new C4886a();

    /* renamed from: b */
    public static final Locale f17397b = new Locale("ru", "RU");

    /* renamed from: c */
    public static Context f17398c;

    /* renamed from: d */
    public static InterfaceC4887b f17399d;

    /* renamed from: e */
    public static String f17400e;

    /* renamed from: a */
    public static final synchronized String m20334a() {
        String str;
        try {
            if (f17400e == null) {
                C4886a c4886a = f17396a;
                c4886a.m20342h();
                String strM20337b = c4886a.m20337b();
                if (strM20337b == null) {
                    strM20337b = MailingAddress.TARGET_LANG_RU;
                }
                f17400e = strM20337b;
            }
            str = f17400e;
            Intrinsics.checkNotNull(str);
        } catch (Throwable th2) {
            throw th2;
        }
        return str;
    }

    /* renamed from: d */
    public static final void m20335d(Context appContext, InterfaceC4887b resourcesManager) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(resourcesManager, "resourcesManager");
        f17398c = appContext;
        f17399d = resourcesManager;
    }

    /* renamed from: i */
    public static final Locale m20336i(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        if (size == 1) {
            Locale localeBuild = new Locale.Builder().setLanguage((String) listSplit$default.get(0)).build();
            Intrinsics.checkNotNullExpressionValue(localeBuild, "build(...)");
            return localeBuild;
        }
        if (size == 2) {
            Locale localeBuild2 = ((String) listSplit$default.get(1)).length() == 2 ? new Locale.Builder().setLanguage((String) listSplit$default.get(0)).setRegion((String) listSplit$default.get(1)).build() : new Locale.Builder().setLanguage((String) listSplit$default.get(0)).setScript((String) listSplit$default.get(1)).build();
            Intrinsics.checkNotNull(localeBuild2);
            return localeBuild2;
        }
        if (size != 3) {
            return f17397b;
        }
        Locale localeBuild3 = new Locale.Builder().setLanguage((String) listSplit$default.get(0)).setScript((String) listSplit$default.get(1)).setRegion((String) listSplit$default.get(2)).build();
        Intrinsics.checkNotNullExpressionValue(localeBuild3, "build(...)");
        return localeBuild3;
    }

    /* renamed from: b */
    public final String m20337b() {
        Context context = f17398c;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = m20338c(context).getString(CommonUrlParts.LOCALE, null);
        if (string != null) {
            return string;
        }
        Context context2 = f17398c;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context2 = null;
        }
        String string2 = m20338c(context2).getString("language", null);
        if (string2 != null) {
            return m20339e(string2);
        }
        return null;
    }

    /* renamed from: c */
    public final SharedPreferences m20338c(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.alibaba.aliexpresshd", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* renamed from: e */
    public final String m20339e(String str) {
        String str2 = (String) StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null).get(0);
        return (!Intrinsics.areEqual(str2, "ru") && Intrinsics.areEqual(str2, "en")) ? MailingAddress.TARGET_LANG_EN : MailingAddress.TARGET_LANG_RU;
    }

    /* renamed from: f */
    public final void m20340f(String str) {
        Context context = f17398c;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        m20338c(context).edit().putString(CommonUrlParts.LOCALE, str).apply();
    }

    /* renamed from: g */
    public final void m20341g(String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        m20342h();
        if (Intrinsics.areEqual(f17400e, locale)) {
            return;
        }
        f17400e = locale;
        m20340f(locale);
        InterfaceC4887b interfaceC4887b = f17399d;
        Context context = null;
        if (interfaceC4887b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resourcesManager");
            interfaceC4887b = null;
        }
        interfaceC4887b.mo20343a(locale);
        AndroidResourcesUtils androidResourcesUtils = AndroidResourcesUtils.f17395a;
        Context context2 = f17398c;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context = context2;
        }
        androidResourcesUtils.m20333a(context);
    }

    /* renamed from: h */
    public final void m20342h() {
        if (f17398c == null) {
            throw new IllegalStateException("LocaleManager must be initialized first");
        }
    }
}
