package p006a2;

import android.os.Build;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.encoder.InterfaceC1275e1;
import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: a2.e */
/* loaded from: classes3.dex */
public class C0069e {

    /* renamed from: a */
    public final InterfaceC1275e1 f108a;

    /* renamed from: b */
    public final Timebase f109b;

    /* renamed from: c */
    public final CameraUseInconsistentTimebaseQuirk f110c;

    /* renamed from: d */
    public long f111d = -1;

    /* renamed from: e */
    public Timebase f112e;

    /* renamed from: a2.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113a;

        static {
            int[] iArr = new int[Timebase.values().length];
            f113a = iArr;
            try {
                iArr[Timebase.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113a[Timebase.UPTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C0069e(InterfaceC1275e1 interfaceC1275e1, Timebase timebase, CameraUseInconsistentTimebaseQuirk cameraUseInconsistentTimebaseQuirk) {
        this.f108a = interfaceC1275e1;
        this.f109b = timebase;
        this.f110c = cameraUseInconsistentTimebaseQuirk;
    }

    /* renamed from: a */
    public final long m158a() {
        long j11 = LongCompanionObject.MAX_VALUE;
        long j12 = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            long jMo5172b = this.f108a.mo5172b();
            long jMo5171a = this.f108a.mo5171a();
            long jMo5172b2 = this.f108a.mo5172b();
            long j13 = jMo5172b2 - jMo5172b;
            if (i11 == 0 || j13 < j11) {
                j12 = jMo5171a - ((jMo5172b + jMo5172b2) >> 1);
                j11 = j13;
            }
        }
        return Math.max(0L, j12);
    }

    /* renamed from: b */
    public long m159b(long j11) {
        if (this.f112e == null) {
            this.f112e = m162e(j11);
        }
        int i11 = a.f113a[this.f112e.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return j11;
            }
            throw new AssertionError("Unknown timebase: " + this.f112e);
        }
        if (this.f111d == -1) {
            this.f111d = m158a();
            AbstractC0967c1.m3806a("VideoTimebaseConverter", "mUptimeToRealtimeOffsetUs = " + this.f111d);
        }
        return j11 - this.f111d;
    }

    /* renamed from: c */
    public final boolean m160c() {
        return this.f108a.mo5171a() - this.f108a.mo5172b() > 3000000;
    }

    /* renamed from: d */
    public final boolean m161d(long j11) {
        return Math.abs(j11 - this.f108a.mo5171a()) < Math.abs(j11 - this.f108a.mo5172b());
    }

    /* renamed from: e */
    public final Timebase m162e(long j11) {
        boolean z11;
        String str;
        if (this.f110c != null) {
            AbstractC0967c1.m3817l("VideoTimebaseConverter", "CameraUseInconsistentTimebaseQuirk is enabled");
            z11 = false;
        } else {
            if (!m160c()) {
                return this.f109b;
            }
            z11 = true;
        }
        Timebase timebase = m161d(j11) ? Timebase.REALTIME : Timebase.UPTIME;
        if (!z11 || timebase == this.f109b) {
            AbstractC0967c1.m3806a("VideoTimebaseConverter", "Detect input timebase = " + timebase);
            return timebase;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            str = ", SOC: " + Build.SOC_MODEL;
        } else {
            str = "";
        }
        AbstractC0967c1.m3808c("VideoTimebaseConverter", String.format("Detected camera timebase inconsistent. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, Hardware: %s, API Level: %d%s].\nCamera timebase is inconsistent. The timebase reported by the camera is %s, but the actual timebase contained in the frame is detected as %s.", Build.MANUFACTURER, Build.MODEL, Build.HARDWARE, Integer.valueOf(i11), str, this.f109b, timebase));
        return timebase;
    }
}
