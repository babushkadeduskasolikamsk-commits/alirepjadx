package com.aliexpress.module.windvane.plugin.featuretoggle;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/module/windvane/plugin/featuretoggle/NotFoundFeaturePlugin;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "nameFeatureToggle", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNameFeatureToggle", "()Ljava/lang/String;", "module-windvane_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class NotFoundFeaturePlugin extends Exception {

    @NotNull
    private final String nameFeatureToggle;

    public NotFoundFeaturePlugin() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final String getNameFeatureToggle() {
        return this.nameFeatureToggle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NotFoundFeaturePlugin(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i11 & 1) != 0 ? "" : str;
        if ((i11 & 2) != 0) {
            str2 = "Not found feature toggle with name: " + str;
        }
        this(str, str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotFoundFeaturePlugin(@NotNull String nameFeatureToggle, @NotNull String message) {
        super(message);
        Intrinsics.checkNotNullParameter(nameFeatureToggle, "nameFeatureToggle");
        Intrinsics.checkNotNullParameter(message, "message");
        this.nameFeatureToggle = nameFeatureToggle;
    }
}
