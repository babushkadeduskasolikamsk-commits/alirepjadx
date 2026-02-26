package com.aliexpress.aer.core.localization.tools;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.util.DisplayMetrics;
import android.util.Log;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p646uf.AbstractC22219e;
import p646uf.AbstractC22220f;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AndroidResourcesUtils {

    /* renamed from: a */
    public static final AndroidResourcesUtils f17395a = new AndroidResourcesUtils();

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/core/localization/tools/AndroidResourcesUtils$ChangeResourcesLocaleException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "localization_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class ChangeResourcesLocaleException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeResourcesLocaleException(@NotNull Exception cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* renamed from: b */
    public static final void m20331b(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Locale localeM20336i = C4886a.m20336i(C4886a.m20334a());
        try {
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            configuration.setLocale(localeM20336i);
            configuration.setLayoutDirection(localeM20336i);
            resources.updateConfiguration(configuration, displayMetrics);
        } catch (Exception e11) {
            Log.e("LocaleManager", "Cannot update locale", e11);
            C21415i.m68740b().m68743e(new ChangeResourcesLocaleException(e11));
        }
    }

    /* renamed from: c */
    public static final Context m20332c(Context context) {
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        Locale localeM20336i = C4886a.m20336i(C4886a.m20334a());
        try {
            resources = context.getResources();
            configuration = resources.getConfiguration();
        } catch (Exception e11) {
            Log.e("LocaleManager", "Cannot update locale", e11);
            C21415i.m68740b().m68743e(new ChangeResourcesLocaleException(e11));
        }
        if (Build.VERSION.SDK_INT < 24) {
            configuration.setLocale(localeM20336i);
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            return context;
        }
        configuration.setLocale(localeM20336i);
        AbstractC22220f.m70866a();
        LocaleList localeListM70865a = AbstractC22219e.m70865a(new Locale[]{localeM20336i});
        LocaleList.setDefault(localeListM70865a);
        configuration.setLocales(localeListM70865a);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }

    /* renamed from: a */
    public final void m20333a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale localeM20336i = C4886a.m20336i(C4886a.m20334a());
        Resources resources = context.getResources();
        try {
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
            if (Build.VERSION.SDK_INT >= 24) {
                configuration.setLocale(localeM20336i);
                configuration.setLayoutDirection(localeM20336i);
                AbstractC22220f.m70866a();
                LocaleList localeListM70865a = AbstractC22219e.m70865a(new Locale[]{localeM20336i});
                LocaleList.setDefault(localeListM70865a);
                configuration.setLocales(localeListM70865a);
            } else {
                configuration.setLocale(localeM20336i);
            }
            context.getResources().updateConfiguration(configuration, displayMetrics);
        } catch (Exception e11) {
            Log.e("LocaleManager", "Cannot update locale", e11);
            C21415i.m68740b().m68743e(new ChangeResourcesLocaleException(e11));
        }
    }
}
