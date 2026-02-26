package ru.aliexpress.aer.module.aer.pdp.redesign.pojo;

import android.os.Bundle;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.AbstractC4960b;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import dd0.AbstractC14012a;
import dk.C14059a;
import gg.AbstractC14837a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p790yq.AbstractC23254a;
import qa0.InterfaceC20417b;
import ru.aliexpress.aer.module.aer.pdp.redesign.analytics.CategoryViewAnalytics;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22116i;
import ua0.C22180v2;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b/\b\u0087\b\u0018\u0000 X2\u00020\u0001:\u0002XYBÃ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015B»\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u001aJ;\u0010!\u001a\u00020 \"\u0004\b\u0000\u0010\u001b\"\u0004\b\u0001\u0010\u001c*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u0001H\u0002¢\u0006\u0004\b!\u0010\"J'\u0010*\u001a\u00020 2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b(\u0010)J\u001b\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010+¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010/J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010/J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010/J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010/J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010/J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010/J\u0012\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010/J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010/J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010/J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010/J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010/J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010/J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010/J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010/JÎ\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bB\u0010/J\u0010\u0010C\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\bC\u0010DJ\u001a\u0010F\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bF\u0010GR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010H\u001a\u0004\bI\u0010/R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010H\u001a\u0004\bJ\u0010/R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010H\u001a\u0004\bK\u0010/R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010H\u001a\u0004\bL\u0010/R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010H\u001a\u0004\bM\u0010/R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010H\u001a\u0004\bN\u0010/R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010H\u001a\u0004\bO\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010P\u001a\u0004\b\u000b\u00107R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010H\u001a\u0004\bQ\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010H\u001a\u0004\bR\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010H\u001a\u0004\bS\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010H\u001a\u0004\bT\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bU\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010H\u001a\u0004\bV\u0010/R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010H\u001a\u0004\b\u0012\u0010/R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010H\u001a\u0004\bW\u0010/¨\u0006Z"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams;", "", "", "productId", "categoryJson", "originalUrl", "promotionId", "channel", "socialShareParamJson", "compareFields", "", "isTrafficSessionValid", "preselectLogisticsCompany", "preselectLogisticsGroup", "sourceType", "sourceId", "skuId", "allSkuIds", "isLocal", "contentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "K", "V", "", ExperimentGroupDO.COLUMN_KEY, "value", "", "putNotNull", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "write$Self$module_aer_pdp_redesign_release", "(Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams;Lta0/d;Lsa0/f;)V", "write$Self", "", "asMap", "()Ljava/util/Map;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductId", "getCategoryJson", "getOriginalUrl", "getPromotionId", "getChannel", "getSocialShareParamJson", "getCompareFields", "Ljava/lang/Boolean;", "getPreselectLogisticsCompany", "getPreselectLogisticsGroup", "getSourceType", "getSourceId", "getSkuId", "getAllSkuIds", "getContentType", "Companion", "$serializer", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes6.dex */
public final /* data */ class PdpMixerViewModelRequestParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String allSkuIds;

    @Nullable
    private final String categoryJson;

    @Nullable
    private final String channel;

    @Nullable
    private final String compareFields;

    @Nullable
    private final String contentType;

    @Nullable
    private final String isLocal;

    @Nullable
    private final Boolean isTrafficSessionValid;

    @Nullable
    private final String originalUrl;

    @Nullable
    private final String preselectLogisticsCompany;

    @Nullable
    private final String preselectLogisticsGroup;

    @NotNull
    private final String productId;

    @Nullable
    private final String promotionId;

    @Nullable
    private final String skuId;

    @Nullable
    private final String socialShareParamJson;

    @Nullable
    private final String sourceId;

    @Nullable
    private final String sourceType;

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "data", "Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams;", "from", "(Landroid/os/Bundle;)Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/PdpMixerViewModelRequestParams;", "Lqa0/b;", "serializer", "()Lqa0/b;", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PdpMixerViewModelRequestParams from(@Nullable Bundle data) {
            String string;
            String str;
            String strM52029b;
            MixerArgs mixerArgsM20545b;
            JsonObject jsonObject;
            String strM49593a = AbstractC14012a.m49593a(data);
            String strM49710g = C14059a.m49704b().m49710g("outside_original_url", "");
            String string2 = data != null ? data.getString("promotionId") : null;
            String string3 = data != null ? data.getString("channel") : null;
            String strJson = SocialShareParams.INSTANCE.json(data);
            String string4 = data != null ? data.getString("compareFields") : null;
            boolean zM73617a = AbstractC23254a.m73617a();
            String string5 = data != null ? data.getString("preselectLogisticsCompany") : null;
            String string6 = data != null ? data.getString("preselectLogisticsGroup") : null;
            String string7 = data != null ? data.getString("sourceType") : null;
            String string8 = data != null ? data.getString("sourceId") : null;
            if (data == null || (string = data.getString("sku_id")) == null) {
                string = data != null ? data.getString("skuId") : null;
            }
            String string9 = data != null ? data.getString("allSkuIds") : null;
            String strM66770c = CategoryViewAnalytics.m66770c();
            if (data == null || (mixerArgsM20545b = AbstractC4960b.m20545b(data)) == null || (jsonObject = mixerArgsM20545b.get_paramsJsonElement()) == null) {
                str = strM49593a;
                strM52029b = null;
            } else {
                str = strM49593a;
                strM52029b = AbstractC14837a.m52029b(jsonObject, "isLocal");
            }
            return new PdpMixerViewModelRequestParams(str, strM66770c, strM49710g, string2, string3, strJson, string4, Boolean.valueOf(zM73617a), string5, string6, string7, string8, string, string9, strM52029b, data != null ? data.getString("contentType") : null);
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return PdpMixerViewModelRequestParams$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PdpMixerViewModelRequestParams(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, PdpMixerViewModelRequestParams$$serializer.INSTANCE.getDescriptor());
        }
        this.productId = str;
        if ((i11 & 2) == 0) {
            this.categoryJson = null;
        } else {
            this.categoryJson = str2;
        }
        if ((i11 & 4) == 0) {
            this.originalUrl = null;
        } else {
            this.originalUrl = str3;
        }
        if ((i11 & 8) == 0) {
            this.promotionId = null;
        } else {
            this.promotionId = str4;
        }
        if ((i11 & 16) == 0) {
            this.channel = null;
        } else {
            this.channel = str5;
        }
        if ((i11 & 32) == 0) {
            this.socialShareParamJson = null;
        } else {
            this.socialShareParamJson = str6;
        }
        if ((i11 & 64) == 0) {
            this.compareFields = null;
        } else {
            this.compareFields = str7;
        }
        if ((i11 & 128) == 0) {
            this.isTrafficSessionValid = null;
        } else {
            this.isTrafficSessionValid = bool;
        }
        if ((i11 & 256) == 0) {
            this.preselectLogisticsCompany = null;
        } else {
            this.preselectLogisticsCompany = str8;
        }
        if ((i11 & 512) == 0) {
            this.preselectLogisticsGroup = null;
        } else {
            this.preselectLogisticsGroup = str9;
        }
        if ((i11 & 1024) == 0) {
            this.sourceType = null;
        } else {
            this.sourceType = str10;
        }
        if ((i11 & 2048) == 0) {
            this.sourceId = null;
        } else {
            this.sourceId = str11;
        }
        if ((i11 & 4096) == 0) {
            this.skuId = null;
        } else {
            this.skuId = str12;
        }
        if ((i11 & 8192) == 0) {
            this.allSkuIds = null;
        } else {
            this.allSkuIds = str13;
        }
        if ((i11 & 16384) == 0) {
            this.isLocal = null;
        } else {
            this.isLocal = str14;
        }
        if ((i11 & 32768) == 0) {
            this.contentType = null;
        } else {
            this.contentType = str15;
        }
    }

    private final <K, V> void putNotNull(Map<K, V> map, K k11, V v11) {
        if (v11 != null) {
            map.put(k11, v11);
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$module_aer_pdp_redesign_release(PdpMixerViewModelRequestParams self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.productId);
        if (output.mo60133u(serialDesc, 1) || self.categoryJson != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.categoryJson);
        }
        if (output.mo60133u(serialDesc, 2) || self.originalUrl != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.originalUrl);
        }
        if (output.mo60133u(serialDesc, 3) || self.promotionId != null) {
            output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.promotionId);
        }
        if (output.mo60133u(serialDesc, 4) || self.channel != null) {
            output.mo60156D(serialDesc, 4, C22180v2.f65818a, self.channel);
        }
        if (output.mo60133u(serialDesc, 5) || self.socialShareParamJson != null) {
            output.mo60156D(serialDesc, 5, C22180v2.f65818a, self.socialShareParamJson);
        }
        if (output.mo60133u(serialDesc, 6) || self.compareFields != null) {
            output.mo60156D(serialDesc, 6, C22180v2.f65818a, self.compareFields);
        }
        if (output.mo60133u(serialDesc, 7) || self.isTrafficSessionValid != null) {
            output.mo60156D(serialDesc, 7, C22116i.f65724a, self.isTrafficSessionValid);
        }
        if (output.mo60133u(serialDesc, 8) || self.preselectLogisticsCompany != null) {
            output.mo60156D(serialDesc, 8, C22180v2.f65818a, self.preselectLogisticsCompany);
        }
        if (output.mo60133u(serialDesc, 9) || self.preselectLogisticsGroup != null) {
            output.mo60156D(serialDesc, 9, C22180v2.f65818a, self.preselectLogisticsGroup);
        }
        if (output.mo60133u(serialDesc, 10) || self.sourceType != null) {
            output.mo60156D(serialDesc, 10, C22180v2.f65818a, self.sourceType);
        }
        if (output.mo60133u(serialDesc, 11) || self.sourceId != null) {
            output.mo60156D(serialDesc, 11, C22180v2.f65818a, self.sourceId);
        }
        if (output.mo60133u(serialDesc, 12) || self.skuId != null) {
            output.mo60156D(serialDesc, 12, C22180v2.f65818a, self.skuId);
        }
        if (output.mo60133u(serialDesc, 13) || self.allSkuIds != null) {
            output.mo60156D(serialDesc, 13, C22180v2.f65818a, self.allSkuIds);
        }
        if (output.mo60133u(serialDesc, 14) || self.isLocal != null) {
            output.mo60156D(serialDesc, 14, C22180v2.f65818a, self.isLocal);
        }
        if (!output.mo60133u(serialDesc, 15) && self.contentType == null) {
            return;
        }
        output.mo60156D(serialDesc, 15, C22180v2.f65818a, self.contentType);
    }

    @NotNull
    public final Map<String, Object> asMap() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        putNotNull(mapCreateMapBuilder, "productId", this.productId);
        putNotNull(mapCreateMapBuilder, "originalUrl", this.originalUrl);
        putNotNull(mapCreateMapBuilder, "promotionId", this.promotionId);
        putNotNull(mapCreateMapBuilder, "channel", this.channel);
        putNotNull(mapCreateMapBuilder, "socialShareParamJson", this.socialShareParamJson);
        putNotNull(mapCreateMapBuilder, "compareFields", this.compareFields);
        putNotNull(mapCreateMapBuilder, "isTrafficSessionValid", this.isTrafficSessionValid);
        putNotNull(mapCreateMapBuilder, "preselectLogisticsCompany", this.preselectLogisticsCompany);
        putNotNull(mapCreateMapBuilder, "preselectLogisticsGroup", this.preselectLogisticsGroup);
        putNotNull(mapCreateMapBuilder, "sourceType", this.sourceType);
        putNotNull(mapCreateMapBuilder, "sourceId", this.sourceId);
        putNotNull(mapCreateMapBuilder, "skuId", this.skuId);
        putNotNull(mapCreateMapBuilder, "allSkuIds", this.allSkuIds);
        putNotNull(mapCreateMapBuilder, "categoryJson", this.categoryJson);
        putNotNull(mapCreateMapBuilder, "isLocal", this.isLocal);
        putNotNull(mapCreateMapBuilder, "contentType", this.contentType);
        return MapsKt.build(mapCreateMapBuilder);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getPreselectLogisticsGroup() {
        return this.preselectLogisticsGroup;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getSourceType() {
        return this.sourceType;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getSkuId() {
        return this.skuId;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getAllSkuIds() {
        return this.allSkuIds;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getIsLocal() {
        return this.isLocal;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getCategoryJson() {
        return this.categoryJson;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getOriginalUrl() {
        return this.originalUrl;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getPromotionId() {
        return this.promotionId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getSocialShareParamJson() {
        return this.socialShareParamJson;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getCompareFields() {
        return this.compareFields;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Boolean getIsTrafficSessionValid() {
        return this.isTrafficSessionValid;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getPreselectLogisticsCompany() {
        return this.preselectLogisticsCompany;
    }

    @NotNull
    public final PdpMixerViewModelRequestParams copy(@NotNull String productId, @Nullable String categoryJson, @Nullable String originalUrl, @Nullable String promotionId, @Nullable String channel, @Nullable String socialShareParamJson, @Nullable String compareFields, @Nullable Boolean isTrafficSessionValid, @Nullable String preselectLogisticsCompany, @Nullable String preselectLogisticsGroup, @Nullable String sourceType, @Nullable String sourceId, @Nullable String skuId, @Nullable String allSkuIds, @Nullable String isLocal, @Nullable String contentType) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        return new PdpMixerViewModelRequestParams(productId, categoryJson, originalUrl, promotionId, channel, socialShareParamJson, compareFields, isTrafficSessionValid, preselectLogisticsCompany, preselectLogisticsGroup, sourceType, sourceId, skuId, allSkuIds, isLocal, contentType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdpMixerViewModelRequestParams)) {
            return false;
        }
        PdpMixerViewModelRequestParams pdpMixerViewModelRequestParams = (PdpMixerViewModelRequestParams) other;
        return Intrinsics.areEqual(this.productId, pdpMixerViewModelRequestParams.productId) && Intrinsics.areEqual(this.categoryJson, pdpMixerViewModelRequestParams.categoryJson) && Intrinsics.areEqual(this.originalUrl, pdpMixerViewModelRequestParams.originalUrl) && Intrinsics.areEqual(this.promotionId, pdpMixerViewModelRequestParams.promotionId) && Intrinsics.areEqual(this.channel, pdpMixerViewModelRequestParams.channel) && Intrinsics.areEqual(this.socialShareParamJson, pdpMixerViewModelRequestParams.socialShareParamJson) && Intrinsics.areEqual(this.compareFields, pdpMixerViewModelRequestParams.compareFields) && Intrinsics.areEqual(this.isTrafficSessionValid, pdpMixerViewModelRequestParams.isTrafficSessionValid) && Intrinsics.areEqual(this.preselectLogisticsCompany, pdpMixerViewModelRequestParams.preselectLogisticsCompany) && Intrinsics.areEqual(this.preselectLogisticsGroup, pdpMixerViewModelRequestParams.preselectLogisticsGroup) && Intrinsics.areEqual(this.sourceType, pdpMixerViewModelRequestParams.sourceType) && Intrinsics.areEqual(this.sourceId, pdpMixerViewModelRequestParams.sourceId) && Intrinsics.areEqual(this.skuId, pdpMixerViewModelRequestParams.skuId) && Intrinsics.areEqual(this.allSkuIds, pdpMixerViewModelRequestParams.allSkuIds) && Intrinsics.areEqual(this.isLocal, pdpMixerViewModelRequestParams.isLocal) && Intrinsics.areEqual(this.contentType, pdpMixerViewModelRequestParams.contentType);
    }

    @Nullable
    public final String getAllSkuIds() {
        return this.allSkuIds;
    }

    @Nullable
    public final String getCategoryJson() {
        return this.categoryJson;
    }

    @Nullable
    public final String getChannel() {
        return this.channel;
    }

    @Nullable
    public final String getCompareFields() {
        return this.compareFields;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final String getOriginalUrl() {
        return this.originalUrl;
    }

    @Nullable
    public final String getPreselectLogisticsCompany() {
        return this.preselectLogisticsCompany;
    }

    @Nullable
    public final String getPreselectLogisticsGroup() {
        return this.preselectLogisticsGroup;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    public final String getPromotionId() {
        return this.promotionId;
    }

    @Nullable
    public final String getSkuId() {
        return this.skuId;
    }

    @Nullable
    public final String getSocialShareParamJson() {
        return this.socialShareParamJson;
    }

    @Nullable
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final String getSourceType() {
        return this.sourceType;
    }

    public int hashCode() {
        int iHashCode = this.productId.hashCode() * 31;
        String str = this.categoryJson;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originalUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.promotionId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.channel;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.socialShareParamJson;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.compareFields;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.isTrafficSessionValid;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.preselectLogisticsCompany;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.preselectLogisticsGroup;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.sourceType;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.sourceId;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.skuId;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.allSkuIds;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.isLocal;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.contentType;
        return iHashCode15 + (str14 != null ? str14.hashCode() : 0);
    }

    @Nullable
    public final String isLocal() {
        return this.isLocal;
    }

    @Nullable
    public final Boolean isTrafficSessionValid() {
        return this.isTrafficSessionValid;
    }

    @NotNull
    public String toString() {
        return "PdpMixerViewModelRequestParams(productId=" + this.productId + ", categoryJson=" + this.categoryJson + ", originalUrl=" + this.originalUrl + ", promotionId=" + this.promotionId + ", channel=" + this.channel + ", socialShareParamJson=" + this.socialShareParamJson + ", compareFields=" + this.compareFields + ", isTrafficSessionValid=" + this.isTrafficSessionValid + ", preselectLogisticsCompany=" + this.preselectLogisticsCompany + ", preselectLogisticsGroup=" + this.preselectLogisticsGroup + ", sourceType=" + this.sourceType + ", sourceId=" + this.sourceId + ", skuId=" + this.skuId + ", allSkuIds=" + this.allSkuIds + ", isLocal=" + this.isLocal + ", contentType=" + this.contentType + ")";
    }

    public PdpMixerViewModelRequestParams(@NotNull String productId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.productId = productId;
        this.categoryJson = str;
        this.originalUrl = str2;
        this.promotionId = str3;
        this.channel = str4;
        this.socialShareParamJson = str5;
        this.compareFields = str6;
        this.isTrafficSessionValid = bool;
        this.preselectLogisticsCompany = str7;
        this.preselectLogisticsGroup = str8;
        this.sourceType = str9;
        this.sourceId = str10;
        this.skuId = str11;
        this.allSkuIds = str12;
        this.isLocal = str13;
        this.contentType = str14;
    }

    public /* synthetic */ PdpMixerViewModelRequestParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : bool, (i11 & 256) != 0 ? null : str8, (i11 & 512) != 0 ? null : str9, (i11 & 1024) != 0 ? null : str10, (i11 & 2048) != 0 ? null : str11, (i11 & 4096) != 0 ? null : str12, (i11 & 8192) != 0 ? null : str13, (i11 & 16384) != 0 ? null : str14, (i11 & 32768) != 0 ? null : str15);
    }
}
