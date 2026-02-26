package com.yandex.authsdk.internal;

import android.os.Build;
import com.adjust.sdk.Constants;
import com.yandex.authsdk.YandexAuthOptions;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* renamed from: com.yandex.authsdk.internal.g */
/* loaded from: classes5.dex */
public final class C13394g {

    /* renamed from: a */
    public static final a f40088a = new a(null);

    /* renamed from: b */
    public static final boolean f40089b;

    /* renamed from: com.yandex.authsdk.internal.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        f40089b = Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: a */
    public final String m47850a(YandexAuthOptions yandexAuthOptions) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(m47851b(yandexAuthOptions), Constants.ENCODING);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(createRedirectUrl(options), \"UTF-8\")");
        return strEncode;
    }

    /* renamed from: b */
    public final String m47851b(YandexAuthOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (f40089b) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("https://yx%s.%s/auth/finish?platform=android", Arrays.copyOf(new Object[]{options.getClientId(), options.getOauthHost()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("yx%s:///auth/finish?platform=android", Arrays.copyOf(new Object[]{options.getClientId()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        return str2;
    }

    /* renamed from: c */
    public final String m47852c(YandexAuthOptions yandexAuthOptions) {
        String oauthHost = yandexAuthOptions.getOauthHost();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        return AbstractC13390c.m47836a(oauthHost, locale);
    }

    /* renamed from: d */
    public final String m47853d(YandexAuthOptions options, String state) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(state, "state");
        String strM47850a = m47850a(options);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("https://%s/authorize?response_type=token&client_id=%s&redirect_uri=%s&state=%s&force_confirm=true&origin=yandex_auth_sdk_android_v3", Arrays.copyOf(new Object[]{m47852c(options), options.getClientId(), strM47850a, state}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        String string = new StringBuilder(str).toString();
        Intrinsics.checkNotNullExpressionValue(string, "String.format(\n         …}\n            .toString()");
        return string;
    }
}
