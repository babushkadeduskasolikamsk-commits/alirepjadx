package coil.util;

import android.graphics.Bitmap;
import android.os.Build;
import coil.size.AbstractC3809c;
import coil.size.Scale;
import kotlin.NoWhenBranchMatchedException;
import okio.ByteString;
import okio.InterfaceC19785g;

/* renamed from: coil.util.i */
/* loaded from: classes3.dex */
public abstract class AbstractC3825i {

    /* renamed from: coil.util.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13109a;

        static {
            int[] iArr = new int[Scale.values().length];
            iArr[Scale.FILL.ordinal()] = 1;
            iArr[Scale.FIT.ordinal()] = 2;
            f13109a = iArr;
        }
    }

    /* renamed from: a */
    public static final long m16526a(InterfaceC19785g interfaceC19785g, ByteString byteString, long j11, long j12) {
        if (byteString.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        byte b11 = byteString.getByte(0);
        long size = j12 - byteString.size();
        long j13 = j11;
        while (j13 < size) {
            InterfaceC19785g interfaceC19785g2 = interfaceC19785g;
            long jMo63794O = interfaceC19785g2.mo63794O(b11, j13, size);
            if (jMo63794O == -1 || interfaceC19785g2.mo63820h0(jMo63794O, byteString)) {
                return jMo63794O;
            }
            j13 = jMo63794O + 1;
            interfaceC19785g = interfaceC19785g2;
        }
        return -1L;
    }

    /* renamed from: b */
    public static final boolean m16527b(Bitmap.Config config) {
        return Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
    }

    /* renamed from: c */
    public static final float m16528c(AbstractC3809c abstractC3809c, Scale scale) {
        if (abstractC3809c instanceof AbstractC3809c.a) {
            return ((AbstractC3809c.a) abstractC3809c).f13091a;
        }
        int i11 = a.f13109a[scale.ordinal()];
        if (i11 == 1) {
            return Float.MIN_VALUE;
        }
        if (i11 == 2) {
            return Float.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d */
    public static final Bitmap.Config m16529d(Bitmap.Config config) {
        return (config == null || m16527b(config)) ? Bitmap.Config.ARGB_8888 : config;
    }
}
