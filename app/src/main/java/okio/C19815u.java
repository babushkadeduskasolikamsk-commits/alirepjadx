package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.u */
/* loaded from: classes3.dex */
public class C19815u extends AbstractC19801k {
    @Override // okio.AbstractC19801k
    /* renamed from: b */
    public InterfaceC19790i0 mo63883b(C19778c0 file, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z11) {
            m64002w(file);
        }
        return AbstractC19818x.m64011f(file.toFile(), true);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: c */
    public void mo63884c(C19778c0 source, C19778c0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.toFile().renameTo(target.toFile())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: g */
    public void mo63885g(C19778c0 dir, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.toFile().mkdir()) {
            return;
        }
        C19799j c19799jMo63889n = mo63889n(dir);
        if (c19799jMo63889n == null || !c19799jMo63889n.m63962f()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (z11) {
            throw new IOException(dir + " already exist.");
        }
    }

    @Override // okio.AbstractC19801k
    /* renamed from: i */
    public void mo63886i(C19778c0 path, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (z11) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // okio.AbstractC19801k
    /* renamed from: k */
    public List mo63887k(C19778c0 dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List listM64000u = m64000u(dir, true);
        Intrinsics.checkNotNull(listM64000u);
        return listM64000u;
    }

    @Override // okio.AbstractC19801k
    /* renamed from: l */
    public List mo63888l(C19778c0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return m64000u(dir, false);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: n */
    public C19799j mo63889n(C19778c0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new C19799j(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
        }
        return null;
    }

    @Override // okio.AbstractC19801k
    /* renamed from: o */
    public AbstractC19789i mo63890o(C19778c0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new C19814t(false, new RandomAccessFile(file.toFile(), "r"));
    }

    @Override // okio.AbstractC19801k
    /* renamed from: q */
    public AbstractC19789i mo63891q(C19778c0 file, boolean z11, boolean z12) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z11 && z12) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (z11) {
            m64001v(file);
        }
        if (z12) {
            m64002w(file);
        }
        return new C19814t(true, new RandomAccessFile(file.toFile(), "rw"));
    }

    @Override // okio.AbstractC19801k
    /* renamed from: s */
    public InterfaceC19790i0 mo16233s(C19778c0 file, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z11) {
            m64001v(file);
        }
        return AbstractC19819y.m64024g(file.toFile(), false, 1, null);
    }

    @Override // okio.AbstractC19801k
    /* renamed from: t */
    public InterfaceC19802k0 mo63892t(C19778c0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return AbstractC19818x.m64015j(file.toFile());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    /* renamed from: u */
    public final List m64000u(C19778c0 c19778c0, boolean z11) throws IOException {
        File file = c19778c0.toFile();
        String[] list = file.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String it : list) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                arrayList.add(c19778c0.m63764n(it));
            }
            CollectionsKt.sort(arrayList);
            return arrayList;
        }
        if (!z11) {
            return null;
        }
        if (file.exists()) {
            throw new IOException("failed to list " + c19778c0);
        }
        throw new FileNotFoundException("no such file: " + c19778c0);
    }

    /* renamed from: v */
    public final void m64001v(C19778c0 c19778c0) throws IOException {
        if (m63969j(c19778c0)) {
            throw new IOException(c19778c0 + " already exists.");
        }
    }

    /* renamed from: w */
    public final void m64002w(C19778c0 c19778c0) throws IOException {
        if (m63969j(c19778c0)) {
            return;
        }
        throw new IOException(c19778c0 + " doesn't exist.");
    }
}
