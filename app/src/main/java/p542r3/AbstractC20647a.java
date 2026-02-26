package p542r3;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.core.os.OperationCanceledException;
import androidx.core.util.AbstractC1616k;
import androidx.loader.content.ModernAsyncTask;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* renamed from: r3.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20647a extends AbstractC20649c {

    /* renamed from: i */
    public final Executor f60783i;

    /* renamed from: j */
    public volatile a f60784j;

    /* renamed from: k */
    public volatile a f60785k;

    /* renamed from: l */
    public long f60786l;

    /* renamed from: m */
    public long f60787m;

    /* renamed from: n */
    public Handler f60788n;

    /* renamed from: r3.a$a */
    public final class a extends ModernAsyncTask implements Runnable {

        /* renamed from: k */
        public final CountDownLatch f60789k = new CountDownLatch(1);

        /* renamed from: l */
        public boolean f60790l;

        public a() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: g */
        public void mo10455g(Object obj) {
            try {
                AbstractC20647a.this.m66052B(this, obj);
            } finally {
                this.f60789k.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: h */
        public void mo10456h(Object obj) {
            try {
                AbstractC20647a.this.m66053C(this, obj);
            } finally {
                this.f60789k.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public Object mo10451b(Void... voidArr) {
            try {
                return AbstractC20647a.this.m66058H();
            } catch (OperationCanceledException e11) {
                if (m10454f()) {
                    return null;
                }
                throw e11;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f60790l = false;
            AbstractC20647a.this.m66054D();
        }
    }

    public AbstractC20647a(Context context) {
        this(context, ModernAsyncTask.f7893h);
    }

    /* renamed from: B */
    public void m66052B(a aVar, Object obj) {
        mo66057G(obj);
        if (this.f60785k == aVar) {
            m66084v();
            this.f60787m = SystemClock.uptimeMillis();
            this.f60785k = null;
            m66074e();
            m66054D();
        }
    }

    /* renamed from: C */
    public void m66053C(a aVar, Object obj) {
        if (this.f60784j != aVar) {
            m66052B(aVar, obj);
            return;
        }
        if (m66077j()) {
            mo66057G(obj);
            return;
        }
        m66072c();
        this.f60787m = SystemClock.uptimeMillis();
        this.f60784j = null;
        mo66066f(obj);
    }

    /* renamed from: D */
    public void m66054D() {
        if (this.f60785k != null || this.f60784j == null) {
            return;
        }
        if (this.f60784j.f60790l) {
            this.f60784j.f60790l = false;
            this.f60788n.removeCallbacks(this.f60784j);
        }
        if (this.f60786l <= 0 || SystemClock.uptimeMillis() >= this.f60787m + this.f60786l) {
            this.f60784j.m10452c(this.f60783i, null);
        } else {
            this.f60784j.f60790l = true;
            this.f60788n.postAtTime(this.f60784j, this.f60787m + this.f60786l);
        }
    }

    /* renamed from: E */
    public boolean m66055E() {
        return this.f60785k != null;
    }

    /* renamed from: F */
    public abstract Object mo66056F();

    /* renamed from: H */
    public Object m66058H() {
        return mo66056F();
    }

    @Override // p542r3.AbstractC20649c
    /* renamed from: g */
    public void mo66059g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo66059g(str, fileDescriptor, printWriter, strArr);
        if (this.f60784j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f60784j);
            printWriter.print(" waiting=");
            printWriter.println(this.f60784j.f60790l);
        }
        if (this.f60785k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f60785k);
            printWriter.print(" waiting=");
            printWriter.println(this.f60785k.f60790l);
        }
        if (this.f60786l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            AbstractC1616k.m7175c(this.f60786l, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            AbstractC1616k.m7174b(this.f60787m, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // p542r3.AbstractC20649c
    /* renamed from: n */
    public boolean mo66060n() {
        if (this.f60784j == null) {
            return false;
        }
        if (!this.f60803d) {
            this.f60806g = true;
        }
        if (this.f60785k != null) {
            if (this.f60784j.f60790l) {
                this.f60784j.f60790l = false;
                this.f60788n.removeCallbacks(this.f60784j);
            }
            this.f60784j = null;
            return false;
        }
        if (this.f60784j.f60790l) {
            this.f60784j.f60790l = false;
            this.f60788n.removeCallbacks(this.f60784j);
            this.f60784j = null;
            return false;
        }
        boolean zM10450a = this.f60784j.m10450a(false);
        if (zM10450a) {
            this.f60785k = this.f60784j;
            mo66051A();
        }
        this.f60784j = null;
        return zM10450a;
    }

    @Override // p542r3.AbstractC20649c
    /* renamed from: p */
    public void mo66061p() {
        super.mo66061p();
        m66071b();
        this.f60784j = new a();
        m66054D();
    }

    public AbstractC20647a(Context context, Executor executor) {
        super(context);
        this.f60787m = -10000L;
        this.f60783i = executor;
    }

    /* renamed from: A */
    public void mo66051A() {
    }

    /* renamed from: G */
    public void mo66057G(Object obj) {
    }
}
