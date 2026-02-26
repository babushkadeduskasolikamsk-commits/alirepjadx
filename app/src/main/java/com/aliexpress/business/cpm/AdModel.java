package com.aliexpress.business.cpm;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.share.service.ShareConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\"\u0010\u001f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u000f\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0011\u00101\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b0\u0010\u0011¨\u00064"}, m57991d2 = {"Lcom/aliexpress/business/cpm/AdModel;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", AgooConstants.MESSAGE_TRACE, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getParamMap", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/util/HashMap;", "", "getEurlParamMap", "()Ljava/util/Map;", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", "getTrace", "()Lcom/alibaba/fastjson/JSONObject;", "setTrace", "(Lcom/alibaba/fastjson/JSONObject;)V", "eurlParams", "getEurlParams", "setEurlParams", "nextPageTrace", "getNextPageTrace", "setNextPageTrace", "displayFrame", "getDisplayFrame", "setDisplayFrame", "", "serverCachedStatus", "I", "getServerCachedStatus", "()I", "setServerCachedStatus", "(I)V", "", "clientIsFromCached", "Ljava/lang/Boolean;", "getClientIsFromCached", "()Ljava/lang/Boolean;", "setClientIsFromCached", "(Ljava/lang/Boolean;)V", "getCachedStatus", "cachedStatus", "Companion", "a", "library_release"}, m57992k = 1, m57993mv = {1, 4, 0})
/* loaded from: classes4.dex */
public final class AdModel implements Serializable {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private JSONObject eurlParams;

    @Nullable
    private String id;

    @Nullable
    private JSONObject nextPageTrace;

    @Nullable
    private JSONObject trace;

    @NotNull
    private String displayFrame = ShareConstants.PARAMS_INVALID;
    private int serverCachedStatus = -1;

    @Nullable
    private Boolean clientIsFromCached = Boolean.FALSE;

    /* renamed from: com.aliexpress.business.cpm.AdModel$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final AdModel m29422a(Boolean bool, Boolean bool2, String str, JSONObject jSONObject) {
            AdModel adModel = new AdModel();
            adModel.setDisplayFrame(String.valueOf(str));
            Object obj = jSONObject != null ? jSONObject.get("p4p_uniq_id") : null;
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 == null) {
                str2 = "";
            }
            adModel.setId(str2);
            adModel.setTrace(jSONObject != null ? jSONObject.getJSONObject(AgooConstants.MESSAGE_TRACE) : null);
            adModel.setEurlParams(jSONObject != null ? jSONObject.getJSONObject("eurlParams") : null);
            adModel.setNextPageTrace(jSONObject != null ? jSONObject.getJSONObject("nextPageTrace") : null);
            if (bool2 == null) {
                adModel.setServerCachedStatus(-1);
            } else {
                adModel.setServerCachedStatus(Intrinsics.areEqual(bool2, Boolean.TRUE) ? 2 : 0);
            }
            adModel.setClientIsFromCached(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
            return adModel;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final HashMap<String, String> getParamMap(JSONObject trace) {
        HashMap<String, String> map = new HashMap<>();
        if (trace != null) {
            for (Map.Entry<String, Object> entry : trace.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                Object value = entry.getValue();
                map.put(key, value != null ? value.toString() : null);
            }
        }
        return map;
    }

    @JvmStatic
    @NotNull
    public static final AdModel transformAdModel(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable JSONObject jSONObject) {
        return INSTANCE.m29422a(bool, bool2, str, jSONObject);
    }

    @NotNull
    public final String getCachedStatus() {
        int i11 = this.serverCachedStatus;
        return i11 != -1 ? String.valueOf(i11) : Intrinsics.areEqual(this.clientIsFromCached, Boolean.TRUE) ? "1" : "0";
    }

    @Nullable
    public final Boolean getClientIsFromCached() {
        return this.clientIsFromCached;
    }

    @NotNull
    public final String getDisplayFrame() {
        return this.displayFrame;
    }

    @NotNull
    public final Map<String, String> getEurlParamMap() {
        return getParamMap(this.eurlParams);
    }

    @Nullable
    public final JSONObject getEurlParams() {
        return this.eurlParams;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final JSONObject getNextPageTrace() {
        return this.nextPageTrace;
    }

    public final int getServerCachedStatus() {
        return this.serverCachedStatus;
    }

    @Nullable
    public final JSONObject getTrace() {
        return this.trace;
    }

    public final void setClientIsFromCached(@Nullable Boolean bool) {
        this.clientIsFromCached = bool;
    }

    public final void setDisplayFrame(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.displayFrame = str;
    }

    public final void setEurlParams(@Nullable JSONObject jSONObject) {
        this.eurlParams = jSONObject;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setNextPageTrace(@Nullable JSONObject jSONObject) {
        this.nextPageTrace = jSONObject;
    }

    public final void setServerCachedStatus(int i11) {
        this.serverCachedStatus = i11;
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        this.trace = jSONObject;
    }
}
