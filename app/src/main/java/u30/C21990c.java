package u30;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import t30.C21734g;

/* renamed from: u30.c */
/* loaded from: classes.dex */
public class C21990c implements InterfaceC21989b, InterfaceC21988a {

    /* renamed from: a */
    public final C21992e f65449a;

    /* renamed from: b */
    public final int f65450b;

    /* renamed from: c */
    public final TimeUnit f65451c;

    /* renamed from: e */
    public CountDownLatch f65453e;

    /* renamed from: d */
    public final Object f65452d = new Object();

    /* renamed from: f */
    public boolean f65454f = false;

    public C21990c(C21992e c21992e, int i11, TimeUnit timeUnit) {
        this.f65449a = c21992e;
        this.f65450b = i11;
        this.f65451c = timeUnit;
    }

    @Override // u30.InterfaceC21988a
    /* renamed from: a */
    public void mo68724a(String str, Bundle bundle) {
        synchronized (this.f65452d) {
            try {
                C21734g.m69545f().m69553i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f65453e = new CountDownLatch(1);
                this.f65454f = false;
                this.f65449a.mo68724a(str, bundle);
                C21734g.m69545f().m69553i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f65453e.await(this.f65450b, this.f65451c)) {
                        this.f65454f = true;
                        C21734g.m69545f().m69553i("App exception callback received from Analytics listener.");
                    } else {
                        C21734g.m69545f().m69555k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    C21734g.m69545f().m69549d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f65453e = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // u30.InterfaceC21989b
    public void onEvent(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f65453e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
