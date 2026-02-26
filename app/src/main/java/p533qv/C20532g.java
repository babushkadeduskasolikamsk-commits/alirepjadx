package p533qv;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: qv.g */
/* loaded from: classes.dex */
public class C20532g {
    /* renamed from: a */
    public AbstractC20535j m65604a(ImageView imageView, Class cls) {
        if (Bitmap.class.equals(cls)) {
            return new C20527b(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C20530e(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
