package zg0;

import com.adjust.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: zg0.d */
/* loaded from: classes6.dex */
public abstract class AbstractC23411d {

    /* renamed from: a */
    public static final Charset f69789a = Charset.forName("US-ASCII");

    static {
        Charset.forName(Constants.ENCODING);
    }

    /* renamed from: a */
    public static void m74121a(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m74121a(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }
}
