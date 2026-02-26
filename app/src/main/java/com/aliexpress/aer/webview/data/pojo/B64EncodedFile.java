package com.aliexpress.aer.webview.data.pojo;

import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19771z;
import okhttp3.C19767v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/B64EncodedFile;", "", "", "encodedFile", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lokhttp3/z;", "toRequestBody$module_aer_webview_release", "()Lokhttp3/z;", "toRequestBody", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "mediaType", "", "decodedContent", "[B", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class B64EncodedFile {

    @NotNull
    private final byte[] decodedContent;

    @NotNull
    private final String mediaType;

    @Nullable
    private final String name;

    public B64EncodedFile(@NotNull String encodedFile, @Nullable String str) {
        Intrinsics.checkNotNullParameter(encodedFile, "encodedFile");
        this.name = str;
        List listSplit$default = StringsKt.split$default((CharSequence) encodedFile, new String[]{","}, false, 0, 6, (Object) null);
        this.mediaType = StringsKt.substringBefore$default(StringsKt.substringAfter$default((String) listSplit$default.get(0), StringUtils.PROCESS_POSTFIX_DELIMITER, (String) null, 2, (Object) null), ";base64", (String) null, 2, (Object) null);
        byte[] bArrDecode = Base64.decode((String) listSplit$default.get(1), 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        this.decodedContent = bArrDecode;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final AbstractC19771z toRequestBody$module_aer_webview_release() {
        return AbstractC19771z.a.m63682k(AbstractC19771z.Companion, this.decodedContent, C19767v.f58299g.m63552a(this.mediaType), 0, 0, 6, null);
    }
}
