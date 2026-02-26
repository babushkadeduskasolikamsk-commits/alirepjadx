package com.aliexpress.aer.login.data.models;

import com.google.gson.annotations.SerializedName;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/ReloginLayoutBody;", "", "", "reloginSource", IndieKitDefine.SG_KEY_INDIE_KIT_USERNAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getReloginSource", "getUsername", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReloginLayoutBody {

    @SerializedName("reloginSource")
    @Nullable
    private final String reloginSource;

    @SerializedName(IndieKitDefine.SG_KEY_INDIE_KIT_USERNAME)
    @Nullable
    private final String username;

    public ReloginLayoutBody(@Nullable String str, @Nullable String str2) {
        this.reloginSource = str;
        this.username = str2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReloginLayoutBody)) {
            return false;
        }
        ReloginLayoutBody reloginLayoutBody = (ReloginLayoutBody) other;
        return Intrinsics.areEqual(this.reloginSource, reloginLayoutBody.reloginSource) && Intrinsics.areEqual(this.username, reloginLayoutBody.username);
    }

    public int hashCode() {
        String str = this.reloginSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.username;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ReloginLayoutBody(reloginSource=" + this.reloginSource + ", username=" + this.username + ")";
    }
}
