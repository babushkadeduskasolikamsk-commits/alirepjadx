package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p305io.FileUtils;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* renamed from: io.appmetrica.analytics.impl.S9 */
/* loaded from: classes6.dex */
public final class C15934S9 {

    /* renamed from: a */
    public final File f46807a;

    /* renamed from: b */
    public FileLock f46808b;

    /* renamed from: c */
    public RandomAccessFile f46809c;

    /* renamed from: d */
    public FileChannel f46810d;

    /* renamed from: e */
    public int f46811e;

    public C15934S9(Context context, String str) {
        this(m54223a(context, str));
    }

    /* renamed from: a */
    public final synchronized void m54224a() {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f46807a, "rw");
            this.f46809c = randomAccessFile;
            FileChannel channel = randomAccessFile.getChannel();
            this.f46810d = channel;
            if (this.f46811e == 0) {
                this.f46808b = channel.lock();
            }
            this.f46811e++;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public final synchronized void m54225b() {
        try {
            this.f46807a.getAbsolutePath();
            int i11 = this.f46811e - 1;
            this.f46811e = i11;
            if (i11 == 0) {
                AbstractC15545Ca.m53709a(this.f46808b);
            }
            AbstractC16391kn.m55071a((Closeable) this.f46809c);
            AbstractC16391kn.m55071a((Closeable) this.f46810d);
            this.f46809c = null;
            this.f46808b = null;
            this.f46810d = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C15934S9(String str) {
        this(FileUtils.getFileFromPath(str + ".lock"));
    }

    public C15934S9(File file) {
        this.f46811e = 0;
        this.f46807a = file;
    }

    /* renamed from: a */
    public static File m54223a(Context context, String str) {
        File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(context, str + ".lock");
        if (fileFromSdkStorage != null) {
            return fileFromSdkStorage;
        }
        throw new IllegalStateException("Cannot create lock file");
    }
}
