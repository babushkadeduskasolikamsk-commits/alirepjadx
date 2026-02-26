package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class FrameMetricsAggregator {

    /* renamed from: a */
    public final C1507b f5944a;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface MetricType {
    }

    /* renamed from: androidx.core.app.FrameMetricsAggregator$a */
    public static class C1506a extends C1507b {

        /* renamed from: e */
        public static HandlerThread f5945e;

        /* renamed from: f */
        public static Handler f5946f;

        /* renamed from: a */
        public int f5947a;

        /* renamed from: b */
        public SparseIntArray[] f5948b = new SparseIntArray[9];

        /* renamed from: c */
        public final ArrayList f5949c = new ArrayList();

        /* renamed from: d */
        public Window.OnFrameMetricsAvailableListener f5950d = new a();

        /* renamed from: androidx.core.app.FrameMetricsAggregator$a$a */
        public class a implements Window.OnFrameMetricsAvailableListener {
            public a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i11) {
                C1506a c1506a = C1506a.this;
                if ((c1506a.f5947a & 1) != 0) {
                    c1506a.m6588e(c1506a.f5948b[0], frameMetrics.getMetric(8));
                }
                C1506a c1506a2 = C1506a.this;
                if ((c1506a2.f5947a & 2) != 0) {
                    c1506a2.m6588e(c1506a2.f5948b[1], frameMetrics.getMetric(1));
                }
                C1506a c1506a3 = C1506a.this;
                if ((c1506a3.f5947a & 4) != 0) {
                    c1506a3.m6588e(c1506a3.f5948b[2], frameMetrics.getMetric(3));
                }
                C1506a c1506a4 = C1506a.this;
                if ((c1506a4.f5947a & 8) != 0) {
                    c1506a4.m6588e(c1506a4.f5948b[3], frameMetrics.getMetric(4));
                }
                C1506a c1506a5 = C1506a.this;
                if ((c1506a5.f5947a & 16) != 0) {
                    c1506a5.m6588e(c1506a5.f5948b[4], frameMetrics.getMetric(5));
                }
                C1506a c1506a6 = C1506a.this;
                if ((c1506a6.f5947a & 64) != 0) {
                    c1506a6.m6588e(c1506a6.f5948b[6], frameMetrics.getMetric(7));
                }
                C1506a c1506a7 = C1506a.this;
                if ((c1506a7.f5947a & 32) != 0) {
                    c1506a7.m6588e(c1506a7.f5948b[5], frameMetrics.getMetric(6));
                }
                C1506a c1506a8 = C1506a.this;
                if ((c1506a8.f5947a & 128) != 0) {
                    c1506a8.m6588e(c1506a8.f5948b[7], frameMetrics.getMetric(0));
                }
                C1506a c1506a9 = C1506a.this;
                if ((c1506a9.f5947a & 256) != 0) {
                    c1506a9.m6588e(c1506a9.f5948b[8], frameMetrics.getMetric(2));
                }
            }
        }

        public C1506a(int i11) {
            this.f5947a = i11;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C1507b
        /* renamed from: a */
        public void mo6584a(Activity activity) {
            if (f5945e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f5945e = handlerThread;
                handlerThread.start();
                f5946f = new Handler(f5945e.getLooper());
            }
            for (int i11 = 0; i11 <= 8; i11++) {
                SparseIntArray[] sparseIntArrayArr = this.f5948b;
                if (sparseIntArrayArr[i11] == null && (this.f5947a & (1 << i11)) != 0) {
                    sparseIntArrayArr[i11] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f5950d, f5946f);
            this.f5949c.add(new WeakReference(activity));
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C1507b
        /* renamed from: b */
        public SparseIntArray[] mo6585b() {
            return this.f5948b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C1507b
        /* renamed from: c */
        public SparseIntArray[] mo6586c(Activity activity) {
            Iterator it = this.f5949c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() == activity) {
                    this.f5949c.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f5950d);
            return this.f5948b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C1507b
        /* renamed from: d */
        public SparseIntArray[] mo6587d() {
            SparseIntArray[] sparseIntArrayArr = this.f5948b;
            this.f5948b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        /* renamed from: e */
        public void m6588e(SparseIntArray sparseIntArray, long j11) {
            if (sparseIntArray != null) {
                int i11 = (int) ((500000 + j11) / 1000000);
                if (j11 >= 0) {
                    sparseIntArray.put(i11, sparseIntArray.get(i11) + 1);
                }
            }
        }
    }

    /* renamed from: androidx.core.app.FrameMetricsAggregator$b */
    public static class C1507b {
        /* renamed from: a */
        public void mo6584a(Activity activity) {
        }

        /* renamed from: b */
        public SparseIntArray[] mo6585b() {
            return null;
        }

        /* renamed from: c */
        public SparseIntArray[] mo6586c(Activity activity) {
            return null;
        }

        /* renamed from: d */
        public SparseIntArray[] mo6587d() {
            return null;
        }
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    /* renamed from: a */
    public void m6580a(Activity activity) {
        this.f5944a.mo6584a(activity);
    }

    /* renamed from: b */
    public SparseIntArray[] m6581b() {
        return this.f5944a.mo6585b();
    }

    /* renamed from: c */
    public SparseIntArray[] m6582c(Activity activity) {
        return this.f5944a.mo6586c(activity);
    }

    /* renamed from: d */
    public SparseIntArray[] m6583d() {
        return this.f5944a.mo6587d();
    }

    public FrameMetricsAggregator(int i11) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f5944a = new C1506a(i11);
        } else {
            this.f5944a = new C1507b();
        }
    }
}
