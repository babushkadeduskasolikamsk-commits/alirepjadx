package com.google.android.gms.internal.mlkit_common;

import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.mlkit_common.bd */
/* loaded from: classes5.dex */
public final class C9674bd {

    /* renamed from: a */
    public final long f29590a;

    /* renamed from: b */
    public final long f29591b;

    /* renamed from: c */
    public final boolean f29592c;

    public C9674bd(long j11, long j12, boolean z11) {
        this.f29590a = j11;
        this.f29591b = j12;
        this.f29592c = z11;
    }

    /* renamed from: a */
    public static C9674bd m36293a(final FileDescriptor fileDescriptor) {
        StructStat structStat = (StructStat) m36295c(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.r8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Os.fstat(fileDescriptor);
            }
        });
        return new C9674bd(structStat.st_dev, structStat.st_ino, OsConstants.S_ISLNK(structStat.st_mode));
    }

    /* renamed from: b */
    public static C9674bd m36294b(final String str) {
        StructStat structStat = (StructStat) m36295c(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.t7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Os.lstat(str);
            }
        });
        return new C9674bd(structStat.st_dev, structStat.st_ino, OsConstants.S_ISLNK(structStat.st_mode));
    }

    /* renamed from: c */
    public static Object m36295c(Callable callable) throws IOException {
        try {
            return callable.call();
        } catch (Throwable th2) {
            throw new IOException(th2);
        }
    }
}
