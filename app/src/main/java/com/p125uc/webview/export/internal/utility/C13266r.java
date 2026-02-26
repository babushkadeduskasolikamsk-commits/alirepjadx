package com.p125uc.webview.export.internal.utility;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* renamed from: com.uc.webview.export.internal.utility.r */
/* loaded from: classes5.dex */
final class C13266r implements FileFilter {

    /* renamed from: a */
    private Pattern f39577a = Pattern.compile("cpu[0-9]+", 0);

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return this.f39577a.matcher(file.getName()).matches();
    }
}
