package p249gv;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.p125uc.webview.export.extension.UCCore;

/* renamed from: gv.i */
/* loaded from: classes.dex */
public final class C14971i {

    /* renamed from: a */
    public final int f44240a;

    /* renamed from: b */
    public final int f44241b;

    /* renamed from: c */
    public final Context f44242c;

    /* renamed from: d */
    public final int f44243d;

    /* renamed from: gv.i$a */
    public static final class a {

        /* renamed from: i */
        public static final int f44244i;

        /* renamed from: a */
        public final Context f44245a;

        /* renamed from: b */
        public ActivityManager f44246b;

        /* renamed from: c */
        public c f44247c;

        /* renamed from: e */
        public float f44249e;

        /* renamed from: d */
        public float f44248d = 2.0f;

        /* renamed from: f */
        public float f44250f = 0.4f;

        /* renamed from: g */
        public float f44251g = 0.33f;

        /* renamed from: h */
        public int f44252h = UCCore.VERIFY_POLICY_WITH_SHA256;

        static {
            f44244i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f44249e = f44244i;
            this.f44245a = context;
            this.f44246b = (ActivityManager) context.getSystemService("activity");
            this.f44247c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !C14971i.m52375e(this.f44246b)) {
                return;
            }
            this.f44249e = 0.0f;
        }

        /* renamed from: a */
        public C14971i m52380a() {
            return new C14971i(this);
        }
    }

    /* renamed from: gv.i$b */
    public static final class b implements c {

        /* renamed from: a */
        public final DisplayMetrics f44253a;

        public b(DisplayMetrics displayMetrics) {
            this.f44253a = displayMetrics;
        }

        @Override // p249gv.C14971i.c
        /* renamed from: a */
        public int mo52381a() {
            return this.f44253a.heightPixels;
        }

        @Override // p249gv.C14971i.c
        /* renamed from: b */
        public int mo52382b() {
            return this.f44253a.widthPixels;
        }
    }

    /* renamed from: gv.i$c */
    public interface c {
        /* renamed from: a */
        int mo52381a();

        /* renamed from: b */
        int mo52382b();
    }

    public C14971i(a aVar) {
        this.f44242c = aVar.f44245a;
        int i11 = m52375e(aVar.f44246b) ? aVar.f44252h / 2 : aVar.f44252h;
        this.f44243d = i11;
        int iM52374c = m52374c(aVar.f44246b, aVar.f44250f, aVar.f44251g);
        float fMo52382b = aVar.f44247c.mo52382b() * aVar.f44247c.mo52381a() * 4;
        int iRound = Math.round(aVar.f44249e * fMo52382b);
        int iRound2 = Math.round(fMo52382b * aVar.f44248d);
        int i12 = iM52374c - i11;
        if (iRound2 + iRound <= i12) {
            this.f44241b = iRound2;
            this.f44240a = iRound;
        } else {
            float f11 = i12;
            float f12 = aVar.f44249e;
            float f13 = aVar.f44248d;
            float f14 = f11 / (f12 + f13);
            this.f44241b = Math.round(f13 * f14);
            this.f44240a = Math.round(f14 * aVar.f44249e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            m52379f(this.f44241b);
            m52379f(this.f44240a);
            m52379f(i11);
            m52379f(iM52374c);
            aVar.f44246b.getMemoryClass();
            m52375e(aVar.f44246b);
        }
    }

    /* renamed from: c */
    public static int m52374c(ActivityManager activityManager, float f11, float f12) {
        float memoryClass = activityManager.getMemoryClass() * UCCore.VERIFY_POLICY_WITH_MD5;
        if (m52375e(activityManager)) {
            f11 = f12;
        }
        return Math.round(memoryClass * f11);
    }

    /* renamed from: e */
    public static boolean m52375e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    /* renamed from: a */
    public int m52376a() {
        return this.f44243d;
    }

    /* renamed from: b */
    public int m52377b() {
        return this.f44240a;
    }

    /* renamed from: d */
    public int m52378d() {
        return this.f44241b;
    }

    /* renamed from: f */
    public final String m52379f(int i11) {
        return Formatter.formatFileSize(this.f44242c, i11);
    }
}
