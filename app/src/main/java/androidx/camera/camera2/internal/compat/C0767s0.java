package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import java.util.HashMap;
import java.util.Map;
import p047c1.C3514n;

/* renamed from: androidx.camera.camera2.internal.compat.s0 */
/* loaded from: classes3.dex */
public class C0767s0 {

    /* renamed from: a */
    public final a f2812a;

    /* renamed from: b */
    public final C3514n f2813b;

    /* renamed from: c */
    public final Map f2814c = new HashMap();

    /* renamed from: d */
    public final Map f2815d = new HashMap();

    /* renamed from: e */
    public final Map f2816e = new HashMap();

    /* renamed from: androidx.camera.camera2.internal.compat.s0$a */
    public interface a {
        /* renamed from: a */
        StreamConfigurationMap mo2997a();

        /* renamed from: b */
        Size[] mo2998b(int i11);

        /* renamed from: c */
        int[] mo2999c();

        /* renamed from: d */
        Size[] mo3000d(int i11);
    }

    public C0767s0(StreamConfigurationMap streamConfigurationMap, C3514n c3514n) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f2812a = new C0769t0(streamConfigurationMap);
        } else {
            this.f2812a = new C0771u0(streamConfigurationMap);
        }
        this.f2813b = c3514n;
    }

    /* renamed from: e */
    public static C0767s0 m2992e(StreamConfigurationMap streamConfigurationMap, C3514n c3514n) {
        return new C0767s0(streamConfigurationMap, c3514n);
    }

    /* renamed from: a */
    public Size[] m2993a(int i11) {
        if (this.f2815d.containsKey(Integer.valueOf(i11))) {
            if (((Size[]) this.f2815d.get(Integer.valueOf(i11))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.f2815d.get(Integer.valueOf(i11))).clone();
        }
        Size[] sizeArrMo3000d = this.f2812a.mo3000d(i11);
        if (sizeArrMo3000d != null && sizeArrMo3000d.length > 0) {
            sizeArrMo3000d = this.f2813b.m15484b(sizeArrMo3000d, i11);
        }
        this.f2815d.put(Integer.valueOf(i11), sizeArrMo3000d);
        if (sizeArrMo3000d != null) {
            return (Size[]) sizeArrMo3000d.clone();
        }
        return null;
    }

    /* renamed from: b */
    public int[] m2994b() {
        int[] iArrMo2999c = this.f2812a.mo2999c();
        if (iArrMo2999c == null) {
            return null;
        }
        return (int[]) iArrMo2999c.clone();
    }

    /* renamed from: c */
    public Size[] m2995c(int i11) {
        if (this.f2814c.containsKey(Integer.valueOf(i11))) {
            if (((Size[]) this.f2814c.get(Integer.valueOf(i11))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.f2814c.get(Integer.valueOf(i11))).clone();
        }
        Size[] sizeArrMo2998b = this.f2812a.mo2998b(i11);
        if (sizeArrMo2998b != null && sizeArrMo2998b.length != 0) {
            Size[] sizeArrM15484b = this.f2813b.m15484b(sizeArrMo2998b, i11);
            this.f2814c.put(Integer.valueOf(i11), sizeArrM15484b);
            return (Size[]) sizeArrM15484b.clone();
        }
        AbstractC0967c1.m3817l("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i11);
        return sizeArrMo2998b;
    }

    /* renamed from: d */
    public StreamConfigurationMap m2996d() {
        return this.f2812a.mo2997a();
    }
}
