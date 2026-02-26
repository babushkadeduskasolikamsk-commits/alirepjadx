package vh0;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC22509a {
    /* renamed from: a */
    public static final File m71822a(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException(file + " is not a directory");
            }
        } else if (!file.mkdirs()) {
            throw new IOException("Can't create " + file);
        }
        return file;
    }
}
