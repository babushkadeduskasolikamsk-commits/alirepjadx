package org.jetbrains.kotlin.konan.file;

import java.nio.file.FileSystem;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\fJ/\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u0002H\u000e0\u0012H\u0016¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0015"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/file/ZipFileSystemCacheableAccessor;", "Lorg/jetbrains/kotlin/konan/file/ZipFileSystemAccessor;", "cacheLimit", "", "(I)V", "initialCapacity", "loadFactor", "", "openedFileSystems", "org/jetbrains/kotlin/konan/file/ZipFileSystemCacheableAccessor$openedFileSystems$1", "Lorg/jetbrains/kotlin/konan/file/ZipFileSystemCacheableAccessor$openedFileSystems$1;", "reset", "", "withZipFileSystem", "T", "zipFile", "Lorg/jetbrains/kotlin/konan/file/File;", "action", "Lkotlin/Function1;", "Ljava/nio/file/FileSystem;", "(Lorg/jetbrains/kotlin/konan/file/File;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlin-util-io"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nZipFileSystemAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFileSystemAccessor.kt\norg/jetbrains/kotlin/konan/file/ZipFileSystemCacheableAccessor\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,55:1\n384#2,7:56\n*S KotlinDebug\n*F\n+ 1 ZipFileSystemAccessor.kt\norg/jetbrains/kotlin/konan/file/ZipFileSystemCacheableAccessor\n*L\n35#1:56,7\n*E\n"})
/* loaded from: classes6.dex */
public final class ZipFileSystemCacheableAccessor implements ZipFileSystemAccessor {
    private final int cacheLimit;
    private final int initialCapacity;
    private final float loadFactor = 0.75f;

    @NotNull
    private final ZipFileSystemCacheableAccessor$openedFileSystems$1 openedFileSystems;

    public ZipFileSystemCacheableAccessor(int i11) {
        this.cacheLimit = i11;
        int i12 = (int) ((i11 / 0.75f) + 1.0f);
        this.initialCapacity = i12;
        this.openedFileSystems = new ZipFileSystemCacheableAccessor$openedFileSystems$1(this, i12, 0.75f);
    }

    public final void reset() throws Exception {
        Iterator<FileSystem> it = this.openedFileSystems.values().iterator();
        Exception e11 = null;
        while (it.hasNext()) {
            try {
                C19923b.m64126a(it.next()).close();
            } catch (Exception e12) {
                e11 = e12;
            }
        }
        this.openedFileSystems.clear();
        if (e11 != null) {
            throw e11;
        }
    }

    @Override // org.jetbrains.kotlin.konan.file.ZipFileSystemAccessor
    public <T> T withZipFileSystem(@NotNull File zipFile, @NotNull Function1<? super FileSystem, ? extends T> action) {
        Intrinsics.checkNotNullParameter(zipFile, "zipFile");
        Intrinsics.checkNotNullParameter(action, "action");
        ZipFileSystemCacheableAccessor$openedFileSystems$1 zipFileSystemCacheableAccessor$openedFileSystems$1 = this.openedFileSystems;
        FileSystem fileSystemZipFileSystem$default = zipFileSystemCacheableAccessor$openedFileSystems$1.get((Object) zipFile);
        if (fileSystemZipFileSystem$default == null) {
            fileSystemZipFileSystem$default = ZipUtilKt.zipFileSystem$default(zipFile, false, 1, null);
            zipFileSystemCacheableAccessor$openedFileSystems$1.put(zipFile, fileSystemZipFileSystem$default);
        }
        return action.invoke(C19923b.m64126a(fileSystemZipFileSystem$default));
    }
}
