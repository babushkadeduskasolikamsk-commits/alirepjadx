package org.jetbrains.kotlin.konan.library;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.FilesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001\u001a\u0016\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m57991d2 = {"KLIB_INTEROP_IR_PROVIDER_IDENTIFIER", "", "KONAN_DISTRIBUTION_COMMONIZED_LIBS_DIR", "KONAN_DISTRIBUTION_COMMON_LIBS_DIR", "KONAN_DISTRIBUTION_KLIB_DIR", "KONAN_DISTRIBUTION_PLATFORM_LIBS_DIR", "KONAN_DISTRIBUTION_SOURCES_DIR", "KONAN_DISTRIBUTION_TOOLS_DIR", "KONAN_PLATFORM_LIBS_NAME_PREFIX", "KONAN_STDLIB_NAME", "konanCommonLibraryPath", "Ljava/io/File;", "libraryName", "konanPlatformLibraryPath", "platform", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class NativeLibraryConstantsKt {

    @NotNull
    public static final String KLIB_INTEROP_IR_PROVIDER_IDENTIFIER = "kotlin.native.cinterop";

    @NotNull
    public static final String KONAN_DISTRIBUTION_COMMONIZED_LIBS_DIR = "commonized";

    @NotNull
    public static final String KONAN_DISTRIBUTION_COMMON_LIBS_DIR = "common";

    @NotNull
    public static final String KONAN_DISTRIBUTION_KLIB_DIR = "klib";

    @NotNull
    public static final String KONAN_DISTRIBUTION_PLATFORM_LIBS_DIR = "platform";

    @NotNull
    public static final String KONAN_DISTRIBUTION_SOURCES_DIR = "sources";

    @NotNull
    public static final String KONAN_DISTRIBUTION_TOOLS_DIR = "tools";

    @NotNull
    public static final String KONAN_PLATFORM_LIBS_NAME_PREFIX = "org.jetbrains.kotlin.native.platform.";

    @NotNull
    public static final String KONAN_STDLIB_NAME = "stdlib";

    @NotNull
    public static final File konanCommonLibraryPath(@NotNull String libraryName) {
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        return FilesKt.resolve(new File(KONAN_DISTRIBUTION_KLIB_DIR, "common"), libraryName);
    }

    @NotNull
    public static final File konanPlatformLibraryPath(@NotNull String libraryName, @NotNull String platform) {
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return FilesKt.resolve(FilesKt.resolve(new File(KONAN_DISTRIBUTION_KLIB_DIR, "platform"), platform), libraryName);
    }
}
