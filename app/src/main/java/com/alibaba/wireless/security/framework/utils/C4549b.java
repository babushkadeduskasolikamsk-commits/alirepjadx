package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* renamed from: com.alibaba.wireless.security.framework.utils.b */
/* loaded from: classes.dex */
public class C4549b {

    /* renamed from: a */
    private FileChannel f16490a = null;

    /* renamed from: b */
    private FileLock f16491b = null;

    /* renamed from: c */
    private RandomAccessFile f16492c = null;

    /* renamed from: d */
    private File f16493d = null;

    /* renamed from: e */
    private boolean f16494e;

    /* renamed from: f */
    private String f16495f;

    public C4549b(Context context, String str) {
        this.f16494e = true;
        this.f16495f = str;
        this.f16494e = m19090c();
    }

    /* renamed from: c */
    private boolean m19090c() throws IOException {
        try {
            File file = new File(this.f16495f);
            this.f16493d = file;
            if (!file.exists()) {
                this.f16493d.createNewFile();
            }
        } catch (Exception unused) {
            File file2 = this.f16493d;
            if (file2 != null && !file2.exists()) {
                try {
                    this.f16493d.createNewFile();
                } catch (Exception unused2) {
                }
            }
        }
        File file3 = this.f16493d;
        return file3 != null && file3.exists();
    }

    /* renamed from: a */
    public boolean m19091a() throws IOException {
        if (!this.f16494e) {
            boolean zM19090c = m19090c();
            this.f16494e = zM19090c;
            if (!zM19090c) {
                return true;
            }
        }
        try {
            if (this.f16493d == null) {
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f16493d, "rw");
            this.f16492c = randomAccessFile;
            FileChannel channel = randomAccessFile.getChannel();
            this.f16490a = channel;
            this.f16491b = channel.lock();
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public boolean m19092b() throws IOException {
        boolean z11 = true;
        if (!this.f16494e) {
            return true;
        }
        try {
            FileLock fileLock = this.f16491b;
            if (fileLock != null) {
                fileLock.release();
                this.f16491b = null;
            }
        } catch (IOException unused) {
            z11 = false;
        }
        try {
            FileChannel fileChannel = this.f16490a;
            if (fileChannel != null) {
                fileChannel.close();
                this.f16490a = null;
            }
        } catch (IOException unused2) {
            z11 = false;
        }
        try {
            RandomAccessFile randomAccessFile = this.f16492c;
            if (randomAccessFile != null) {
                randomAccessFile.close();
                this.f16492c = null;
            }
            return z11;
        } catch (IOException unused3) {
            return false;
        }
    }
}
