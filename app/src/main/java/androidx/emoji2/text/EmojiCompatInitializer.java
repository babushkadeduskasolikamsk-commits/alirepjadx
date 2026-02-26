package androidx.emoji2.text;

import android.content.Context;
import androidx.core.os.AbstractC1597o;
import androidx.emoji2.text.EmojiCompat;
import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import androidx.view.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import p177e4.C14141a;
import p177e4.InterfaceC14142b;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC14142b {

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$a */
    public static class C1961a extends EmojiCompat.AbstractC1952c {
        public C1961a(Context context) {
            super(new C1962b(context));
            m9199b(1);
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$b */
    public static class C1962b implements EmojiCompat.InterfaceC1957h {

        /* renamed from: a */
        public final Context f7005a;

        /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$b$a */
        public class a extends EmojiCompat.AbstractC1958i {

            /* renamed from: a */
            public final /* synthetic */ EmojiCompat.AbstractC1958i f7006a;

            /* renamed from: b */
            public final /* synthetic */ ThreadPoolExecutor f7007b;

            public a(EmojiCompat.AbstractC1958i abstractC1958i, ThreadPoolExecutor threadPoolExecutor) {
                this.f7006a = abstractC1958i;
                this.f7007b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.EmojiCompat.AbstractC1958i
            /* renamed from: a */
            public void mo9196a(Throwable th2) {
                try {
                    this.f7006a.mo9196a(th2);
                } finally {
                    this.f7007b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.EmojiCompat.AbstractC1958i
            /* renamed from: b */
            public void mo9197b(C1978l c1978l) {
                try {
                    this.f7006a.mo9197b(c1978l);
                } finally {
                    this.f7007b.shutdown();
                }
            }
        }

        public C1962b(Context context) {
            this.f7005a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.EmojiCompat.InterfaceC1957h
        /* renamed from: a */
        public void mo9202a(final EmojiCompat.AbstractC1958i abstractC1958i) {
            final ThreadPoolExecutor threadPoolExecutorM9225b = AbstractC1965b.m9225b("EmojiCompatInitializer");
            threadPoolExecutorM9225b.execute(new Runnable() { // from class: androidx.emoji2.text.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7017a.m9210c(abstractC1958i, threadPoolExecutorM9225b);
                }
            });
        }

        /* renamed from: c */
        public void m9210c(EmojiCompat.AbstractC1958i abstractC1958i, ThreadPoolExecutor threadPoolExecutor) {
            try {
                C1975i c1975iM9228a = AbstractC1966c.m9228a(this.f7005a);
                if (c1975iM9228a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                c1975iM9228a.m9290c(threadPoolExecutor);
                c1975iM9228a.m9198a().mo9202a(new a(abstractC1958i, threadPoolExecutor));
            } catch (Throwable th2) {
                abstractC1958i.mo9196a(th2);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$c */
    public static class RunnableC1963c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC1597o.m7098a("EmojiCompat.EmojiCompatInitializer.run");
                if (EmojiCompat.m9176i()) {
                    EmojiCompat.m9172c().m9181l();
                }
            } finally {
                AbstractC1597o.m7099b();
            }
        }
    }

    @Override // p177e4.InterfaceC14142b
    /* renamed from: b */
    public List mo9204b() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p177e4.InterfaceC14142b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean mo9203a(Context context) {
        EmojiCompat.m9175h(new C1961a(context));
        m9206d(context);
        return Boolean.TRUE;
    }

    /* renamed from: d */
    public void m9206d(Context context) {
        final Lifecycle lifecycleMo1133U1 = ((InterfaceC2178v) C14141a.m50063e(context).m50068f(ProcessLifecycleInitializer.class)).mo1133U1();
        lifecycleMo1133U1.mo10257a(new InterfaceC2152i() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.view.InterfaceC2152i
            /* renamed from: b */
            public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10350a(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10351b(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10352c(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public void onResume(InterfaceC2178v interfaceC2178v) {
                EmojiCompatInitializer.this.m9207e();
                lifecycleMo1133U1.mo10260d(this);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onStart(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10354e(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onStop(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10355f(this, interfaceC2178v);
            }
        });
    }

    /* renamed from: e */
    public void m9207e() {
        AbstractC1965b.m9226c().postDelayed(new RunnableC1963c(), 500L);
    }
}
