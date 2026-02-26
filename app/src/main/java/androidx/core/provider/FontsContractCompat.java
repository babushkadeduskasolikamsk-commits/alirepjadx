package androidx.core.provider;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p598s2.AbstractC21377f;
import p767y2.C23109c;

/* loaded from: classes.dex */
public abstract class FontsContractCompat {

    /* loaded from: classes3.dex */
    public static class FontRequestCallback {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface FontRequestFailReason {
        }

        /* renamed from: a */
        public abstract void mo7107a(int i11);

        /* renamed from: b */
        public abstract void mo7108b(Typeface typeface);
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$a */
    public static class C1599a {

        /* renamed from: a */
        public final int f6240a;

        /* renamed from: b */
        public final C1600b[] f6241b;

        public C1599a(int i11, C1600b[] c1600bArr) {
            this.f6240a = i11;
            this.f6241b = c1600bArr;
        }

        /* renamed from: a */
        public static C1599a m7109a(int i11, C1600b[] c1600bArr) {
            return new C1599a(i11, c1600bArr);
        }

        /* renamed from: b */
        public C1600b[] m7110b() {
            return this.f6241b;
        }

        /* renamed from: c */
        public int m7111c() {
            return this.f6240a;
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$b */
    public static class C1600b {

        /* renamed from: a */
        public final Uri f6242a;

        /* renamed from: b */
        public final int f6243b;

        /* renamed from: c */
        public final int f6244c;

        /* renamed from: d */
        public final boolean f6245d;

        /* renamed from: e */
        public final int f6246e;

        public C1600b(Uri uri, int i11, int i12, boolean z11, int i13) {
            this.f6242a = (Uri) AbstractC1614i.m7168g(uri);
            this.f6243b = i11;
            this.f6244c = i12;
            this.f6245d = z11;
            this.f6246e = i13;
        }

        /* renamed from: a */
        public static C1600b m7112a(Uri uri, int i11, int i12, boolean z11, int i13) {
            return new C1600b(uri, i11, i12, z11, i13);
        }

        /* renamed from: b */
        public int m7113b() {
            return this.f6246e;
        }

        /* renamed from: c */
        public int m7114c() {
            return this.f6243b;
        }

        /* renamed from: d */
        public Uri m7115d() {
            return this.f6242a;
        }

        /* renamed from: e */
        public int m7116e() {
            return this.f6244c;
        }

        /* renamed from: f */
        public boolean m7117f() {
            return this.f6245d;
        }
    }

    /* renamed from: a */
    public static Typeface m7104a(Context context, CancellationSignal cancellationSignal, C1600b[] c1600bArr) {
        return AbstractC21377f.m68615b(context, cancellationSignal, c1600bArr, 0);
    }

    /* renamed from: b */
    public static C1599a m7105b(Context context, CancellationSignal cancellationSignal, C23109c c23109c) {
        return AbstractC1602b.m7125e(context, c23109c, cancellationSignal);
    }

    /* renamed from: c */
    public static Typeface m7106c(Context context, C23109c c23109c, int i11, boolean z11, int i12, Handler handler, FontRequestCallback fontRequestCallback) {
        C1601a c1601a = new C1601a(fontRequestCallback, handler);
        return z11 ? AbstractC1603c.m7133e(context, c23109c, c1601a, i11, i12) : AbstractC1603c.m7132d(context, c23109c, i11, null, c1601a);
    }
}
