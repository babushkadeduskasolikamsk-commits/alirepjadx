package coil.util;

import android.os.SystemClock;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import java.io.File;

/* renamed from: coil.util.m */
/* loaded from: classes3.dex */
public final class C3829m {

    /* renamed from: a */
    public static final C3829m f13119a = new C3829m();

    /* renamed from: b */
    public static final File f13120b = new File("/proc/self/fd");

    /* renamed from: c */
    public static int f13121c = 30;

    /* renamed from: d */
    public static long f13122d = SystemClock.uptimeMillis();

    /* renamed from: e */
    public static boolean f13123e = true;

    /* renamed from: a */
    public final boolean m16559a() {
        int i11 = f13121c;
        f13121c = i11 + 1;
        return i11 >= 30 || SystemClock.uptimeMillis() > f13122d + ((long) SnsAuthErrorInfo.VK_AUTH_FAILED_GET_TOKEN_FAILED);
    }

    /* renamed from: b */
    public final synchronized boolean m16560b(InterfaceC3834r interfaceC3834r) {
        try {
            if (m16559a()) {
                f13121c = 0;
                f13122d = SystemClock.uptimeMillis();
                String[] list = f13120b.list();
                if (list == null) {
                    list = new String[0];
                }
                int length = list.length;
                boolean z11 = length < 800;
                f13123e = z11;
                if (!z11 && interfaceC3834r != null && interfaceC3834r.m16569b() <= 5) {
                    interfaceC3834r.m16568a("FileDescriptorCounter", 5, "Unable to allocate more hardware bitmaps. Number of used file descriptors: " + length, null);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13123e;
    }
}
