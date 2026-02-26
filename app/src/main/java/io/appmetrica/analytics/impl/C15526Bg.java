package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.AdvIdWithLimitedAppender;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.appmetrica.analytics.networktasks.internal.IParamsAppender;
import io.appmetrica.analytics.networktasks.internal.NetworkTaskForSendingDataParamsAppender;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;
import org.android.agoo.common.AgooConstants;

/* renamed from: io.appmetrica.analytics.impl.Bg */
/* loaded from: classes6.dex */
public final class C15526Bg implements IParamsAppender {

    /* renamed from: a */
    public final AdvIdWithLimitedAppender f45929a;

    /* renamed from: b */
    public final NetworkTaskForSendingDataParamsAppender f45930b;

    /* renamed from: c */
    public C16425m7 f45931c;

    /* renamed from: d */
    public long f45932d;

    public C15526Bg(@NonNull RequestBodyEncrypter requestBodyEncrypter) {
        this(new AdvIdWithLimitedAppender(), new NetworkTaskForSendingDataParamsAppender(requestBodyEncrypter));
    }

    /* renamed from: a */
    public final void m53688a(@NonNull C16425m7 c16425m7) {
        this.f45931c = c16425m7;
    }

    public C15526Bg(AdvIdWithLimitedAppender advIdWithLimitedAppender, NetworkTaskForSendingDataParamsAppender networkTaskForSendingDataParamsAppender) {
        this.f45929a = advIdWithLimitedAppender;
        this.f45930b = networkTaskForSendingDataParamsAppender;
    }

    /* renamed from: a */
    public final void m53686a(long j11) {
        this.f45932d = j11;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.IParamsAppender
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void appendParams(@NonNull Uri.Builder builder, @NonNull C15798Mg c15798Mg) {
        builder.path(AgooConstants.MESSAGE_REPORT);
        this.f45930b.appendEncryptedData(builder);
        C16425m7 c16425m7 = this.f45931c;
        if (c16425m7 != null) {
            builder.appendQueryParameter(CommonUrlParts.DEVICE_ID, StringUtils.ifIsEmptyToDef(c16425m7.f48137a, c15798Mg.getDeviceId()));
            builder.appendQueryParameter(CommonUrlParts.UUID, StringUtils.ifIsEmptyToDef(this.f45931c.f48138b, c15798Mg.getUuid()));
            m53685a(builder, CommonUrlParts.ANALYTICS_SDK_VERSION_NAME, this.f45931c.f48139c);
            builder.appendQueryParameter(CommonUrlParts.APP_VERSION, StringUtils.ifIsEmptyToDef(this.f45931c.f48142f, c15798Mg.getAppVersion()));
            builder.appendQueryParameter(CommonUrlParts.APP_VERSION_CODE, StringUtils.ifIsEmptyToDef(this.f45931c.f48144h, c15798Mg.getAppBuildNumber()));
            builder.appendQueryParameter(CommonUrlParts.OS_VERSION, StringUtils.ifIsEmptyToDef(this.f45931c.f48145i, c15798Mg.getOsVersion()));
            m53685a(builder, CommonUrlParts.OS_API_LEVEL, this.f45931c.f48146j);
            m53685a(builder, CommonUrlParts.ANALYTICS_SDK_BUILD_NUMBER, this.f45931c.f48140d);
            m53685a(builder, CommonUrlParts.ANALYTICS_SDK_BUILD_TYPE, this.f45931c.f48141e);
            m53685a(builder, "app_debuggable", this.f45931c.f48143g);
            builder.appendQueryParameter(CommonUrlParts.LOCALE, StringUtils.ifIsEmptyToDef(this.f45931c.f48147k, c15798Mg.getLocale()));
            builder.appendQueryParameter(CommonUrlParts.ROOT_STATUS, StringUtils.ifIsEmptyToDef(this.f45931c.f48148l, c15798Mg.getDeviceRootStatus()));
            builder.appendQueryParameter(CommonUrlParts.APP_FRAMEWORK, StringUtils.ifIsEmptyToDef(this.f45931c.f48149m, c15798Mg.getAppFramework()));
            m53685a(builder, "attribution_id", this.f45931c.f48150n);
        }
        builder.appendQueryParameter("api_key_128", c15798Mg.f46531n);
        builder.appendQueryParameter(CommonUrlParts.APP_ID, c15798Mg.getPackageName());
        builder.appendQueryParameter(CommonUrlParts.APP_PLATFORM, c15798Mg.getAppPlatform());
        builder.appendQueryParameter("model", c15798Mg.getModel());
        builder.appendQueryParameter(CommonUrlParts.MANUFACTURER, c15798Mg.getManufacturer());
        builder.appendQueryParameter(CommonUrlParts.SCREEN_WIDTH, String.valueOf(c15798Mg.getScreenWidth()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_HEIGHT, String.valueOf(c15798Mg.getScreenHeight()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_DPI, String.valueOf(c15798Mg.getScreenDpi()));
        builder.appendQueryParameter(CommonUrlParts.SCALE_FACTOR, String.valueOf(c15798Mg.getScaleFactor()));
        builder.appendQueryParameter(CommonUrlParts.DEVICE_TYPE, c15798Mg.getDeviceType());
        m53685a(builder, "clids_set", (String) WrapUtils.getOrDefault(c15798Mg.f46534q, ""));
        builder.appendQueryParameter(CommonUrlParts.APP_SET_ID, c15798Mg.getAppSetId());
        builder.appendQueryParameter(CommonUrlParts.APP_SET_ID_SCOPE, c15798Mg.getAppSetIdScope());
        this.f45929a.appendParams(builder, c15798Mg.getAdvertisingIdsHolder());
        builder.appendQueryParameter(CommonUrlParts.REQUEST_ID, String.valueOf(this.f45932d));
    }

    /* renamed from: a */
    public static void m53685a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }
}
