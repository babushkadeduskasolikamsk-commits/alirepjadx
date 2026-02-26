package org.jetbrains.kotlin.konan.util;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.p369io.FilesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0002\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\n¨\u0006\u0011"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyDirectories;", "", "()V", "CACHE_FOLDER_NAME", "", "DEPENDENCIES_FOLDER_NAME", "defaultDependenciesRoot", "Ljava/io/File;", "getDefaultDependenciesRoot$annotations", "getDefaultDependenciesRoot", "()Ljava/io/File;", "localKonanDir", "getLocalKonanDir$annotations", "getLocalKonanDir", "getDependenciesRoot", "konanDataDir", "getDependencyCacheDir", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class DependencyDirectories {

    @NotNull
    private static final String CACHE_FOLDER_NAME = "cache";

    @NotNull
    private static final String DEPENDENCIES_FOLDER_NAME = "dependencies";

    @NotNull
    public static final DependencyDirectories INSTANCE = new DependencyDirectories();

    private DependencyDirectories() {
    }

    @NotNull
    public static final File getDefaultDependenciesRoot() {
        return getDependenciesRoot$default(INSTANCE, null, 1, null);
    }

    @JvmStatic
    public static /* synthetic */ void getDefaultDependenciesRoot$annotations() {
    }

    public static /* synthetic */ File getDependenciesRoot$default(DependencyDirectories dependencyDirectories, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return dependencyDirectories.getDependenciesRoot(str);
    }

    public static /* synthetic */ File getDependencyCacheDir$default(DependencyDirectories dependencyDirectories, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return dependencyDirectories.getDependencyCacheDir(str);
    }

    @NotNull
    public static final File getLocalKonanDir() {
        return getLocalKonanDir$default(INSTANCE, null, 1, null);
    }

    @JvmStatic
    public static /* synthetic */ void getLocalKonanDir$annotations() {
    }

    public static /* synthetic */ File getLocalKonanDir$default(DependencyDirectories dependencyDirectories, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return dependencyDirectories.getLocalKonanDir(str);
    }

    @NotNull
    public final File getDependenciesRoot(@Nullable String konanDataDir) {
        return FilesKt.resolve(getLocalKonanDir(konanDataDir), DEPENDENCIES_FOLDER_NAME);
    }

    @NotNull
    public final File getDependencyCacheDir(@Nullable String konanDataDir) {
        return FilesKt.resolve(getLocalKonanDir(konanDataDir), CACHE_FOLDER_NAME);
    }

    @NotNull
    public final File getLocalKonanDir(@Nullable String konanDataDir) {
        if (konanDataDir == null) {
            konanDataDir = System.getenv("KONAN_DATA_DIR");
        }
        if (konanDataDir == null) {
            konanDataDir = System.getProperty("user.home") + File.separator + ".konan";
        }
        return new File(konanDataDir);
    }
}
