package p222fn;

import android.graphics.BitmapFactory;
import android.util.Size;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fn.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14513b {
    /* renamed from: a */
    public static final Size m51072a(MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(mediaFile, "<this>");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(mediaFile.getFile().getAbsolutePath(), options);
        return new Size(options.outWidth, options.outHeight);
    }
}
