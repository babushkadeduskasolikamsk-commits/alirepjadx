package in;

import android.net.Uri;
import com.aliexpress.aer.search.image.crashlytics.LoadFailedException;
import kotlin.jvm.internal.Intrinsics;
import s30.C21415i;

/* renamed from: in.a */
/* loaded from: classes4.dex */
public abstract class AbstractC15421a {
    /* renamed from: a */
    public static final void m53531a(C21415i c21415i, Uri uri) {
        Intrinsics.checkNotNullParameter(c21415i, "<this>");
        c21415i.m68743e(new LoadFailedException("ImageSearch_Load_Image_Failed", "ImageSearch_Load_Image_Failed uri: " + uri));
    }
}
