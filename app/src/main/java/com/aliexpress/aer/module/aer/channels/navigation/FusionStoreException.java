package com.aliexpress.aer.module.aer.channels.navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/module/aer/channels/navigation/FusionStoreException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "templatePath", "", "e", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "module-aer-channels_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
final class FusionStoreException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionStoreException(@NotNull String templatePath, @NotNull Exception e11) {
        super(templatePath, e11);
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        Intrinsics.checkNotNullParameter(e11, "e");
    }
}
