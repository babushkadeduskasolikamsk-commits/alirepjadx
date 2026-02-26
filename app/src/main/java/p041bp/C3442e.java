package p041bp;

import android.app.Activity;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.util.Constants$CounterNames;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: bp.e */
/* loaded from: classes.dex */
public final class C3442e {

    /* renamed from: a */
    public final Activity f12039a;

    /* renamed from: b */
    public final String f12040b;

    /* renamed from: c */
    public final FrameMetricsAggregator f12041c;

    /* renamed from: d */
    public Trace f12042d;

    public C3442e(Activity activity, String tag) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f12039a = activity;
        this.f12040b = activity.getClass().getSimpleName() + "-" + tag;
        this.f12041c = new FrameMetricsAggregator();
    }

    /* renamed from: a */
    public final String m15322a() {
        return "_st_" + this.f12040b;
    }

    /* renamed from: b */
    public final void m15323b() {
        this.f12041c.m6580a(this.f12039a);
        this.f12042d = FirebasePerformance.m43677f(m15322a());
    }

    /* renamed from: c */
    public final void m15324c() {
        int i11;
        int i12;
        Trace trace;
        Trace trace2;
        Trace trace3;
        SparseIntArray sparseIntArray;
        if (this.f12042d == null) {
            return;
        }
        SparseIntArray[] sparseIntArrayArrM6582c = this.f12041c.m6582c(this.f12039a);
        int i13 = 0;
        if (sparseIntArrayArrM6582c == null || (sparseIntArray = sparseIntArrayArrM6582c[0]) == null) {
            i11 = 0;
            i12 = 0;
        } else {
            int size = sparseIntArray.size();
            int i14 = 0;
            i11 = 0;
            i12 = 0;
            while (i13 < size) {
                int iKeyAt = sparseIntArray.keyAt(i13);
                int iValueAt = sparseIntArray.valueAt(i13);
                i14 += iValueAt;
                if (iKeyAt > 700) {
                    i12 += iValueAt;
                }
                if (iKeyAt > 16) {
                    i11 += iValueAt;
                }
                i13++;
            }
            i13 = i14;
        }
        if (i13 > 0 && (trace3 = this.f12042d) != null) {
            trace3.putMetric(Constants$CounterNames.FRAMES_TOTAL.toString(), i13);
        }
        if (i11 > 0 && (trace2 = this.f12042d) != null) {
            trace2.putMetric(Constants$CounterNames.FRAMES_SLOW.toString(), i11);
        }
        if (i12 > 0 && (trace = this.f12042d) != null) {
            trace.putMetric(Constants$CounterNames.FRAMES_FROZEN.toString(), i12);
        }
        Trace trace4 = this.f12042d;
        if (trace4 != null) {
            trace4.stop();
        }
    }
}
