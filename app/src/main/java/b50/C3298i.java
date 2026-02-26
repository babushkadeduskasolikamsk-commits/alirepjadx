package b50;

import android.app.ActivityManager;
import android.content.Context;
import com.google.firebase.perf.util.AbstractC12208k;
import com.google.firebase.perf.util.StorageUnit;
import w40.C22673a;

/* renamed from: b50.i */
/* loaded from: classes.dex */
public class C3298i {

    /* renamed from: e */
    public static final C22673a f11720e = C22673a.m72213e();

    /* renamed from: a */
    public final Runtime f11721a;

    /* renamed from: b */
    public final ActivityManager f11722b;

    /* renamed from: c */
    public final ActivityManager.MemoryInfo f11723c;

    /* renamed from: d */
    public final Context f11724d;

    public C3298i(Context context) {
        this(Runtime.getRuntime(), context);
    }

    /* renamed from: a */
    public int m14954a() {
        return AbstractC12208k.m43889c(StorageUnit.BYTES.toKilobytes(this.f11723c.totalMem));
    }

    /* renamed from: b */
    public int m14955b() {
        return AbstractC12208k.m43889c(StorageUnit.BYTES.toKilobytes(this.f11721a.maxMemory()));
    }

    /* renamed from: c */
    public int m14956c() {
        return AbstractC12208k.m43889c(StorageUnit.MEGABYTES.toKilobytes(this.f11722b.getMemoryClass()));
    }

    public C3298i(Runtime runtime, Context context) {
        this.f11721a = runtime;
        this.f11724d = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f11722b = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.f11723c = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
    }
}
