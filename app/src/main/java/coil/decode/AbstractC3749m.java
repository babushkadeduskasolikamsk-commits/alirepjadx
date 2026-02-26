package coil.decode;

import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;

/* renamed from: coil.decode.m */
/* loaded from: classes3.dex */
public abstract class AbstractC3749m {

    /* renamed from: a */
    public static final Set f12773a = SetsKt.setOf((Object[]) new String[]{"image/jpeg", "image/webp", "image/heic", "image/heif"});

    /* renamed from: coil.decode.m$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12774a;

        static {
            int[] iArr = new int[ExifOrientationPolicy.values().length];
            iArr[ExifOrientationPolicy.RESPECT_PERFORMANCE.ordinal()] = 1;
            iArr[ExifOrientationPolicy.IGNORE.ordinal()] = 2;
            iArr[ExifOrientationPolicy.RESPECT_ALL.ordinal()] = 3;
            f12774a = iArr;
        }
    }

    /* renamed from: a */
    public static final boolean m16161a(C3746j c3746j) {
        return c3746j.m16156a() > 0;
    }

    /* renamed from: b */
    public static final boolean m16162b(C3746j c3746j) {
        return c3746j.m16156a() == 90 || c3746j.m16156a() == 270;
    }

    /* renamed from: c */
    public static final boolean m16163c(ExifOrientationPolicy exifOrientationPolicy, String str) {
        int i11 = a.f12774a[exifOrientationPolicy.ordinal()];
        if (i11 == 1) {
            return str != null && f12773a.contains(str);
        }
        if (i11 == 2) {
            return false;
        }
        if (i11 == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
