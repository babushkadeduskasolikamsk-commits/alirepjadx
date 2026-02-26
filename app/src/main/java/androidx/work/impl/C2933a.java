package androidx.work.impl;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.work.impl.a */
/* loaded from: classes3.dex */
public final class C2933a {

    /* renamed from: a */
    public static final C2933a f10630a = new C2933a();

    /* renamed from: a */
    public final File m13826a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        Intrinsics.checkNotNullExpressionValue(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
