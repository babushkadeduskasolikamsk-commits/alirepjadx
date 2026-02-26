package p318j1;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;

/* renamed from: j1.b */
/* loaded from: classes3.dex */
public abstract class AbstractC17381b {
    /* renamed from: a */
    public static void m56571a(ImageWriter imageWriter) {
        imageWriter.close();
    }

    /* renamed from: b */
    public static Image m56572b(ImageWriter imageWriter) {
        return imageWriter.dequeueInputImage();
    }

    /* renamed from: c */
    public static ImageWriter m56573c(Surface surface, int i11) {
        return ImageWriter.newInstance(surface, i11);
    }

    /* renamed from: d */
    public static void m56574d(ImageWriter imageWriter, Image image) {
        imageWriter.queueInputImage(image);
    }
}
