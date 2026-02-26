package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.AbstractC1603c;
import androidx.core.provider.FontsContractCompat;

/* renamed from: androidx.core.provider.a */
/* loaded from: classes3.dex */
public class C1601a {

    /* renamed from: a */
    public final FontsContractCompat.FontRequestCallback f6247a;

    /* renamed from: b */
    public final Handler f6248b;

    /* renamed from: androidx.core.provider.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ FontsContractCompat.FontRequestCallback f6249a;

        /* renamed from: b */
        public final /* synthetic */ Typeface f6250b;

        public a(FontsContractCompat.FontRequestCallback fontRequestCallback, Typeface typeface) {
            this.f6249a = fontRequestCallback;
            this.f6250b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6249a.mo7108b(this.f6250b);
        }
    }

    /* renamed from: androidx.core.provider.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ FontsContractCompat.FontRequestCallback f6252a;

        /* renamed from: b */
        public final /* synthetic */ int f6253b;

        public b(FontsContractCompat.FontRequestCallback fontRequestCallback, int i11) {
            this.f6252a = fontRequestCallback;
            this.f6253b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6252a.mo7107a(this.f6253b);
        }
    }

    public C1601a(FontsContractCompat.FontRequestCallback fontRequestCallback, Handler handler) {
        this.f6247a = fontRequestCallback;
        this.f6248b = handler;
    }

    /* renamed from: a */
    public final void m7118a(int i11) {
        this.f6248b.post(new b(this.f6247a, i11));
    }

    /* renamed from: b */
    public void m7119b(AbstractC1603c.e eVar) {
        if (eVar.m7138a()) {
            m7120c(eVar.f6270a);
        } else {
            m7118a(eVar.f6271b);
        }
    }

    /* renamed from: c */
    public final void m7120c(Typeface typeface) {
        this.f6248b.post(new a(this.f6247a, typeface));
    }
}
