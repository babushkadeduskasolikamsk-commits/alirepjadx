package org.jetbrains.kotlin.konan.file;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import java.nio.file.spi.FileSystemProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.zip.ZipException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p369io.path.C17891b;
import kotlin.p369io.path.C17904m;
import kotlin.p369io.path.C17913v;
import org.jetbrains.annotations.NotNull;
import p238g3.AbstractC14711b;
import p315j$.util.function.Consumer$CC;
import p315j$.util.stream.Stream;

@Metadata(m57990d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u001e\u0010\u0005\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\tH\u0002\u001a\u0014\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b*\u00020\u0001H\u0002\u001a&\u0010\r\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\t\u001a&\u0010\r\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\t\u001a)\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u0011*\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00110\u0013¢\u0006\u0002\u0010\u0014\u001a1\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u0011*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\t2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00110\u0013¢\u0006\u0002\u0010\u0016\u001a\u0012\u0010\u0017\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001\u001a\u0016\u0010\u0019\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\tH\u0000¨\u0006\u001a"}, m57991d2 = {"file", "Lorg/jetbrains/kotlin/konan/file/File;", "Ljava/nio/file/FileSystem;", "path", "", "recursiveCopyTo", "", "destination", "resetTimeAttributes", "", "toPath", "Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "unzipTo", "destinationDirectory", "fromSubdirectory", "withZipFileSystem", "T", "action", "Lkotlin/Function1;", "(Lorg/jetbrains/kotlin/konan/file/File;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "create", "(Lorg/jetbrains/kotlin/konan/file/File;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "zipDirAs", "unixFile", "zipFileSystem", "kotlin-util-io"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nZipUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipUtil.kt\norg/jetbrains/kotlin/konan/file/ZipUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 File.kt\norg/jetbrains/kotlin/konan/file/FileKt\n*L\n1#1,115:1\n774#2:116\n865#2,2:117\n1617#2,9:119\n1869#2:128\n1870#2:130\n1626#2:131\n1#3:129\n212#4,13:132\n*S KotlinDebug\n*F\n+ 1 ZipUtil.kt\norg/jetbrains/kotlin/konan/file/ZipUtilKt\n*L\n25#1:116\n25#1:117,2\n25#1:119,9\n25#1:128\n25#1:130\n25#1:131\n25#1:129\n79#1:132,13\n*E\n"})
/* loaded from: classes6.dex */
public final class ZipUtilKt {
    @NotNull
    public static final File file(@NotNull FileSystem fileSystem, @NotNull File file) {
        Intrinsics.checkNotNullParameter(fileSystem, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        Path path = fileSystem.getPath(file.getPath(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "this.getPath(file.path)");
        return new File(path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recursiveCopyTo(File file, final File file2, final boolean z11) {
        final Path javaPath$kotlin_util_io = file.getJavaPath$kotlin_util_io();
        final Path javaPath$kotlin_util_io2 = file2.getJavaPath$kotlin_util_io();
        final FileSystem fileSystem = javaPath$kotlin_util_io2.getFileSystem();
        final Path pathNormalize = javaPath$kotlin_util_io2.normalize();
        Stream.VivifiedWrapper.convert(Files.walk(javaPath$kotlin_util_io, new FileVisitOption[0])).forEach(new Consumer() { // from class: org.jetbrains.kotlin.konan.file.ZipUtilKt.recursiveCopyTo.1
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public /* bridge */ /* synthetic */ void m56376n(Object obj) throws IOException {
                accept(C17891b.m58051a(obj));
            }

            public /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }

            public final void accept(Path path) throws IOException {
                Path pathRelativize = javaPath$kotlin_util_io.relativize(path);
                Path path2 = fileSystem.getPath(javaPath$kotlin_util_io2.toString(), pathRelativize.toString());
                if (!path2.normalize().startsWith(pathNormalize)) {
                    throw new ZipException(pathRelativize + " attempted to escape the destination directory " + file2);
                }
                if (Intrinsics.areEqual(path2, path2.getRoot())) {
                    return;
                }
                if (Files.isDirectory(path2, new LinkOption[0])) {
                    Files.createDirectories(path2, new FileAttribute[0]);
                } else {
                    Files.copy(path, path2, StandardCopyOption.REPLACE_EXISTING);
                }
                if (z11) {
                    FileTime fileTimeFromMillis = FileTime.fromMillis(0L);
                    C17904m.m58064a(Files.getFileAttributeView(path2, C17913v.m58073a(), new LinkOption[0])).setTimes(fileTimeFromMillis, fileTimeFromMillis, fileTimeFromMillis);
                }
            }
        });
    }

    public static /* synthetic */ void recursiveCopyTo$default(File file, File file2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        recursiveCopyTo(file, file2, z11);
    }

    private static final Path toPath(File file) {
        return Paths.get(file.getPath(), new String[0]);
    }

    public static final void unzipTo(@NotNull File file, @NotNull final File destinationDirectory, @NotNull final File fromSubdirectory, final boolean z11) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(destinationDirectory, "destinationDirectory");
        Intrinsics.checkNotNullParameter(fromSubdirectory, "fromSubdirectory");
        withZipFileSystem(file, new Function1<FileSystem, Unit>() { // from class: org.jetbrains.kotlin.konan.file.ZipUtilKt.unzipTo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FileSystem fileSystem) {
                invoke2(C19923b.m64126a(fileSystem));
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FileSystem it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ZipUtilKt.recursiveCopyTo(ZipUtilKt.file(it, fromSubdirectory), destinationDirectory, z11);
            }
        });
    }

    public static /* synthetic */ void unzipTo$default(File file, File file2, File file3, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            file3 = new File("/");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        unzipTo(file, file2, file3, z11);
    }

    public static final <T> T withZipFileSystem(@NotNull File file, boolean z11, @NotNull Function1<? super FileSystem, ? extends T> action) throws Exception {
        boolean z12;
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        FileSystem fileSystemZipFileSystem = zipFileSystem(file, z11);
        try {
            T tInvoke = action.invoke(fileSystemZipFileSystem);
            if (fileSystemZipFileSystem != null) {
                AbstractC14711b.m51823a(fileSystemZipFileSystem);
            }
            return tInvoke;
        } catch (Exception e11) {
            z12 = true;
            if (fileSystemZipFileSystem != null) {
                try {
                    try {
                        AbstractC14711b.m51823a(fileSystemZipFileSystem);
                    } catch (Exception unused) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (!z12 && fileSystemZipFileSystem != null) {
                        AbstractC14711b.m51823a(fileSystemZipFileSystem);
                    }
                    throw th;
                }
            }
            throw e11;
        } catch (Throwable th3) {
            th = th3;
            z12 = false;
            if (!z12) {
                AbstractC14711b.m51823a(fileSystemZipFileSystem);
            }
            throw th;
        }
    }

    public static final void zipDirAs(@NotNull final File file, @NotNull File unixFile) throws Exception {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(unixFile, "unixFile");
        withZipFileSystem(unixFile, true, new Function1<FileSystem, Unit>() { // from class: org.jetbrains.kotlin.konan.file.ZipUtilKt.zipDirAs.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FileSystem fileSystem) {
                invoke2(C19923b.m64126a(fileSystem));
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FileSystem it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ZipUtilKt.recursiveCopyTo(file, ZipUtilKt.file(it, "/"), true);
            }
        });
    }

    @NotNull
    public static final FileSystem zipFileSystem(@NotNull File file, boolean z11) throws Exception {
        FileSystem fileSystemNewFileSystem;
        Intrinsics.checkNotNullParameter(file, "<this>");
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.m57998to("create", String.valueOf(z11)));
        List<FileSystemProvider> listInstalledProviders = FileSystemProvider.installedProviders();
        Intrinsics.checkNotNullExpressionValue(listInstalledProviders, "installedProviders()");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listInstalledProviders) {
            if (Intrinsics.areEqual(C19926e.m64129a(obj).getScheme(), "jar")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                fileSystemNewFileSystem = C19926e.m64129a(it.next()).newFileSystem(toPath(file), mapHashMapOf);
            } catch (Exception e11) {
                if (!(e11 instanceof UnsupportedOperationException ? true : e11 instanceof IllegalArgumentException)) {
                    throw e11;
                }
                fileSystemNewFileSystem = null;
            }
            if (fileSystemNewFileSystem != null) {
                arrayList2.add(fileSystemNewFileSystem);
            }
        }
        return C19923b.m64126a(CollectionsKt.first((List) arrayList2));
    }

    public static /* synthetic */ FileSystem zipFileSystem$default(File file, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return zipFileSystem(file, z11);
    }

    @NotNull
    public static final File file(@NotNull FileSystem fileSystem, @NotNull String path) {
        Intrinsics.checkNotNullParameter(fileSystem, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        Path path2 = fileSystem.getPath(path, new String[0]);
        Intrinsics.checkNotNullExpressionValue(path2, "this.getPath(path)");
        return new File(path2);
    }

    public static final void unzipTo(@NotNull Path path, @NotNull Path destinationDirectory, @NotNull Path fromSubdirectory, boolean z11) {
        Intrinsics.checkNotNullParameter(path, "<this>");
        Intrinsics.checkNotNullParameter(destinationDirectory, "destinationDirectory");
        Intrinsics.checkNotNullParameter(fromSubdirectory, "fromSubdirectory");
        unzipTo(new File(path), new File(destinationDirectory), new File(fromSubdirectory), z11);
    }

    public static /* synthetic */ void unzipTo$default(Path path, Path path2, Path path3, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            path3 = Paths.get("/", new String[0]);
            Intrinsics.checkNotNullExpressionValue(path3, "get(\"/\")");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        unzipTo(path, path2, path3, z11);
    }

    public static final <T> T withZipFileSystem(@NotNull File file, @NotNull Function1<? super FileSystem, ? extends T> action) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) withZipFileSystem(file, false, action);
    }
}
