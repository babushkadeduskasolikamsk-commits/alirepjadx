package p697w4;

import android.text.TextUtils;
import androidx.work.AbstractC2995m;
import androidx.work.InterfaceC2997o;
import androidx.work.impl.AbstractC2976u;
import androidx.work.impl.C2949e0;
import androidx.work.impl.C2970o;
import androidx.work.impl.C2989x;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.List;

/* renamed from: w4.c */
/* loaded from: classes.dex */
public class RunnableC22649c implements Runnable {

    /* renamed from: c */
    public static final String f67345c = AbstractC2995m.m14049i("EnqueueRunnable");

    /* renamed from: a */
    public final C2989x f67346a;

    /* renamed from: b */
    public final C2970o f67347b;

    public RunnableC22649c(C2989x c2989x) {
        this(c2989x, new C2970o());
    }

    /* renamed from: b */
    public static boolean m72170b(C2989x c2989x) {
        boolean zM72171c = m72171c(c2989x.m14033g(), c2989x.m14032f(), (String[]) C2989x.m14026l(c2989x).toArray(new String[0]), c2989x.m14030d(), c2989x.m14028b());
        c2989x.m14036k();
        return zM72171c;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0150  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m72171c(androidx.work.impl.C2949e0 r18, java.util.List r19, java.lang.String[] r20, java.lang.String r21, androidx.work.ExistingWorkPolicy r22) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p697w4.RunnableC22649c.m72171c(androidx.work.impl.e0, java.util.List, java.lang.String[], java.lang.String, androidx.work.ExistingWorkPolicy):boolean");
    }

    /* renamed from: e */
    public static boolean m72172e(C2989x c2989x) {
        List<C2989x> listM14031e = c2989x.m14031e();
        boolean zM72172e = false;
        if (listM14031e != null) {
            for (C2989x c2989x2 : listM14031e) {
                if (c2989x2.m14035j()) {
                    AbstractC2995m.m14047e().mo14057k(f67345c, "Already enqueued work ids (" + TextUtils.join(AVFSCacheConstants.COMMA_SEP, c2989x2.m14029c()) + ")");
                } else {
                    zM72172e |= m72172e(c2989x2);
                }
            }
        }
        return m72170b(c2989x) | zM72172e;
    }

    /* renamed from: a */
    public boolean m72173a() {
        WorkDatabase workDatabaseM13907u = this.f67346a.m14033g().m13907u();
        workDatabaseM13907u.m12638l();
        try {
            boolean zM72172e = m72172e(this.f67346a);
            workDatabaseM13907u.m12633c0();
            return zM72172e;
        } finally {
            workDatabaseM13907u.m12645u();
        }
    }

    /* renamed from: d */
    public InterfaceC2997o m72174d() {
        return this.f67347b;
    }

    /* renamed from: f */
    public void m72175f() {
        C2949e0 c2949e0M14033g = this.f67346a.m14033g();
        AbstractC2976u.m13977b(c2949e0M14033g.m13902n(), c2949e0M14033g.m13907u(), c2949e0M14033g.m13905s());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f67346a.m14034h()) {
                throw new IllegalStateException("WorkContinuation has cycles (" + this.f67346a + ")");
            }
            if (m72173a()) {
                AbstractC22659m.m72196a(this.f67346a.m14033g().m13901m(), RescheduleReceiver.class, true);
                m72175f();
            }
            this.f67347b.m13954a(InterfaceC2997o.f10881a);
        } catch (Throwable th2) {
            this.f67347b.m13954a(new InterfaceC2997o.b.a(th2));
        }
    }

    public RunnableC22649c(C2989x c2989x, C2970o c2970o) {
        this.f67346a = c2989x;
        this.f67347b = c2970o;
    }
}
