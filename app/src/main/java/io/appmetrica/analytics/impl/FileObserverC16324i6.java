package io.appmetrica.analytics.impl;

import android.os.FileObserver;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.i6 */
/* loaded from: classes6.dex */
public final class FileObserverC16324i6 extends FileObserver {

    /* renamed from: a */
    public final Consumer f47877a;

    /* renamed from: b */
    public final File f47878b;

    /* renamed from: c */
    public final C15982U9 f47879c;

    public FileObserverC16324i6(File file, C15611F1 c15611f1, C15982U9 c15982u9) {
        super(file.getAbsolutePath(), 4095);
        this.f47877a = c15611f1;
        this.f47878b = file;
        this.f47879c = c15982u9;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i11, String str) {
        if (i11 != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        Consumer consumer = this.f47877a;
        C15982U9 c15982u9 = this.f47879c;
        File file = this.f47878b;
        c15982u9.getClass();
        consumer.consume(new File(file, str));
    }
}
