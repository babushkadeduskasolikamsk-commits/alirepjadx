package p318j1;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.view.Surface;

/* renamed from: j1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17380a {
    /* renamed from: a */
    public static void m56567a(ImageWriter imageWriter) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            AbstractC17381b.m56571a(imageWriter);
            return;
        }
        throw new RuntimeException("Unable to call close() on API " + i11 + ". Version 23 or higher required.");
    }

    /* renamed from: b */
    public static Image m56568b(ImageWriter imageWriter) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            return AbstractC17381b.m56572b(imageWriter);
        }
        throw new RuntimeException("Unable to call dequeueInputImage() on API " + i11 + ". Version 23 or higher required.");
    }

    /* renamed from: c */
    public static ImageWriter m56569c(Surface surface, int i11) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 23) {
            return AbstractC17381b.m56573c(surface, i11);
        }
        throw new RuntimeException("Unable to call newInstance(Surface, int) on API " + i12 + ". Version 23 or higher required.");
    }

    /* renamed from: d */
    public static void m56570d(ImageWriter imageWriter, Image image) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            AbstractC17381b.m56574d(imageWriter, image);
            return;
        }
        throw new RuntimeException("Unable to call queueInputImage() on API " + i11 + ". Version 23 or higher required.");
    }
}
