package com.yandex.pay.internal.strategy.chrome.presentation;

import android.net.Uri;
import com.yandex.pay.InterfaceC13752i;
import com.yandex.pay.Metadata;
import com.yandex.pay.PaymentData;
import com.yandex.pay.YPayApiEnvironment;
import com.yandex.pay.core.network.models.environment.Environment;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.i */
/* loaded from: classes4.dex */
public final class C13771i {

    /* renamed from: a */
    public static final C13771i f41056a = new C13771i();

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41057a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f41058b;

        static {
            int[] iArr = new int[Environment.values().length];
            try {
                iArr[Environment.PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Environment.DEV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Environment.SANDBOX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41057a = iArr;
            int[] iArr2 = new int[YPayApiEnvironment.values().length];
            try {
                iArr2[YPayApiEnvironment.PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[YPayApiEnvironment.SANDBOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f41058b = iArr2;
        }
    }

    /* renamed from: a */
    public final String m48979a(String paymentUrl, InterfaceC13752i paymentSession) {
        Intrinsics.checkNotNullParameter(paymentUrl, "paymentUrl");
        Intrinsics.checkNotNullParameter(paymentSession, "paymentSession");
        Uri.Builder builderBuildUpon = Uri.parse(m48981c("https://am.%s/open-payment", paymentSession.mo48903a().m48989a())).buildUpon();
        builderBuildUpon.appendQueryParameter("pay_url", paymentUrl);
        builderBuildUpon.appendQueryParameter("pay_session_id", paymentSession.mo48903a().m48991c());
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "run(...)");
        return string;
    }

    /* renamed from: b */
    public final String m48980b(String clientId, PaymentData.PaymentUrlFlowData paymentData, InterfaceC13752i paymentSession) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(paymentSession, "paymentSession");
        Uri.Builder builderBuildUpon = Uri.parse(m48981c("https://mobsdk.%s/payment", paymentSession.mo48903a().m48989a())).buildUpon();
        builderBuildUpon.appendQueryParameter("link", paymentData.getPaymentUrl());
        builderBuildUpon.appendQueryParameter("sessionId", paymentSession.mo48903a().m48991c());
        builderBuildUpon.appendQueryParameter("clientId", clientId);
        builderBuildUpon.appendQueryParameter("merchantId", paymentSession.mo48903a().m48990b().m47970a());
        builderBuildUpon.appendQueryParameter("contractVersion", "1.0.0");
        Metadata metadata = paymentData.getMetadata();
        builderBuildUpon.appendQueryParameter("metadata", metadata != null ? metadata.getValue() : null);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "run(...)");
        return string;
    }

    /* renamed from: c */
    public final String m48981c(String str, YPayApiEnvironment yPayApiEnvironment) {
        String str2;
        int i11 = a.f41058b[yPayApiEnvironment.ordinal()];
        if (i11 == 1) {
            str2 = "applink.pay.yandex.ru";
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "applink.sandbox.pay.yandex.ru";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format(str, Arrays.copyOf(new Object[]{str2}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    /* renamed from: d */
    public final YPayApiEnvironment m48982d(Environment environment) {
        int i11 = a.f41057a[environment.ordinal()];
        if (i11 == 1) {
            return YPayApiEnvironment.PROD;
        }
        if (i11 == 2 || i11 == 3) {
            return YPayApiEnvironment.SANDBOX;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: e */
    public final boolean m48983e(String applink, Environment environment) {
        Intrinsics.checkNotNullParameter(applink, "applink");
        Intrinsics.checkNotNullParameter(environment, "environment");
        String strM48981c = m48981c("https://am.%s/open-payment", m48982d(environment));
        Uri uri = Uri.parse(applink);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        String path = uri.getPath();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(scheme);
        sb2.append("://");
        sb2.append(host);
        sb2.append(path);
        return (!Intrinsics.areEqual(sb2.toString(), strM48981c) || uri.getQueryParameter("pay_url") == null || uri.getQueryParameter("pay_session_id") == null) ? false : true;
    }

    /* renamed from: f */
    public final boolean m48984f(String applink, Environment environment) {
        Intrinsics.checkNotNullParameter(applink, "applink");
        Intrinsics.checkNotNullParameter(environment, "environment");
        String strM48981c = m48981c("https://mobsdk.%s/payment", m48982d(environment));
        Uri uri = Uri.parse(applink);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        String path = uri.getPath();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(scheme);
        sb2.append("://");
        sb2.append(host);
        sb2.append(path);
        return (!Intrinsics.areEqual(sb2.toString(), strM48981c) || uri.getQueryParameter("link") == null || uri.getQueryParameter("sessionId") == null || uri.getQueryParameter("clientId") == null || uri.getQueryParameter("merchantId") == null || uri.getQueryParameter("contractVersion") == null) ? false : true;
    }
}
