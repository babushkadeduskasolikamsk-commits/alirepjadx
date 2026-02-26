package com.yandex.pay.core.network.models.sdkconfig;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22159q2;
import ua0.C22108g1;
import ua0.C22109g2;
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bL\b\u0087\b\u0018\u0000 o2\u00020\u0001:\u0002%oBã\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010.\u0012\u0004\b1\u00102\u001a\u0004\b/\u00100R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b6\u00102\u001a\u0004\b5\u0010(R\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00104\u0012\u0004\b9\u00102\u001a\u0004\b8\u0010(R\"\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u00104\u0012\u0004\b<\u00102\u001a\u0004\b;\u0010(R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010>\u0012\u0004\bA\u00102\u001a\u0004\b?\u0010@R\"\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010>\u0012\u0004\bD\u00102\u001a\u0004\bC\u0010@R\"\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bE\u0010>\u0012\u0004\bG\u00102\u001a\u0004\bF\u0010@R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u00104\u0012\u0004\bJ\u00102\u001a\u0004\bI\u0010(R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u00104\u0012\u0004\bM\u00102\u001a\u0004\bL\u0010(R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010.\u0012\u0004\bP\u00102\u001a\u0004\bO\u00100R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u0010.\u0012\u0004\bS\u00102\u001a\u0004\bR\u00100R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010.\u0012\u0004\bV\u00102\u001a\u0004\bU\u00100R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bW\u0010.\u0012\u0004\bY\u00102\u001a\u0004\bX\u00100R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bZ\u0010.\u0012\u0004\b\\\u00102\u001a\u0004\b[\u00100R\"\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b]\u0010>\u0012\u0004\b_\u00102\u001a\u0004\b^\u0010@R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b`\u0010.\u0012\u0004\bb\u00102\u001a\u0004\ba\u00100R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bc\u0010.\u0012\u0004\be\u00102\u001a\u0004\bd\u00100R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bf\u0010.\u0012\u0004\bh\u00102\u001a\u0004\bg\u00100R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bi\u0010.\u0012\u0004\bk\u00102\u001a\u0004\bj\u00100R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bl\u0010.\u0012\u0004\bn\u00102\u001a\u0004\bm\u00100¨\u0006p"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/sdkconfig/InternalConfigDto;", "", "", "seen0", "", "forceWebViewPayment", "", "webViewUserAgent", "webViewClientId", "webViewContractVersion", "", "bannerTrialPeriod", "bannerPlusPrice", "bannerBonusPoints", "bannerWithoutCardCashback", "bannerOtherCashback", "featureFlexCartAvailable", "featureFlexCashbackAvailable", "featureFlexPaymentFormAvailable", "featureFlexPaymentFormV2Available", "featureFlexCardBindingAvailable", "featureBankSdkInitializationTimeoutS", "featureBankPaymentTokensEnabled", "featureTrialAndToggle", "featureUserDiscountSplit", "featureCashbackV2Enabled", "featureBillingContactsEnabled", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/sdkconfig/InternalConfigDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getForceWebViewPayment", "()Ljava/lang/Boolean;", "getForceWebViewPayment$annotations", "()V", "b", "Ljava/lang/String;", "getWebViewUserAgent", "getWebViewUserAgent$annotations", "c", "getWebViewClientId", "getWebViewClientId$annotations", "d", "getWebViewContractVersion", "getWebViewContractVersion$annotations", "e", "Ljava/lang/Long;", "getBannerTrialPeriod", "()Ljava/lang/Long;", "getBannerTrialPeriod$annotations", "f", "getBannerPlusPrice", "getBannerPlusPrice$annotations", "g", "getBannerBonusPoints", "getBannerBonusPoints$annotations", "h", "getBannerWithoutCardCashback", "getBannerWithoutCardCashback$annotations", "i", "getBannerOtherCashback", "getBannerOtherCashback$annotations", "j", "getFeatureFlexCartAvailable", "getFeatureFlexCartAvailable$annotations", "k", "getFeatureFlexCashbackAvailable", "getFeatureFlexCashbackAvailable$annotations", "l", "getFeatureFlexPaymentFormAvailable", "getFeatureFlexPaymentFormAvailable$annotations", "m", "getFeatureFlexPaymentFormV2Available", "getFeatureFlexPaymentFormV2Available$annotations", "n", "getFeatureFlexCardBindingAvailable", "getFeatureFlexCardBindingAvailable$annotations", "o", "getFeatureBankSdkInitializationTimeoutS", "getFeatureBankSdkInitializationTimeoutS$annotations", "p", "getFeatureBankPaymentTokensEnabled", "getFeatureBankPaymentTokensEnabled$annotations", "q", "getFeatureTrialAndToggle", "getFeatureTrialAndToggle$annotations", "r", "getFeatureUserDiscountSplit", "getFeatureUserDiscountSplit$annotations", "s", "getFeatureCashbackV2Enabled", "getFeatureCashbackV2Enabled$annotations", "t", "getFeatureBillingContactsEnabled", "getFeatureBillingContactsEnabled$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class InternalConfigDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Boolean forceWebViewPayment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String webViewUserAgent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String webViewClientId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String webViewContractVersion;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Long bannerTrialPeriod;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Long bannerPlusPrice;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Long bannerBonusPoints;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String bannerWithoutCardCashback;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String bannerOtherCashback;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean featureFlexCartAvailable;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean featureFlexCashbackAvailable;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean featureFlexPaymentFormAvailable;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Boolean featureFlexPaymentFormV2Available;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Boolean featureFlexCardBindingAvailable;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final Long featureBankSdkInitializationTimeoutS;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final Boolean featureBankPaymentTokensEnabled;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final Boolean featureTrialAndToggle;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final Boolean featureUserDiscountSplit;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final Boolean featureCashbackV2Enabled;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final Boolean featureBillingContactsEnabled;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/sdkconfig/InternalConfigDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/sdkconfig/InternalConfigDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13661a.f40711a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.sdkconfig.InternalConfigDto$a */
    public /* synthetic */ class C13661a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13661a f40711a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13661a c13661a = new C13661a();
            f40711a = c13661a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.sdkconfig.InternalConfigDto", c13661a, 20);
            c22109g2.m70506o("force_webview_payment", true);
            c22109g2.m70506o("webview_user_agent", true);
            c22109g2.m70506o("webview_client_id", true);
            c22109g2.m70506o("webview_contract_version", true);
            c22109g2.m70506o("banner_trial_period", true);
            c22109g2.m70506o("banner_plus_price", true);
            c22109g2.m70506o("banner_bonus_points", true);
            c22109g2.m70506o("banner_without_card_cashback", true);
            c22109g2.m70506o("banner_other_cashback", true);
            c22109g2.m70506o("feature_flex_cart_available", true);
            c22109g2.m70506o("feature_flex_cashback_available", true);
            c22109g2.m70506o("feature_flex_payment_form_available", true);
            c22109g2.m70506o("feature_flex_payment_form_v2_available", true);
            c22109g2.m70506o("feature_flex_card_binding_available", true);
            c22109g2.m70506o("feature_bank_sdk_initialization_timeout_s", true);
            c22109g2.m70506o("user_bank_payment_tokens_enabled", true);
            c22109g2.m70506o("feature_trial_and_toggle", true);
            c22109g2.m70506o("feature_user_discount_split", true);
            c22109g2.m70506o("feature_cashback_v2_enabled", true);
            c22109g2.m70506o("feature_billing_contacts_enabled", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InternalConfigDto deserialize(InterfaceC21831e decoder) {
            Boolean bool;
            Boolean bool2;
            Long l11;
            Boolean bool3;
            Boolean bool4;
            Boolean bool5;
            Boolean bool6;
            Long l12;
            Boolean bool7;
            Boolean bool8;
            Boolean bool9;
            String str;
            String str2;
            String str3;
            String str4;
            Long l13;
            Long l14;
            String str5;
            int i11;
            Boolean bool10;
            Boolean bool11;
            String str6;
            int i12;
            Boolean bool12;
            Boolean bool13;
            String str7;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Boolean bool14 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                C22116i c22116i = C22116i.f65724a;
                Boolean bool15 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, c22116i, null);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
                String str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                String str10 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22180v2, null);
                C22108g1 c22108g1 = C22108g1.f65701a;
                Long l15 = (Long) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, c22108g1, null);
                Long l16 = (Long) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, c22108g1, null);
                Long l17 = (Long) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, c22108g1, null);
                String str11 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, c22180v2, null);
                String str12 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, c22180v2, null);
                Boolean bool16 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, c22116i, null);
                Boolean bool17 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 10, c22116i, null);
                Boolean bool18 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 11, c22116i, null);
                Boolean bool19 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 12, c22116i, null);
                Boolean bool20 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 13, c22116i, null);
                Long l18 = (Long) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 14, c22108g1, null);
                bool = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 15, c22116i, null);
                Boolean bool21 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 16, c22116i, null);
                Boolean bool22 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 17, c22116i, null);
                Boolean bool23 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 18, c22116i, null);
                bool11 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 19, c22116i, null);
                l13 = l15;
                str = str12;
                str3 = str9;
                str2 = str8;
                bool2 = bool15;
                bool9 = bool16;
                bool8 = bool17;
                str5 = str11;
                l11 = l17;
                l14 = l16;
                bool3 = bool23;
                bool4 = bool22;
                bool5 = bool21;
                l12 = l18;
                bool6 = bool20;
                bool7 = bool19;
                bool10 = bool18;
                str4 = str10;
                i11 = 1048575;
            } else {
                Boolean bool24 = null;
                String str13 = null;
                Boolean bool25 = null;
                Boolean bool26 = null;
                Boolean bool27 = null;
                Boolean bool28 = null;
                Long l19 = null;
                bool = null;
                Boolean bool29 = null;
                Boolean bool30 = null;
                Boolean bool31 = null;
                String str14 = null;
                Boolean bool32 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                Long l21 = null;
                Long l22 = null;
                Long l23 = null;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    String str18 = str13;
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            str13 = str18;
                            i13 = i13;
                            bool25 = bool25;
                            bool24 = bool24;
                            z11 = false;
                        case 0:
                            bool12 = bool24;
                            bool13 = bool25;
                            str7 = str18;
                            bool32 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22116i.f65724a, bool32);
                            i13 |= 1;
                            str15 = str15;
                            str13 = str7;
                            bool25 = bool13;
                            bool24 = bool12;
                        case 1:
                            bool12 = bool24;
                            bool13 = bool25;
                            str7 = str18;
                            str15 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str15);
                            i13 |= 2;
                            str16 = str16;
                            str13 = str7;
                            bool25 = bool13;
                            bool24 = bool12;
                        case 2:
                            bool12 = bool24;
                            bool13 = bool25;
                            str7 = str18;
                            str16 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str16);
                            i13 |= 4;
                            str17 = str17;
                            str13 = str7;
                            bool25 = bool13;
                            bool24 = bool12;
                        case 3:
                            bool12 = bool24;
                            bool13 = bool25;
                            str7 = str18;
                            str17 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, str17);
                            i13 |= 8;
                            l21 = l21;
                            str13 = str7;
                            bool25 = bool13;
                            bool24 = bool12;
                        case 4:
                            bool12 = bool24;
                            bool13 = bool25;
                            str7 = str18;
                            l21 = (Long) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22108g1.f65701a, l21);
                            i13 |= 16;
                            l22 = l22;
                            str13 = str7;
                            bool25 = bool13;
                            bool24 = bool12;
                        case 5:
                            bool12 = bool24;
                            bool13 = bool25;
                            str7 = str18;
                            l22 = (Long) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22108g1.f65701a, l22);
                            i13 |= 32;
                            str13 = str7;
                            bool25 = bool13;
                            bool24 = bool12;
                        case 6:
                            bool12 = bool24;
                            l23 = (Long) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, C22108g1.f65701a, l23);
                            i13 |= 64;
                            bool25 = bool25;
                            str13 = str18;
                            bool24 = bool12;
                        case 7:
                            bool12 = bool24;
                            bool13 = bool25;
                            str13 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, C22180v2.f65818a, str18);
                            i13 |= 128;
                            bool25 = bool13;
                            bool24 = bool12;
                        case 8:
                            str14 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, C22180v2.f65818a, str14);
                            i13 |= 256;
                            bool24 = bool24;
                            str13 = str18;
                        case 9:
                            str6 = str14;
                            bool31 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, C22116i.f65724a, bool31);
                            i13 |= 512;
                            str13 = str18;
                            str14 = str6;
                        case 10:
                            str6 = str14;
                            bool30 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 10, C22116i.f65724a, bool30);
                            i13 |= 1024;
                            str13 = str18;
                            str14 = str6;
                        case 11:
                            str6 = str14;
                            bool25 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 11, C22116i.f65724a, bool25);
                            i13 |= 2048;
                            str13 = str18;
                            str14 = str6;
                        case 12:
                            str6 = str14;
                            bool29 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 12, C22116i.f65724a, bool29);
                            i13 |= 4096;
                            str13 = str18;
                            str14 = str6;
                        case 13:
                            str6 = str14;
                            bool14 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 13, C22116i.f65724a, bool14);
                            i13 |= 8192;
                            str13 = str18;
                            str14 = str6;
                        case 14:
                            str6 = str14;
                            l19 = (Long) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 14, C22108g1.f65701a, l19);
                            i13 |= 16384;
                            str13 = str18;
                            str14 = str6;
                        case 15:
                            str6 = str14;
                            bool = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 15, C22116i.f65724a, bool);
                            i12 = 32768;
                            i13 |= i12;
                            str13 = str18;
                            str14 = str6;
                        case 16:
                            str6 = str14;
                            bool28 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 16, C22116i.f65724a, bool28);
                            i12 = 65536;
                            i13 |= i12;
                            str13 = str18;
                            str14 = str6;
                        case 17:
                            str6 = str14;
                            bool27 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 17, C22116i.f65724a, bool27);
                            i12 = 131072;
                            i13 |= i12;
                            str13 = str18;
                            str14 = str6;
                        case 18:
                            str6 = str14;
                            bool26 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 18, C22116i.f65724a, bool26);
                            i12 = 262144;
                            i13 |= i12;
                            str13 = str18;
                            str14 = str6;
                        case 19:
                            str6 = str14;
                            bool24 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 19, C22116i.f65724a, bool24);
                            i12 = 524288;
                            i13 |= i12;
                            str13 = str18;
                            str14 = str6;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                bool2 = bool32;
                l11 = l23;
                bool3 = bool26;
                bool4 = bool27;
                bool5 = bool28;
                bool6 = bool14;
                l12 = l19;
                bool7 = bool29;
                bool8 = bool30;
                bool9 = bool31;
                str = str14;
                str2 = str15;
                str3 = str16;
                str4 = str17;
                l13 = l21;
                l14 = l22;
                str5 = str13;
                i11 = i13;
                bool10 = bool25;
                bool11 = bool24;
            }
            Boolean bool33 = bool;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new InternalConfigDto(i11, bool2, str2, str3, str4, l13, l14, l11, str5, str, bool9, bool8, bool10, bool7, bool6, l12, bool33, bool5, bool4, bool3, bool11, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, InternalConfigDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            InternalConfigDto.m48574a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22116i c22116i = C22116i.f65724a;
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(c22116i);
            C22180v2 c22180v2 = C22180v2.f65818a;
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(c22180v2);
            InterfaceC20417b interfaceC20417bM66310u3 = AbstractC20722a.m66310u(c22180v2);
            InterfaceC20417b interfaceC20417bM66310u4 = AbstractC20722a.m66310u(c22180v2);
            C22108g1 c22108g1 = C22108g1.f65701a;
            return new InterfaceC20417b[]{interfaceC20417bM66310u, interfaceC20417bM66310u2, interfaceC20417bM66310u3, interfaceC20417bM66310u4, AbstractC20722a.m66310u(c22108g1), AbstractC20722a.m66310u(c22108g1), AbstractC20722a.m66310u(c22108g1), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22108g1), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i), AbstractC20722a.m66310u(c22116i)};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ InternalConfigDto(int i11, Boolean bool, String str, String str2, String str3, Long l11, Long l12, Long l13, String str4, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Long l14, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.forceWebViewPayment = null;
        } else {
            this.forceWebViewPayment = bool;
        }
        if ((i11 & 2) == 0) {
            this.webViewUserAgent = null;
        } else {
            this.webViewUserAgent = str;
        }
        if ((i11 & 4) == 0) {
            this.webViewClientId = null;
        } else {
            this.webViewClientId = str2;
        }
        if ((i11 & 8) == 0) {
            this.webViewContractVersion = null;
        } else {
            this.webViewContractVersion = str3;
        }
        if ((i11 & 16) == 0) {
            this.bannerTrialPeriod = null;
        } else {
            this.bannerTrialPeriod = l11;
        }
        if ((i11 & 32) == 0) {
            this.bannerPlusPrice = null;
        } else {
            this.bannerPlusPrice = l12;
        }
        if ((i11 & 64) == 0) {
            this.bannerBonusPoints = null;
        } else {
            this.bannerBonusPoints = l13;
        }
        if ((i11 & 128) == 0) {
            this.bannerWithoutCardCashback = null;
        } else {
            this.bannerWithoutCardCashback = str4;
        }
        if ((i11 & 256) == 0) {
            this.bannerOtherCashback = null;
        } else {
            this.bannerOtherCashback = str5;
        }
        if ((i11 & 512) == 0) {
            this.featureFlexCartAvailable = null;
        } else {
            this.featureFlexCartAvailable = bool2;
        }
        if ((i11 & 1024) == 0) {
            this.featureFlexCashbackAvailable = null;
        } else {
            this.featureFlexCashbackAvailable = bool3;
        }
        if ((i11 & 2048) == 0) {
            this.featureFlexPaymentFormAvailable = null;
        } else {
            this.featureFlexPaymentFormAvailable = bool4;
        }
        if ((i11 & 4096) == 0) {
            this.featureFlexPaymentFormV2Available = null;
        } else {
            this.featureFlexPaymentFormV2Available = bool5;
        }
        if ((i11 & 8192) == 0) {
            this.featureFlexCardBindingAvailable = null;
        } else {
            this.featureFlexCardBindingAvailable = bool6;
        }
        if ((i11 & 16384) == 0) {
            this.featureBankSdkInitializationTimeoutS = null;
        } else {
            this.featureBankSdkInitializationTimeoutS = l14;
        }
        if ((32768 & i11) == 0) {
            this.featureBankPaymentTokensEnabled = null;
        } else {
            this.featureBankPaymentTokensEnabled = bool7;
        }
        if ((65536 & i11) == 0) {
            this.featureTrialAndToggle = null;
        } else {
            this.featureTrialAndToggle = bool8;
        }
        if ((131072 & i11) == 0) {
            this.featureUserDiscountSplit = null;
        } else {
            this.featureUserDiscountSplit = bool9;
        }
        if ((262144 & i11) == 0) {
            this.featureCashbackV2Enabled = null;
        } else {
            this.featureCashbackV2Enabled = bool10;
        }
        if ((i11 & 524288) == 0) {
            this.featureBillingContactsEnabled = null;
        } else {
            this.featureBillingContactsEnabled = bool11;
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48574a(InternalConfigDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.forceWebViewPayment != null) {
            output.mo60156D(serialDesc, 0, C22116i.f65724a, self.forceWebViewPayment);
        }
        if (output.mo60133u(serialDesc, 1) || self.webViewUserAgent != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.webViewUserAgent);
        }
        if (output.mo60133u(serialDesc, 2) || self.webViewClientId != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.webViewClientId);
        }
        if (output.mo60133u(serialDesc, 3) || self.webViewContractVersion != null) {
            output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.webViewContractVersion);
        }
        if (output.mo60133u(serialDesc, 4) || self.bannerTrialPeriod != null) {
            output.mo60156D(serialDesc, 4, C22108g1.f65701a, self.bannerTrialPeriod);
        }
        if (output.mo60133u(serialDesc, 5) || self.bannerPlusPrice != null) {
            output.mo60156D(serialDesc, 5, C22108g1.f65701a, self.bannerPlusPrice);
        }
        if (output.mo60133u(serialDesc, 6) || self.bannerBonusPoints != null) {
            output.mo60156D(serialDesc, 6, C22108g1.f65701a, self.bannerBonusPoints);
        }
        if (output.mo60133u(serialDesc, 7) || self.bannerWithoutCardCashback != null) {
            output.mo60156D(serialDesc, 7, C22180v2.f65818a, self.bannerWithoutCardCashback);
        }
        if (output.mo60133u(serialDesc, 8) || self.bannerOtherCashback != null) {
            output.mo60156D(serialDesc, 8, C22180v2.f65818a, self.bannerOtherCashback);
        }
        if (output.mo60133u(serialDesc, 9) || self.featureFlexCartAvailable != null) {
            output.mo60156D(serialDesc, 9, C22116i.f65724a, self.featureFlexCartAvailable);
        }
        if (output.mo60133u(serialDesc, 10) || self.featureFlexCashbackAvailable != null) {
            output.mo60156D(serialDesc, 10, C22116i.f65724a, self.featureFlexCashbackAvailable);
        }
        if (output.mo60133u(serialDesc, 11) || self.featureFlexPaymentFormAvailable != null) {
            output.mo60156D(serialDesc, 11, C22116i.f65724a, self.featureFlexPaymentFormAvailable);
        }
        if (output.mo60133u(serialDesc, 12) || self.featureFlexPaymentFormV2Available != null) {
            output.mo60156D(serialDesc, 12, C22116i.f65724a, self.featureFlexPaymentFormV2Available);
        }
        if (output.mo60133u(serialDesc, 13) || self.featureFlexCardBindingAvailable != null) {
            output.mo60156D(serialDesc, 13, C22116i.f65724a, self.featureFlexCardBindingAvailable);
        }
        if (output.mo60133u(serialDesc, 14) || self.featureBankSdkInitializationTimeoutS != null) {
            output.mo60156D(serialDesc, 14, C22108g1.f65701a, self.featureBankSdkInitializationTimeoutS);
        }
        if (output.mo60133u(serialDesc, 15) || self.featureBankPaymentTokensEnabled != null) {
            output.mo60156D(serialDesc, 15, C22116i.f65724a, self.featureBankPaymentTokensEnabled);
        }
        if (output.mo60133u(serialDesc, 16) || self.featureTrialAndToggle != null) {
            output.mo60156D(serialDesc, 16, C22116i.f65724a, self.featureTrialAndToggle);
        }
        if (output.mo60133u(serialDesc, 17) || self.featureUserDiscountSplit != null) {
            output.mo60156D(serialDesc, 17, C22116i.f65724a, self.featureUserDiscountSplit);
        }
        if (output.mo60133u(serialDesc, 18) || self.featureCashbackV2Enabled != null) {
            output.mo60156D(serialDesc, 18, C22116i.f65724a, self.featureCashbackV2Enabled);
        }
        if (!output.mo60133u(serialDesc, 19) && self.featureBillingContactsEnabled == null) {
            return;
        }
        output.mo60156D(serialDesc, 19, C22116i.f65724a, self.featureBillingContactsEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InternalConfigDto)) {
            return false;
        }
        InternalConfigDto internalConfigDto = (InternalConfigDto) other;
        return Intrinsics.areEqual(this.forceWebViewPayment, internalConfigDto.forceWebViewPayment) && Intrinsics.areEqual(this.webViewUserAgent, internalConfigDto.webViewUserAgent) && Intrinsics.areEqual(this.webViewClientId, internalConfigDto.webViewClientId) && Intrinsics.areEqual(this.webViewContractVersion, internalConfigDto.webViewContractVersion) && Intrinsics.areEqual(this.bannerTrialPeriod, internalConfigDto.bannerTrialPeriod) && Intrinsics.areEqual(this.bannerPlusPrice, internalConfigDto.bannerPlusPrice) && Intrinsics.areEqual(this.bannerBonusPoints, internalConfigDto.bannerBonusPoints) && Intrinsics.areEqual(this.bannerWithoutCardCashback, internalConfigDto.bannerWithoutCardCashback) && Intrinsics.areEqual(this.bannerOtherCashback, internalConfigDto.bannerOtherCashback) && Intrinsics.areEqual(this.featureFlexCartAvailable, internalConfigDto.featureFlexCartAvailable) && Intrinsics.areEqual(this.featureFlexCashbackAvailable, internalConfigDto.featureFlexCashbackAvailable) && Intrinsics.areEqual(this.featureFlexPaymentFormAvailable, internalConfigDto.featureFlexPaymentFormAvailable) && Intrinsics.areEqual(this.featureFlexPaymentFormV2Available, internalConfigDto.featureFlexPaymentFormV2Available) && Intrinsics.areEqual(this.featureFlexCardBindingAvailable, internalConfigDto.featureFlexCardBindingAvailable) && Intrinsics.areEqual(this.featureBankSdkInitializationTimeoutS, internalConfigDto.featureBankSdkInitializationTimeoutS) && Intrinsics.areEqual(this.featureBankPaymentTokensEnabled, internalConfigDto.featureBankPaymentTokensEnabled) && Intrinsics.areEqual(this.featureTrialAndToggle, internalConfigDto.featureTrialAndToggle) && Intrinsics.areEqual(this.featureUserDiscountSplit, internalConfigDto.featureUserDiscountSplit) && Intrinsics.areEqual(this.featureCashbackV2Enabled, internalConfigDto.featureCashbackV2Enabled) && Intrinsics.areEqual(this.featureBillingContactsEnabled, internalConfigDto.featureBillingContactsEnabled);
    }

    public int hashCode() {
        Boolean bool = this.forceWebViewPayment;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.webViewUserAgent;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.webViewClientId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.webViewContractVersion;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l11 = this.bannerTrialPeriod;
        int iHashCode5 = (iHashCode4 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.bannerPlusPrice;
        int iHashCode6 = (iHashCode5 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.bannerBonusPoints;
        int iHashCode7 = (iHashCode6 + (l13 == null ? 0 : l13.hashCode())) * 31;
        String str4 = this.bannerWithoutCardCashback;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bannerOtherCashback;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.featureFlexCartAvailable;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.featureFlexCashbackAvailable;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.featureFlexPaymentFormAvailable;
        int iHashCode12 = (iHashCode11 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.featureFlexPaymentFormV2Available;
        int iHashCode13 = (iHashCode12 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.featureFlexCardBindingAvailable;
        int iHashCode14 = (iHashCode13 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Long l14 = this.featureBankSdkInitializationTimeoutS;
        int iHashCode15 = (iHashCode14 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Boolean bool7 = this.featureBankPaymentTokensEnabled;
        int iHashCode16 = (iHashCode15 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.featureTrialAndToggle;
        int iHashCode17 = (iHashCode16 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.featureUserDiscountSplit;
        int iHashCode18 = (iHashCode17 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.featureCashbackV2Enabled;
        int iHashCode19 = (iHashCode18 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.featureBillingContactsEnabled;
        return iHashCode19 + (bool11 != null ? bool11.hashCode() : 0);
    }

    public String toString() {
        return "InternalConfigDto(forceWebViewPayment=" + this.forceWebViewPayment + ", webViewUserAgent=" + this.webViewUserAgent + ", webViewClientId=" + this.webViewClientId + ", webViewContractVersion=" + this.webViewContractVersion + ", bannerTrialPeriod=" + this.bannerTrialPeriod + ", bannerPlusPrice=" + this.bannerPlusPrice + ", bannerBonusPoints=" + this.bannerBonusPoints + ", bannerWithoutCardCashback=" + this.bannerWithoutCardCashback + ", bannerOtherCashback=" + this.bannerOtherCashback + ", featureFlexCartAvailable=" + this.featureFlexCartAvailable + ", featureFlexCashbackAvailable=" + this.featureFlexCashbackAvailable + ", featureFlexPaymentFormAvailable=" + this.featureFlexPaymentFormAvailable + ", featureFlexPaymentFormV2Available=" + this.featureFlexPaymentFormV2Available + ", featureFlexCardBindingAvailable=" + this.featureFlexCardBindingAvailable + ", featureBankSdkInitializationTimeoutS=" + this.featureBankSdkInitializationTimeoutS + ", featureBankPaymentTokensEnabled=" + this.featureBankPaymentTokensEnabled + ", featureTrialAndToggle=" + this.featureTrialAndToggle + ", featureUserDiscountSplit=" + this.featureUserDiscountSplit + ", featureCashbackV2Enabled=" + this.featureCashbackV2Enabled + ", featureBillingContactsEnabled=" + this.featureBillingContactsEnabled + ")";
    }
}
