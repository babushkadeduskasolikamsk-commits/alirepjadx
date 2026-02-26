package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.os.AbstractC1597o;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.AbstractC1614i;
import androidx.emoji2.text.EmojiCompat;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import p598s2.AbstractC21384m;
import p767y2.C23109c;

/* renamed from: androidx.emoji2.text.i */
/* loaded from: classes.dex */
public class C1975i extends EmojiCompat.AbstractC1952c {

    /* renamed from: k */
    public static final a f7047k = new a();

    /* renamed from: androidx.emoji2.text.i$a */
    public static class a {
        /* renamed from: a */
        public Typeface m9291a(Context context, FontsContractCompat.C1600b c1600b) {
            return FontsContractCompat.m7104a(context, null, new FontsContractCompat.C1600b[]{c1600b});
        }

        /* renamed from: b */
        public FontsContractCompat.C1599a m9292b(Context context, C23109c c23109c) {
            return FontsContractCompat.m7105b(context, null, c23109c);
        }

        /* renamed from: c */
        public void m9293c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* renamed from: androidx.emoji2.text.i$b */
    public static class b implements EmojiCompat.InterfaceC1957h {

        /* renamed from: a */
        public final Context f7048a;

        /* renamed from: b */
        public final C23109c f7049b;

        /* renamed from: c */
        public final a f7050c;

        /* renamed from: d */
        public final Object f7051d = new Object();

        /* renamed from: e */
        public Handler f7052e;

        /* renamed from: f */
        public Executor f7053f;

        /* renamed from: g */
        public ThreadPoolExecutor f7054g;

        /* renamed from: h */
        public EmojiCompat.AbstractC1958i f7055h;

        /* renamed from: i */
        public ContentObserver f7056i;

        /* renamed from: j */
        public Runnable f7057j;

        public b(Context context, C23109c c23109c, a aVar) {
            AbstractC1614i.m7169h(context, "Context cannot be null");
            AbstractC1614i.m7169h(c23109c, "FontRequest cannot be null");
            this.f7048a = context.getApplicationContext();
            this.f7049b = c23109c;
            this.f7050c = aVar;
        }

        @Override // androidx.emoji2.text.EmojiCompat.InterfaceC1957h
        /* renamed from: a */
        public void mo9202a(EmojiCompat.AbstractC1958i abstractC1958i) {
            AbstractC1614i.m7169h(abstractC1958i, "LoaderCallback cannot be null");
            synchronized (this.f7051d) {
                this.f7055h = abstractC1958i;
            }
            m9296d();
        }

        /* renamed from: b */
        public final void m9294b() {
            synchronized (this.f7051d) {
                try {
                    this.f7055h = null;
                    ContentObserver contentObserver = this.f7056i;
                    if (contentObserver != null) {
                        this.f7050c.m9293c(this.f7048a, contentObserver);
                        this.f7056i = null;
                    }
                    Handler handler = this.f7052e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f7057j);
                    }
                    this.f7052e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f7054g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f7053f = null;
                    this.f7054g = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public void m9295c() {
            synchronized (this.f7051d) {
                try {
                    if (this.f7055h == null) {
                        return;
                    }
                    try {
                        FontsContractCompat.C1600b c1600bM9297e = m9297e();
                        int iM7113b = c1600bM9297e.m7113b();
                        if (iM7113b == 2) {
                            synchronized (this.f7051d) {
                            }
                        }
                        if (iM7113b != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iM7113b + ")");
                        }
                        try {
                            AbstractC1597o.m7098a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceM9291a = this.f7050c.m9291a(this.f7048a, c1600bM9297e);
                            ByteBuffer byteBufferM68662f = AbstractC21384m.m68662f(this.f7048a, null, c1600bM9297e.m7115d());
                            if (byteBufferM68662f == null || typefaceM9291a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            C1978l c1978lM9307b = C1978l.m9307b(typefaceM9291a, byteBufferM68662f);
                            AbstractC1597o.m7099b();
                            synchronized (this.f7051d) {
                                try {
                                    EmojiCompat.AbstractC1958i abstractC1958i = this.f7055h;
                                    if (abstractC1958i != null) {
                                        abstractC1958i.mo9197b(c1978lM9307b);
                                    }
                                } finally {
                                }
                            }
                            m9294b();
                        } catch (Throwable th2) {
                            AbstractC1597o.m7099b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f7051d) {
                            try {
                                EmojiCompat.AbstractC1958i abstractC1958i2 = this.f7055h;
                                if (abstractC1958i2 != null) {
                                    abstractC1958i2.mo9196a(th3);
                                }
                                m9294b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: d */
        public void m9296d() {
            synchronized (this.f7051d) {
                try {
                    if (this.f7055h == null) {
                        return;
                    }
                    if (this.f7053f == null) {
                        ThreadPoolExecutor threadPoolExecutorM9225b = AbstractC1965b.m9225b("emojiCompat");
                        this.f7054g = threadPoolExecutorM9225b;
                        this.f7053f = threadPoolExecutorM9225b;
                    }
                    this.f7053f.execute(new Runnable() { // from class: androidx.emoji2.text.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7058a.m9295c();
                        }
                    });
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: e */
        public final FontsContractCompat.C1600b m9297e() {
            try {
                FontsContractCompat.C1599a c1599aM9292b = this.f7050c.m9292b(this.f7048a, this.f7049b);
                if (c1599aM9292b.m7111c() == 0) {
                    FontsContractCompat.C1600b[] c1600bArrM7110b = c1599aM9292b.m7110b();
                    if (c1600bArrM7110b == null || c1600bArrM7110b.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return c1600bArrM7110b[0];
                }
                throw new RuntimeException("fetchFonts failed (" + c1599aM9292b.m7111c() + ")");
            } catch (PackageManager.NameNotFoundException e11) {
                throw new RuntimeException("provider not found", e11);
            }
        }

        /* renamed from: f */
        public void m9298f(Executor executor) {
            synchronized (this.f7051d) {
                this.f7053f = executor;
            }
        }
    }

    public C1975i(Context context, C23109c c23109c) {
        super(new b(context, c23109c, f7047k));
    }

    /* renamed from: c */
    public C1975i m9290c(Executor executor) {
        ((b) m9198a()).m9298f(executor);
        return this;
    }
}
