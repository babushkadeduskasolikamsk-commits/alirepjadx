package coil.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import coil.InterfaceC3730b;
import coil.decode.DataSource;
import coil.disk.InterfaceC3761a;
import coil.intercept.InterfaceC3779a;
import coil.intercept.RealInterceptorChain;
import coil.request.C3800l;
import coil.request.C3804p;
import coil.request.ViewTargetRequestManager;
import coil.size.AbstractC3809c;
import coil.size.Scale;
import com.p125uc.webview.export.extension.UCCore;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.C19729s;
import p257h4.C15039h;
import p290i6.AbstractC15323a;

/* renamed from: coil.util.j */
/* loaded from: classes3.dex */
public abstract class AbstractC3826j {

    /* renamed from: a */
    public static final Bitmap.Config[] f13110a;

    /* renamed from: b */
    public static final Bitmap.Config f13111b;

    /* renamed from: c */
    public static final C19729s f13112c;

    /* renamed from: coil.util.j$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13113a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f13114b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f13115c;

        static {
            int[] iArr = new int[DataSource.values().length];
            iArr[DataSource.MEMORY_CACHE.ordinal()] = 1;
            iArr[DataSource.MEMORY.ordinal()] = 2;
            iArr[DataSource.DISK.ordinal()] = 3;
            iArr[DataSource.NETWORK.ordinal()] = 4;
            f13113a = iArr;
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
            iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
            iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            f13114b = iArr2;
            int[] iArr3 = new int[Scale.values().length];
            iArr3[Scale.FILL.ordinal()] = 1;
            iArr3[Scale.FIT.ordinal()] = 2;
            f13115c = iArr3;
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        f13110a = i11 >= 26 ? new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16} : new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
        f13111b = i11 >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
        f13112c = new C19729s.a().m63276g();
    }

    /* renamed from: a */
    public static final void m16530a(InterfaceC3761a.b bVar) {
        try {
            bVar.abort();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static final int m16531b(Context context, double d11) {
        int largeMemoryClass;
        try {
            Object objM6908l = ContextCompat.m6908l(context, ActivityManager.class);
            Intrinsics.checkNotNull(objM6908l);
            ActivityManager activityManager = (ActivityManager) objM6908l;
            largeMemoryClass = (context.getApplicationInfo().flags & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
        } catch (Exception unused) {
            largeMemoryClass = 256;
        }
        double d12 = 1024;
        return (int) (d11 * largeMemoryClass * d12 * d12);
    }

    /* renamed from: c */
    public static final void m16532c(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public static final double m16533d(Context context) {
        try {
            Object objM6908l = ContextCompat.m6908l(context, ActivityManager.class);
            Intrinsics.checkNotNull(objM6908l);
            return ((ActivityManager) objM6908l).isLowRamDevice() ? 0.15d : 0.2d;
        } catch (Exception unused) {
            return 0.2d;
        }
    }

    /* renamed from: e */
    public static final Bitmap.Config m16534e() {
        return f13111b;
    }

    /* renamed from: f */
    public static final InterfaceC3730b m16535f(InterfaceC3779a.a aVar) {
        return aVar instanceof RealInterceptorChain ? ((RealInterceptorChain) aVar).m16306e() : InterfaceC3730b.f12741b;
    }

    /* renamed from: g */
    public static final String m16536g(Uri uri) {
        return (String) CollectionsKt.firstOrNull((List) uri.getPathSegments());
    }

    /* renamed from: h */
    public static final int m16537h(Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicHeight() : bitmap.getHeight();
    }

    /* renamed from: i */
    public static final String m16538i(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return mimeTypeMap.getMimeTypeFromExtension(StringsKt.substringAfterLast(StringsKt.substringAfterLast$default(StringsKt.substringBeforeLast$default(StringsKt.substringBeforeLast$default(str, '#', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null), '/', (String) null, 2, (Object) null), '.', ""));
    }

    /* renamed from: j */
    public static final int m16539j(Configuration configuration) {
        return configuration.uiMode & 48;
    }

    /* renamed from: k */
    public static final ViewTargetRequestManager m16540k(View view) {
        ViewTargetRequestManager viewTargetRequestManager;
        Object tag = view.getTag(AbstractC15323a.f45329a);
        ViewTargetRequestManager viewTargetRequestManager2 = tag instanceof ViewTargetRequestManager ? (ViewTargetRequestManager) tag : null;
        if (viewTargetRequestManager2 != null) {
            return viewTargetRequestManager2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(AbstractC15323a.f45329a);
                viewTargetRequestManager = tag2 instanceof ViewTargetRequestManager ? (ViewTargetRequestManager) tag2 : null;
                if (viewTargetRequestManager == null) {
                    viewTargetRequestManager = new ViewTargetRequestManager(view);
                    view.addOnAttachStateChangeListener(viewTargetRequestManager);
                    view.setTag(AbstractC15323a.f45329a, viewTargetRequestManager);
                }
            } finally {
            }
        }
        return viewTargetRequestManager;
    }

    /* renamed from: l */
    public static final File m16541l(Context context) {
        File cacheDir = context.getCacheDir();
        cacheDir.mkdirs();
        return cacheDir;
    }

    /* renamed from: m */
    public static final Scale m16542m(ImageView imageView) {
        ImageView.ScaleType scaleType = imageView.getScaleType();
        int i11 = scaleType == null ? -1 : a.f13114b[scaleType.ordinal()];
        return (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? Scale.FIT : Scale.FILL;
    }

    /* renamed from: n */
    public static final Bitmap.Config[] m16543n() {
        return f13110a;
    }

    /* renamed from: o */
    public static final int m16544o(Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicWidth() : bitmap.getWidth();
    }

    /* renamed from: p */
    public static final boolean m16545p(Uri uri) {
        return Intrinsics.areEqual(uri.getScheme(), "file") && Intrinsics.areEqual(m16536g(uri), "android_asset");
    }

    /* renamed from: q */
    public static final boolean m16546q() {
        return Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
    }

    /* renamed from: r */
    public static final boolean m16547r(int i11) {
        return i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE;
    }

    /* renamed from: s */
    public static final boolean m16548s(InterfaceC3779a.a aVar) {
        return (aVar instanceof RealInterceptorChain) && ((RealInterceptorChain) aVar).m16307f();
    }

    /* renamed from: t */
    public static final boolean m16549t(Drawable drawable) {
        return (drawable instanceof VectorDrawable) || (drawable instanceof C15039h);
    }

    /* renamed from: u */
    public static final C3800l m16550u(C3800l c3800l) {
        return c3800l == null ? C3800l.f13069c : c3800l;
    }

    /* renamed from: v */
    public static final C3804p m16551v(C3804p c3804p) {
        return c3804p == null ? C3804p.f13083c : c3804p;
    }

    /* renamed from: w */
    public static final C19729s m16552w(C19729s c19729s) {
        return c19729s == null ? f13112c : c19729s;
    }

    /* renamed from: x */
    public static final int m16553x(String str, int i11) {
        Long longOrNull = StringsKt.toLongOrNull(str);
        if (longOrNull == null) {
            return i11;
        }
        long jLongValue = longOrNull.longValue();
        if (jLongValue > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (jLongValue < 0) {
            return 0;
        }
        return (int) jLongValue;
    }

    /* renamed from: y */
    public static final int m16554y(AbstractC3809c abstractC3809c, Scale scale) {
        if (abstractC3809c instanceof AbstractC3809c.a) {
            return ((AbstractC3809c.a) abstractC3809c).f13091a;
        }
        int i11 = a.f13115c[scale.ordinal()];
        if (i11 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i11 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
