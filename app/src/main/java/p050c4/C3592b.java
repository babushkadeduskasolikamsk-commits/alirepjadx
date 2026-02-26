package p050c4;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: c4.b */
/* loaded from: classes.dex */
public final class C3592b {

    /* renamed from: a */
    public static final C3592b f12355a = new C3592b();

    /* renamed from: a */
    public static final File m15685a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        Intrinsics.checkNotNullExpressionValue(noBackupFilesDir, "getNoBackupFilesDir(...)");
        return noBackupFilesDir;
    }
}
