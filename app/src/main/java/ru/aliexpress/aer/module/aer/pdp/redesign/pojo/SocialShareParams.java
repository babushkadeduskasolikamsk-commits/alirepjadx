package ru.aliexpress.aer.module.aer.pdp.redesign.pojo;

import android.os.Bundle;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/SocialShareParams;", "", ShareConstants.SHARE_BIZTYPE, "", "spreadType", "spreadCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBizType", "()Ljava/lang/String;", "getSpreadType", "getSpreadCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SocialShareParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String bizType;

    @NotNull
    private final String spreadCode;

    @NotNull
    private final String spreadType;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/pojo/SocialShareParams$Companion;", "", "<init>", "()V", "json", "", "data", "Landroid/os/Bundle;", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nSocialShareParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialShareParams.kt\nru/aliexpress/aer/module/aer/pdp/redesign/pojo/SocialShareParams$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final String json(@Nullable Bundle data) {
            String string = data != null ? data.getString("invitationCode") : null;
            if (string == null || string.length() == 0) {
                return null;
            }
            try {
                return JSON.toJSONString(new SocialShareParams("ProductDetail", "socialShare", string));
            } catch (JSONException e11) {
                Log.e("SocialShareParams", "Jsonify failed, spreadCode = " + string, e11);
                return null;
            }
        }

        private Companion() {
        }
    }

    public SocialShareParams(@NotNull String bizType, @NotNull String spreadType, @NotNull String spreadCode) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(spreadType, "spreadType");
        Intrinsics.checkNotNullParameter(spreadCode, "spreadCode");
        this.bizType = bizType;
        this.spreadType = spreadType;
        this.spreadCode = spreadCode;
    }

    public static /* synthetic */ SocialShareParams copy$default(SocialShareParams socialShareParams, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = socialShareParams.bizType;
        }
        if ((i11 & 2) != 0) {
            str2 = socialShareParams.spreadType;
        }
        if ((i11 & 4) != 0) {
            str3 = socialShareParams.spreadCode;
        }
        return socialShareParams.copy(str, str2, str3);
    }

    @JvmStatic
    @Nullable
    public static final String json(@Nullable Bundle bundle) {
        return INSTANCE.json(bundle);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBizType() {
        return this.bizType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSpreadType() {
        return this.spreadType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSpreadCode() {
        return this.spreadCode;
    }

    @NotNull
    public final SocialShareParams copy(@NotNull String bizType, @NotNull String spreadType, @NotNull String spreadCode) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(spreadType, "spreadType");
        Intrinsics.checkNotNullParameter(spreadCode, "spreadCode");
        return new SocialShareParams(bizType, spreadType, spreadCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialShareParams)) {
            return false;
        }
        SocialShareParams socialShareParams = (SocialShareParams) other;
        return Intrinsics.areEqual(this.bizType, socialShareParams.bizType) && Intrinsics.areEqual(this.spreadType, socialShareParams.spreadType) && Intrinsics.areEqual(this.spreadCode, socialShareParams.spreadCode);
    }

    @NotNull
    public final String getBizType() {
        return this.bizType;
    }

    @NotNull
    public final String getSpreadCode() {
        return this.spreadCode;
    }

    @NotNull
    public final String getSpreadType() {
        return this.spreadType;
    }

    public int hashCode() {
        return (((this.bizType.hashCode() * 31) + this.spreadType.hashCode()) * 31) + this.spreadCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "SocialShareParams(bizType=" + this.bizType + ", spreadType=" + this.spreadType + ", spreadCode=" + this.spreadCode + ")";
    }
}
