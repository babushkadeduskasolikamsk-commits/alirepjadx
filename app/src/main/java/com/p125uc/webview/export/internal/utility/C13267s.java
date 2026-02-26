package com.p125uc.webview.export.internal.utility;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: com.uc.webview.export.internal.utility.s */
/* loaded from: classes5.dex */
final class C13267s implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith("libkernel") && str.endsWith("_uc.so");
    }
}
