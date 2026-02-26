package com.aliexpress.aer.login.data.models;

import android.content.Context;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import p385l7.AbstractC18882a;
import p546r7.AbstractC20679a;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001b\u0010\f¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/Environment;", "", "", "deviceId", DictionaryKeys.V2_UMID, "umidTokenType", "", "securityTimestamp", "wua", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeviceId", "getUmidToken", "getUmidTokenType", "J", "getSecurityTimestamp", "()J", "getWua", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Environment {

    /* renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("deviceId")
    @NotNull
    private final String deviceId;

    @SerializedName("securityTimestamp")
    private final long securityTimestamp;

    @SerializedName(DictionaryKeys.V2_UMID)
    @NotNull
    private final String umidToken;

    @SerializedName("umidTokenType")
    @NotNull
    private final String umidTokenType;

    @SerializedName("wua")
    @NotNull
    private final String wua;

    /* renamed from: com.aliexpress.aer.login.data.models.Environment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Environment m22723a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String strM66169c = AbstractC20679a.m66169c(context);
            Intrinsics.checkNotNullExpressionValue(strM66169c, "getWdmDeviceId(...)");
            String strM17068k = AbstractC4064f.m17068k(context);
            Intrinsics.checkNotNullExpressionValue(strM17068k, "getUmidToken(...)");
            long jM60709a = AbstractC18882a.m60709a();
            if (jM60709a == 0) {
                jM60709a = System.currentTimeMillis();
            }
            String strM17069l = AbstractC4064f.m17069l(context);
            Intrinsics.checkNotNullExpressionValue(strM17069l, "getWua(...)");
            return new Environment(strM66169c, strM17068k, "SECURITY_TOKEN", jM60709a, strM17069l);
        }

        public Companion() {
        }
    }

    public Environment(@NotNull String deviceId, @NotNull String umidToken, @NotNull String umidTokenType, long j11, @NotNull String wua) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(umidToken, "umidToken");
        Intrinsics.checkNotNullParameter(umidTokenType, "umidTokenType");
        Intrinsics.checkNotNullParameter(wua, "wua");
        this.deviceId = deviceId;
        this.umidToken = umidToken;
        this.umidTokenType = umidTokenType;
        this.securityTimestamp = j11;
        this.wua = wua;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Environment)) {
            return false;
        }
        Environment environment = (Environment) other;
        return Intrinsics.areEqual(this.deviceId, environment.deviceId) && Intrinsics.areEqual(this.umidToken, environment.umidToken) && Intrinsics.areEqual(this.umidTokenType, environment.umidTokenType) && this.securityTimestamp == environment.securityTimestamp && Intrinsics.areEqual(this.wua, environment.wua);
    }

    public int hashCode() {
        return (((((((this.deviceId.hashCode() * 31) + this.umidToken.hashCode()) * 31) + this.umidTokenType.hashCode()) * 31) + AbstractC0051k.m126a(this.securityTimestamp)) * 31) + this.wua.hashCode();
    }

    public String toString() {
        return "Environment(deviceId=" + this.deviceId + ", umidToken=" + this.umidToken + ", umidTokenType=" + this.umidTokenType + ", securityTimestamp=" + this.securityTimestamp + ", wua=" + this.wua + ")";
    }
}
