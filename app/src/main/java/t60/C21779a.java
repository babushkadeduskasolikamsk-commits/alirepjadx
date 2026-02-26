package t60;

import android.content.Context;
import coil.C3729a;
import coil.ImageLoader;
import coil.decode.SvgDecoder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: t60.a */
/* loaded from: classes4.dex */
public final class C21779a {

    /* renamed from: a */
    public static final C21779a f64214a = new C21779a();

    /* renamed from: b */
    public static volatile ImageLoader f64215b;

    /* renamed from: a */
    public final ImageLoader m69646a(Context context) {
        ImageLoader imageLoaderM69647b;
        Intrinsics.checkNotNullParameter(context, "context");
        ImageLoader imageLoader = f64215b;
        if (imageLoader != null) {
            return imageLoader;
        }
        synchronized (this) {
            imageLoaderM69647b = f64215b;
            if (imageLoaderM69647b == null) {
                imageLoaderM69647b = f64214a.m69647b(context);
                f64215b = imageLoaderM69647b;
            }
        }
        return imageLoaderM69647b;
    }

    /* renamed from: b */
    public final ImageLoader m69647b(Context context) {
        ImageLoader.Builder builder = new ImageLoader.Builder(context);
        C3729a.a aVar = new C3729a.a();
        aVar.m16086a(new SvgDecoder.C3736b(false, 1, null));
        return builder.m16065c(aVar.m16090e()).m16064b();
    }
}
