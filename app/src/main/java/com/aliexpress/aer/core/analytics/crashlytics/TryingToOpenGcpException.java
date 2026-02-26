package com.aliexpress.aer.core.analytics.crashlytics;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/crashlytics/TryingToOpenGcpException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "type", "", DictionaryKeys.V2_PAGENAME, "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class TryingToOpenGcpException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TryingToOpenGcpException(@NotNull String type, @NotNull String pageName, @NotNull String url) {
        super("type: " + type + "; pageName: " + pageName + "; url: " + url);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(url, "url");
    }
}
