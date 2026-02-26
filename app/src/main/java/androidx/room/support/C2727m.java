package androidx.room.support;

import android.content.Context;
import androidx.room.C2663d;
import androidx.room.InterfaceC2671e;
import androidx.room.util.AbstractC2744b;
import androidx.room.util.AbstractC2746d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3595e;
import p146d4.C13966a;

/* renamed from: androidx.room.support.m */
/* loaded from: classes3.dex */
public final class C2727m implements InterfaceC3595e, InterfaceC2671e {

    /* renamed from: a */
    public final Context f9870a;

    /* renamed from: b */
    public final String f9871b;

    /* renamed from: c */
    public final File f9872c;

    /* renamed from: d */
    public final Callable f9873d;

    /* renamed from: e */
    public final int f9874e;

    /* renamed from: f */
    public final InterfaceC3595e f9875f;

    /* renamed from: g */
    public C2663d f9876g;

    /* renamed from: h */
    public boolean f9877h;

    public C2727m(Context context, String str, File file, Callable callable, int i11, InterfaceC3595e delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f9870a = context;
        this.f9871b = str;
        this.f9872c = file;
        this.f9873d = callable;
        this.f9874e = i11;
        this.f9875f = delegate;
    }

    /* renamed from: a */
    public final void m12985a(File file, boolean z11) throws Throwable {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f9871b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.f9870a.getAssets().open(this.f9871b));
        } else if (this.f9872c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.f9872c).getChannel();
        } else {
            Callable callable = this.f9873d;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel((InputStream) callable.call());
            } catch (Exception e11) {
                throw new IOException("inputStreamCallable exception on call", e11);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f9870a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        Intrinsics.checkNotNull(channel);
        AbstractC2746d.m13027a(readableByteChannelNewChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        Intrinsics.checkNotNull(fileCreateTempFile);
        m12986b(fileCreateTempFile, z11);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    /* renamed from: b */
    public final void m12986b(File file, boolean z11) {
        C2663d c2663d = this.f9876g;
        if (c2663d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
            c2663d = null;
        }
        c2663d.getClass();
    }

    /* renamed from: c */
    public final void m12987c(C2663d databaseConfiguration) {
        Intrinsics.checkNotNullParameter(databaseConfiguration, "databaseConfiguration");
        this.f9876g = databaseConfiguration;
    }

    @Override // p050c4.InterfaceC3595e, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        getDelegate().close();
        this.f9877h = false;
    }

    /* renamed from: e */
    public final void m12988e(boolean z11) throws IOException {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.f9870a.getDatabasePath(databaseName);
        C2663d c2663d = this.f9876g;
        C2663d c2663d2 = null;
        if (c2663d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
            c2663d = null;
        }
        C13966a c13966a = new C13966a(databaseName, this.f9870a.getFilesDir(), c2663d.f9771v);
        try {
            C13966a.m49464c(c13966a, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    Intrinsics.checkNotNull(databasePath);
                    m12985a(databasePath, z11);
                    return;
                } catch (IOException e11) {
                    throw new RuntimeException("Unable to copy database file.", e11);
                }
            }
            try {
                Intrinsics.checkNotNull(databasePath);
                int iM13025h = AbstractC2744b.m13025h(databasePath);
                if (iM13025h == this.f9874e) {
                    return;
                }
                C2663d c2663d3 = this.f9876g;
                if (c2663d3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
                } else {
                    c2663d2 = c2663d3;
                }
                if (c2663d2.m12832e(iM13025h, this.f9874e)) {
                    return;
                }
                if (this.f9870a.deleteDatabase(databaseName)) {
                    try {
                        m12985a(databasePath, z11);
                        Unit unit = Unit.INSTANCE;
                    } catch (IOException unused) {
                    }
                }
            } catch (IOException unused2) {
            }
        } finally {
            c13966a.m49466d();
        }
    }

    @Override // p050c4.InterfaceC3595e
    public String getDatabaseName() {
        return getDelegate().getDatabaseName();
    }

    @Override // androidx.room.InterfaceC2671e
    public InterfaceC3595e getDelegate() {
        return this.f9875f;
    }

    @Override // p050c4.InterfaceC3595e
    /* renamed from: o1 */
    public InterfaceC3594d mo12932o1() throws IOException {
        if (!this.f9877h) {
            m12988e(true);
            this.f9877h = true;
        }
        return getDelegate().mo12932o1();
    }

    @Override // p050c4.InterfaceC3595e
    public void setWriteAheadLoggingEnabled(boolean z11) {
        getDelegate().setWriteAheadLoggingEnabled(z11);
    }
}
