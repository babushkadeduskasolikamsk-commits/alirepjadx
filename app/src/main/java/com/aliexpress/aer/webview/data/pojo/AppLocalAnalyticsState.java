package com.aliexpress.aer.webview.data.pojo;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.C20165b;
import pe.C20170g;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/AppLocalAnalyticsState;", "", "Lpe/b;", "attributes", "Lpe/g;", DictionaryKeys.V2_USER, "Lpe/d;", "page", "", "consoleInfo", "<init>", "(Lpe/b;Lpe/g;Ljava/util/Map;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lpe/b;", "getAttributes", "()Lpe/b;", "Lpe/g;", "getUser", "()Lpe/g;", "Ljava/util/Map;", "getPage-rSyTqfU", "()Ljava/util/Map;", "Ljava/lang/String;", "getConsoleInfo", "()Ljava/lang/String;", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AppLocalAnalyticsState {

    @SerializedName("attributes")
    @Expose
    @NotNull
    private final C20165b attributes;

    @SerializedName("consoleInfo")
    @Expose
    @Nullable
    private final String consoleInfo;

    @SerializedName("page")
    @Expose
    @NotNull
    private final Map<String, ? extends Object> page;

    @SerializedName(DictionaryKeys.V2_USER)
    @Expose
    @NotNull
    private final C20170g user;

    public /* synthetic */ AppLocalAnalyticsState(C20165b c20165b, C20170g c20170g, Map map, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(c20165b, c20170g, map, str);
    }

    @NotNull
    public final C20165b getAttributes() {
        return this.attributes;
    }

    @Nullable
    public final String getConsoleInfo() {
        return this.consoleInfo;
    }

    @NotNull
    /* renamed from: getPage-rSyTqfU, reason: not valid java name */
    public final Map<String, ? extends Object> m74273getPagerSyTqfU() {
        return this.page;
    }

    @NotNull
    public final C20170g getUser() {
        return this.user;
    }

    private AppLocalAnalyticsState(C20165b attributes, C20170g user, Map<String, ? extends Object> page, String str) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(page, "page");
        this.attributes = attributes;
        this.user = user;
        this.page = page;
        this.consoleInfo = str;
    }
}
