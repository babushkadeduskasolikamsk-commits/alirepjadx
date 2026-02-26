package p005a1;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.DynamicRange;
import androidx.core.util.AbstractC1614i;
import java.util.Set;

/* renamed from: a1.f */
/* loaded from: classes3.dex */
public final class C0046f {

    /* renamed from: a */
    public final a f68a;

    /* renamed from: a1.f$a */
    public interface a {
        /* renamed from: a */
        DynamicRangeProfiles mo99a();

        /* renamed from: b */
        Set mo100b();

        /* renamed from: c */
        Set mo101c(DynamicRange dynamicRange);
    }

    public C0046f(a aVar) {
        this.f68a = aVar;
    }

    /* renamed from: a */
    public static C0046f m94a(C0776z c0776z) {
        C0046f c0046fM95e = Build.VERSION.SDK_INT >= 33 ? m95e(C0045e.m93a(c0776z.m3007a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return c0046fM95e == null ? C0048h.f70a : c0046fM95e;
    }

    /* renamed from: e */
    public static C0046f m95e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        AbstractC1614i.m7171j(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new C0046f(new C0047g(dynamicRangeProfiles));
    }

    /* renamed from: b */
    public Set m96b(DynamicRange dynamicRange) {
        return this.f68a.mo101c(dynamicRange);
    }

    /* renamed from: c */
    public Set m97c() {
        return this.f68a.mo100b();
    }

    /* renamed from: d */
    public DynamicRangeProfiles m98d() {
        AbstractC1614i.m7171j(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f68a.mo99a();
    }
}
