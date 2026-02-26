package com.aliexpress.aer.webview.presentation.webview;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.ByteStreamsKt;
import kotlin.p369io.CloseableKt;

/* renamed from: com.aliexpress.aer.webview.presentation.webview.b */
/* loaded from: classes4.dex */
public abstract class AbstractC7616b {
    /* renamed from: b */
    public static final String m28937b(Context context, String str) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open(str);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        try {
            byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
            CloseableKt.closeFinally(inputStreamOpen, null);
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return new String(bytes, UTF_8);
        } finally {
        }
    }
}
