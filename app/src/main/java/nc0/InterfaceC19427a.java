package nc0;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19818x;
import okio.AbstractC19819y;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;

/* renamed from: nc0.a */
/* loaded from: classes3.dex */
public interface InterfaceC19427a {

    /* renamed from: b */
    public static final a f57042b = new a(null);

    /* renamed from: a */
    public static final InterfaceC19427a f57041a = new a.C23794a();

    /* renamed from: nc0.a$a */
    public static final class a {

        /* renamed from: nc0.a$a$a, reason: collision with other inner class name */
        public static final class C23794a implements InterfaceC19427a {
            @Override // nc0.InterfaceC19427a
            /* renamed from: a */
            public void mo62316a(File directory) throws IOException {
                Intrinsics.checkNotNullParameter(directory, "directory");
                File[] fileArrListFiles = directory.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException("not a readable directory: " + directory);
                }
                for (File file : fileArrListFiles) {
                    Intrinsics.checkNotNullExpressionValue(file, "file");
                    if (file.isDirectory()) {
                        mo62316a(file);
                    }
                    if (!file.delete()) {
                        throw new IOException("failed to delete " + file);
                    }
                }
            }

            @Override // nc0.InterfaceC19427a
            /* renamed from: b */
            public boolean mo62317b(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return file.exists();
            }

            @Override // nc0.InterfaceC19427a
            /* renamed from: c */
            public InterfaceC19790i0 mo62318c(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                try {
                    return AbstractC19818x.m64006a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return AbstractC19818x.m64006a(file);
                }
            }

            @Override // nc0.InterfaceC19427a
            /* renamed from: d */
            public long mo62319d(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return file.length();
            }

            @Override // nc0.InterfaceC19427a
            /* renamed from: e */
            public InterfaceC19802k0 mo62320e(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return AbstractC19818x.m64015j(file);
            }

            @Override // nc0.InterfaceC19427a
            /* renamed from: f */
            public InterfaceC19790i0 mo62321f(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                try {
                    return AbstractC19819y.m64024g(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return AbstractC19819y.m64024g(file, false, 1, null);
                }
            }

            @Override // nc0.InterfaceC19427a
            /* renamed from: g */
            public void mo62322g(File from, File to2) throws IOException {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to2, "to");
                mo62323h(to2);
                if (from.renameTo(to2)) {
                    return;
                }
                throw new IOException("failed to rename " + from + " to " + to2);
            }

            @Override // nc0.InterfaceC19427a
            /* renamed from: h */
            public void mo62323h(File file) throws IOException {
                Intrinsics.checkNotNullParameter(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: a */
    void mo62316a(File file);

    /* renamed from: b */
    boolean mo62317b(File file);

    /* renamed from: c */
    InterfaceC19790i0 mo62318c(File file);

    /* renamed from: d */
    long mo62319d(File file);

    /* renamed from: e */
    InterfaceC19802k0 mo62320e(File file);

    /* renamed from: f */
    InterfaceC19790i0 mo62321f(File file);

    /* renamed from: g */
    void mo62322g(File file, File file2);

    /* renamed from: h */
    void mo62323h(File file);
}
