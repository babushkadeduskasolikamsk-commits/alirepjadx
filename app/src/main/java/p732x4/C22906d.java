package p732x4;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p697w4.C22662p;

/* renamed from: x4.d */
/* loaded from: classes.dex */
public class C22906d implements InterfaceC22905c {

    /* renamed from: a */
    public final C22662p f67813a;

    /* renamed from: b */
    public final Handler f67814b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public final Executor f67815c = new a();

    /* renamed from: x4.d$a */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C22906d.this.f67814b.post(runnable);
        }
    }

    public C22906d(Executor executor) {
        this.f67813a = new C22662p(executor);
    }

    @Override // p732x4.InterfaceC22905c
    /* renamed from: a */
    public Executor mo72562a() {
        return this.f67815c;
    }

    @Override // p732x4.InterfaceC22905c
    /* renamed from: c */
    public /* synthetic */ void mo72564c(Runnable runnable) {
        AbstractC22904b.m72561a(this, runnable);
    }

    @Override // p732x4.InterfaceC22905c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C22662p mo72563b() {
        return this.f67813a;
    }
}
