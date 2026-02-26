package com.p125uc.webview.export.internal.utility;

import com.p125uc.webview.export.internal.setup.C13194bt;
import java.io.File;
import java.util.Comparator;

/* renamed from: com.uc.webview.export.internal.utility.u */
/* loaded from: classes5.dex */
final class C13269u implements Comparator<C13194bt> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(C13194bt c13194bt, C13194bt c13194bt2) {
        long jLastModified = new File((String) c13194bt2.coreImplModule.first).lastModified() - new File((String) c13194bt.coreImplModule.first).lastModified();
        if (jLastModified > 0) {
            return 1;
        }
        return jLastModified == 0 ? 0 : -1;
    }
}
