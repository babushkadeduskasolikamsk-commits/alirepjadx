package cv;

import com.adjust.sdk.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: cv.c */
/* loaded from: classes.dex */
public abstract class AbstractC13847c {

    /* renamed from: a */
    public static final Charset f41184a = Charset.forName("US-ASCII");

    /* renamed from: b */
    public static final Charset f41185b = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public static void m49131a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public static void m49132b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m49132b(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }
}
