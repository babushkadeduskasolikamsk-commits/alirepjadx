package s40;

import android.app.Activity;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.Fragment;
import com.google.firebase.perf.util.C12202e;
import java.util.HashMap;
import java.util.Map;
import w40.C22673a;
import x40.AbstractC22912f;

/* renamed from: s40.d */
/* loaded from: classes.dex */
public class C21427d {

    /* renamed from: e */
    public static final C22673a f63439e = C22673a.m72213e();

    /* renamed from: a */
    public final Activity f63440a;

    /* renamed from: b */
    public final FrameMetricsAggregator f63441b;

    /* renamed from: c */
    public final Map f63442c;

    /* renamed from: d */
    public boolean f63443d;

    public C21427d(Activity activity) {
        this(activity, new FrameMetricsAggregator(), new HashMap());
    }

    /* renamed from: a */
    public static boolean m68785a() {
        return true;
    }

    /* renamed from: b */
    public final C12202e m68786b() {
        if (!this.f63443d) {
            f63439e.m72214a("No recording has been started.");
            return C12202e.m43877a();
        }
        SparseIntArray[] sparseIntArrayArrM6581b = this.f63441b.m6581b();
        if (sparseIntArrayArrM6581b == null) {
            f63439e.m72214a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return C12202e.m43877a();
        }
        if (sparseIntArrayArrM6581b[0] != null) {
            return C12202e.m43879e(AbstractC22912f.m72566a(sparseIntArrayArrM6581b));
        }
        f63439e.m72214a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
        return C12202e.m43877a();
    }

    /* renamed from: c */
    public void m68787c() {
        if (this.f63443d) {
            f63439e.m72215b("FrameMetricsAggregator is already recording %s", this.f63440a.getClass().getSimpleName());
        } else {
            this.f63441b.m6580a(this.f63440a);
            this.f63443d = true;
        }
    }

    /* renamed from: d */
    public void m68788d(Fragment fragment) {
        if (!this.f63443d) {
            f63439e.m72214a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        if (this.f63442c.containsKey(fragment)) {
            f63439e.m72215b("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
            return;
        }
        C12202e c12202eM68786b = m68786b();
        if (c12202eM68786b.m43881d()) {
            this.f63442c.put(fragment, (AbstractC22912f.a) c12202eM68786b.m43880c());
        } else {
            f63439e.m72215b("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        }
    }

    /* renamed from: e */
    public C12202e m68789e() {
        if (!this.f63443d) {
            f63439e.m72214a("Cannot stop because no recording was started");
            return C12202e.m43877a();
        }
        if (!this.f63442c.isEmpty()) {
            f63439e.m72214a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
            this.f63442c.clear();
        }
        C12202e c12202eM68786b = m68786b();
        try {
            this.f63441b.m6582c(this.f63440a);
        } catch (IllegalArgumentException | NullPointerException e11) {
            if ((e11 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                throw e11;
            }
            f63439e.m72223k("View not hardware accelerated. Unable to collect FrameMetrics. %s", e11.toString());
            c12202eM68786b = C12202e.m43877a();
        }
        this.f63441b.m6583d();
        this.f63443d = false;
        return c12202eM68786b;
    }

    /* renamed from: f */
    public C12202e m68790f(Fragment fragment) {
        if (!this.f63443d) {
            f63439e.m72214a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            return C12202e.m43877a();
        }
        if (!this.f63442c.containsKey(fragment)) {
            f63439e.m72215b("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
            return C12202e.m43877a();
        }
        AbstractC22912f.a aVar = (AbstractC22912f.a) this.f63442c.remove(fragment);
        C12202e c12202eM68786b = m68786b();
        if (c12202eM68786b.m43881d()) {
            return C12202e.m43879e(((AbstractC22912f.a) c12202eM68786b.m43880c()).m72567a(aVar));
        }
        f63439e.m72215b("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        return C12202e.m43877a();
    }

    public C21427d(Activity activity, FrameMetricsAggregator frameMetricsAggregator, Map map) {
        this.f63443d = false;
        this.f63440a = activity;
        this.f63441b = frameMetricsAggregator;
        this.f63442c = map;
    }
}
