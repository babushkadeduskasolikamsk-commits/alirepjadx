package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.path.C17901j;
import okio.C19778c0;

/* renamed from: okio.w */
/* loaded from: classes3.dex */
public class C19817w extends C19815u {
    @Override // okio.C19815u, okio.AbstractC19801k
    /* renamed from: c */
    public void mo63884c(C19778c0 source, C19778c0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            Files.move(source.m63767q(), target.m63767q(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e11) {
            throw new FileNotFoundException(e11.getMessage());
        }
    }

    @Override // okio.C19815u, okio.AbstractC19801k
    /* renamed from: n */
    public C19799j mo63889n(C19778c0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return m64004x(path.m63767q());
    }

    @Override // okio.C19815u
    public String toString() {
        return "NioSystemFileSystem";
    }

    /* renamed from: x */
    public final C19799j m64004x(Path nioPath) throws IOException {
        Intrinsics.checkNotNullParameter(nioPath, "nioPath");
        try {
            BasicFileAttributes attributes = Files.readAttributes(nioPath, (Class<BasicFileAttributes>) C17901j.m58061a(), LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(nioPath) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            C19778c0 c19778c0M63771f = symbolicLink != null ? C19778c0.a.m63771f(C19778c0.f58428b, symbolicLink, false, 1, null) : null;
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM64005y = fileTimeCreationTime != null ? m64005y(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM64005y2 = fileTimeLastModifiedTime != null ? m64005y(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C19799j(zIsRegularFile, zIsDirectory, c19778c0M63771f, lValueOf, lM64005y, lM64005y2, fileTimeLastAccessTime != null ? m64005y(fileTimeLastAccessTime) : null, null, 128, null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    /* renamed from: y */
    public final Long m64005y(FileTime fileTime) {
        Long lValueOf = Long.valueOf(fileTime.toMillis());
        if (lValueOf.longValue() != 0) {
            return lValueOf;
        }
        return null;
    }
}
