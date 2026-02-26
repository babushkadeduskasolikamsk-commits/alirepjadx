package org.jetbrains.kotlin.konan.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.file.ZipUtilKt;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¨\u0006\r"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyExtractor;", "Lorg/jetbrains/kotlin/konan/util/ArchiveExtractor;", "()V", "extract", "", "archive", "Ljava/io/File;", "targetDirectory", "archiveType", "Lorg/jetbrains/kotlin/konan/util/ArchiveType;", "extractTarGz", "tarGz", "Companion", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class DependencyExtractor implements ArchiveExtractor {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long extractionTimeout = 3600;

    @NotNull
    private static final TimeUnit extractionTimeoutUntis = TimeUnit.SECONDS;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyExtractor$Companion;", "", "()V", "extractionTimeout", "", "getExtractionTimeout", "()J", "extractionTimeoutUntis", "Ljava/util/concurrent/TimeUnit;", "getExtractionTimeoutUntis", "()Ljava/util/concurrent/TimeUnit;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getExtractionTimeout() {
            return DependencyExtractor.extractionTimeout;
        }

        @NotNull
        public final TimeUnit getExtractionTimeoutUntis() {
            return DependencyExtractor.extractionTimeoutUntis;
        }

        private Companion() {
        }
    }

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ArchiveType.values().length];
            try {
                iArr[ArchiveType.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ArchiveType.TAR_GZ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void extractTarGz(File tarGz, File targetDirectory) throws InterruptedException, IOException {
        ProcessBuilder processBuilder = new ProcessBuilder(new String[0]);
        processBuilder.command("tar", "-xzf", tarGz.getCanonicalPath());
        processBuilder.directory(targetDirectory);
        processBuilder.inheritIO();
        Process processStart = processBuilder.start();
        long j11 = extractionTimeout;
        TimeUnit timeUnit = extractionTimeoutUntis;
        boolean zWaitFor = processStart.waitFor(j11, timeUnit);
        if (zWaitFor && processStart.exitValue() != 0) {
            throw new RuntimeException("Cannot extract archive with dependency: " + tarGz.getCanonicalPath() + ".\nTar exit code: " + processStart.exitValue() + '.');
        }
        if (zWaitFor) {
            return;
        }
        processStart.destroy();
        throw new RuntimeException("Cannot extract archive with dependency: " + tarGz.getCanonicalPath() + ".\nTar process hasn't finished in " + timeUnit.toSeconds(j11) + " sec.");
    }

    @Override // org.jetbrains.kotlin.konan.util.ArchiveExtractor
    public void extract(@NotNull File archive, @NotNull File targetDirectory, @NotNull ArchiveType archiveType) throws InterruptedException, IOException {
        Intrinsics.checkNotNullParameter(archive, "archive");
        Intrinsics.checkNotNullParameter(targetDirectory, "targetDirectory");
        Intrinsics.checkNotNullParameter(archiveType, "archiveType");
        int i11 = WhenMappings.$EnumSwitchMapping$0[archiveType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            extractTarGz(archive, targetDirectory);
        } else {
            Path path = archive.toPath();
            Intrinsics.checkNotNullExpressionValue(path, "archive.toPath()");
            Path path2 = targetDirectory.toPath();
            Intrinsics.checkNotNullExpressionValue(path2, "targetDirectory.toPath()");
            ZipUtilKt.unzipTo$default(path, path2, (Path) null, false, 6, (Object) null);
        }
    }
}
