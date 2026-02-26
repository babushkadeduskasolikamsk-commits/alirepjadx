package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import com.google.firebase.messaging.Constants;
import com.p125uc.webview.export.extension.UCCore;
import p047c1.C3504d;
import p047c1.C3512l;
import p405m1.AbstractC19013c;

/* renamed from: androidx.camera.camera2.internal.f3 */
/* loaded from: classes3.dex */
public class C0795f3 {

    /* renamed from: e */
    public static final Size f2876e = new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080);

    /* renamed from: f */
    public static final Size f2877f = new Size(320, 240);

    /* renamed from: g */
    public static final Size f2878g = new Size(640, 480);

    /* renamed from: h */
    public static final Object f2879h = new Object();

    /* renamed from: i */
    public static volatile C0795f3 f2880i;

    /* renamed from: a */
    public final DisplayManager f2881a;

    /* renamed from: b */
    public volatile Size f2882b = null;

    /* renamed from: c */
    public final C3512l f2883c = new C3512l();

    /* renamed from: d */
    public final C3504d f2884d = new C3504d();

    public C0795f3(Context context) {
        this.f2881a = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
    }

    /* renamed from: c */
    public static C0795f3 m3066c(Context context) {
        if (f2880i == null) {
            synchronized (f2879h) {
                try {
                    if (f2880i == null) {
                        f2880i = new C0795f3(context);
                    }
                } finally {
                }
            }
        }
        return f2880i;
    }

    /* renamed from: a */
    public final Size m3067a() {
        Size sizeM3068b = m3068b();
        int width = sizeM3068b.getWidth() * sizeM3068b.getHeight();
        Size size = f2876e;
        if (width > size.getWidth() * size.getHeight()) {
            sizeM3068b = size;
        }
        return this.f2883c.m15481a(sizeM3068b);
    }

    /* renamed from: b */
    public final Size m3068b() {
        Point point = new Point();
        m3069d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (AbstractC19013c.m60980d(size, f2877f) && (size = this.f2884d.m15468a()) == null) {
            size = f2878g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    /* renamed from: d */
    public Display m3069d(boolean z11) {
        Display[] displays = this.f2881a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayM3070e = m3070e(displays, z11);
        if (displayM3070e == null && z11) {
            displayM3070e = m3070e(displays, false);
        }
        if (displayM3070e != null) {
            return displayM3070e;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    /* renamed from: e */
    public final Display m3070e(Display[] displayArr, boolean z11) {
        Display display = null;
        int i11 = -1;
        for (Display display2 : displayArr) {
            if (!z11 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i12 = point.x;
                int i13 = point.y;
                if (i12 * i13 > i11) {
                    display = display2;
                    i11 = i12 * i13;
                }
            }
        }
        return display;
    }

    /* renamed from: f */
    public Size m3071f() {
        if (this.f2882b != null) {
            return this.f2882b;
        }
        this.f2882b = m3067a();
        return this.f2882b;
    }

    /* renamed from: g */
    public void m3072g() {
        this.f2882b = m3067a();
    }
}
