package com.p125uc.webview.export.internal.utility;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: com.uc.webview.export.internal.utility.v */
/* loaded from: classes5.dex */
final class C13270v implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith("uc_temp_dec_");
    }
}
