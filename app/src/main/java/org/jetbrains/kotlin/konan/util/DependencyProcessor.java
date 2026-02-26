package org.jetbrains.kotlin.konan.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p369io.FilesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.properties.KonanPropertiesLoader;
import org.jetbrains.kotlin.konan.util.DependencySource;

@Metadata(m57990d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 E2\u00020\u0001:\u0002EFB\u008c\u0001\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012U\b\u0002\u0010\f\u001aO\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rj\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u0016B\u009e\u0001\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0017j\u0002`\u0018\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u001a\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012U\b\u0002\u0010\f\u001aO\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rj\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u001bBÌ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001a0\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\t\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020\u0011\u0012U\b\u0002\u0010\f\u001aO\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rj\u0004\u0018\u0001`\u0015\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010$\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010%J \u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020>H\u0002J\u000e\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0007J\u0010\u0010A\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0007H\u0002J\u0010\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u0007H\u0002J\u0010\u0010D\u001a\u00020\u00142\b\b\u0002\u0010=\u001a\u00020>R\u000e\u0010 \u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u000e\u0010$\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b,\u0010(R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u00101\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b2\u0010(R\u001a\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006G"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyProcessor;", "", "dependenciesRoot", "Ljava/io/File;", "properties", "Lorg/jetbrains/kotlin/konan/properties/KonanPropertiesLoader;", "dependenciesUrl", "", "keepUnstable", "", "archiveType", "Lorg/jetbrains/kotlin/konan/util/ArchiveType;", "customProgressCallback", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "url", "", "currentBytes", "totalBytes", "", "Lorg/jetbrains/kotlin/konan/util/ProgressCallback;", "(Ljava/io/File;Lorg/jetbrains/kotlin/konan/properties/KonanPropertiesLoader;Ljava/lang/String;ZLorg/jetbrains/kotlin/konan/util/ArchiveType;Lkotlin/jvm/functions/Function3;)V", "Ljava/util/Properties;", "Lorg/jetbrains/kotlin/konan/properties/Properties;", "dependencies", "", "(Ljava/io/File;Ljava/util/Properties;Ljava/util/List;Ljava/lang/String;ZLorg/jetbrains/kotlin/konan/util/ArchiveType;Lkotlin/jvm/functions/Function3;)V", "dependencyToCandidates", "", "Lorg/jetbrains/kotlin/konan/util/DependencySource;", "homeDependencyCache", "airplaneMode", "maxAttempts", "", "attemptIntervalMs", "deleteArchives", "(Ljava/io/File;Ljava/lang/String;Ljava/util/Map;Ljava/io/File;ZIJLkotlin/jvm/functions/Function3;ZZLorg/jetbrains/kotlin/konan/util/ArchiveType;)V", "cacheDirectory", "getCacheDirectory", "()Ljava/io/File;", "cacheDirectory$delegate", "Lkotlin/Lazy;", "dependenciesDirectory", "getDependenciesDirectory", "dependenciesDirectory$delegate", "downloader", "Lorg/jetbrains/kotlin/konan/util/DependencyDownloader;", "isInfoShown", "lockFile", "getLockFile", "lockFile$delegate", "resolvedDependencies", "showInfo", "getShowInfo", "()Z", "setShowInfo", "(Z)V", "downloadDependency", "dependency", "baseUrl", "archiveExtractor", "Lorg/jetbrains/kotlin/konan/util/ArchiveExtractor;", "resolve", "path", "resolveDependency", "resolveRelative", "relative", "run", "Companion", "DependencyFile", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nDependencyProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DependencyProcessor.kt\norg/jetbrains/kotlin/konan/util/DependencyProcessor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 File.kt\norg/jetbrains/kotlin/konan/file/FileKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,350:1\n126#2:351\n153#2,3:352\n136#2,9:355\n216#2:364\n217#2:366\n145#2:367\n1#3:365\n212#4,3:368\n212#4,3:371\n223#4,2:376\n215#4,7:378\n223#4,2:385\n215#4,7:387\n1869#5,2:374\n*S KotlinDebug\n*F\n+ 1 DependencyProcessor.kt\norg/jetbrains/kotlin/konan/util/DependencyProcessor\n*L\n231#1:351\n231#1:352,3\n291#1:355,9\n291#1:364\n291#1:366\n291#1:367\n291#1:365\n300#1:368,3\n301#1:371,3\n301#1:376,2\n301#1:378,7\n300#1:385,2\n300#1:387,7\n302#1:374,2\n*E\n"})
/* loaded from: classes6.dex */
public final class DependencyProcessor {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean airplaneMode;

    @NotNull
    private final ArchiveType archiveType;

    /* renamed from: cacheDirectory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cacheDirectory;
    private final boolean deleteArchives;

    /* renamed from: dependenciesDirectory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dependenciesDirectory;

    @NotNull
    private final String dependenciesUrl;

    @NotNull
    private final DependencyDownloader downloader;
    private boolean isInfoShown;
    private final boolean keepUnstable;

    /* renamed from: lockFile$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lockFile;

    @NotNull
    private final Map<String, DependencySource> resolvedDependencies;
    private boolean showInfo;

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyProcessor$Companion;", "", "()V", "isInternalSeverAvailable", "", "()Z", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isInternalSeverAvailable() {
            return InternalServer.INSTANCE.isAvailable();
        }

        private Companion() {
        }
    }

    @Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0010R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencyProcessor$DependencyFile;", "", "directory", "Ljava/io/File;", "fileName", "", "(Ljava/io/File;Ljava/lang/String;)V", "dependencies", "", "file", "getFile", "()Ljava/io/File;", "add", "", "dependency", "addAndSave", "", "contains", "remove", "removeAndSave", "save", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nDependencyProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DependencyProcessor.kt\norg/jetbrains/kotlin/konan/util/DependencyProcessor$DependencyFile\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 File.kt\norg/jetbrains/kotlin/konan/file/FileKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,350:1\n1#2:351\n212#3,3:352\n223#3,2:357\n215#3,7:359\n1869#4,2:355\n*S KotlinDebug\n*F\n+ 1 DependencyProcessor.kt\norg/jetbrains/kotlin/konan/util/DependencyProcessor$DependencyFile\n*L\n171#1:352,3\n171#1:357,2\n171#1:359,7\n172#1:355,2\n*E\n"})
    public static final class DependencyFile {

        @NotNull
        private final Set<String> dependencies;

        @NotNull
        private final File file;

        public DependencyFile(@NotNull File directory, @NotNull String fileName) throws IOException {
            Intrinsics.checkNotNullParameter(directory, "directory");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            File file = new File(directory, fileName);
            file.createNewFile();
            this.file = file;
            this.dependencies = CollectionsKt.toMutableSet(FilesKt.readLines$default(file, null, 1, null));
        }

        public final boolean add(@NotNull String dependency) {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            return this.dependencies.add(dependency);
        }

        public final void addAndSave(@NotNull String dependency) throws Exception {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            add(dependency);
            save();
        }

        public final boolean contains(@NotNull String dependency) {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            return this.dependencies.contains(dependency);
        }

        @NotNull
        public final File getFile() {
            return this.file;
        }

        public final boolean remove(@NotNull String dependency) {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            return this.dependencies.remove(dependency);
        }

        public final void removeAndSave(@NotNull String dependency) throws Exception {
            Intrinsics.checkNotNullParameter(dependency, "dependency");
            remove(dependency);
            save();
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void save() throws java.lang.Exception {
            /*
                r4 = this;
                java.io.File r0 = r4.file
                java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8
                java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter
                java.io.FileOutputStream r3 = new java.io.FileOutputStream
                r3.<init>(r0)
                r2.<init>(r3, r1)
                r0 = 0
                java.util.Set<java.lang.String> r1 = r4.dependencies     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            L15:
                boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
                if (r3 == 0) goto L2e
                java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
                java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
                r2.write(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
                java.lang.String r3 = "\n"
                r2.write(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
                goto L15
            L2a:
                r1 = move-exception
                goto L3e
            L2c:
                r0 = move-exception
                goto L34
            L2e:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
                p238g3.AbstractC14711b.m51823a(r2)
                return
            L34:
                r1 = 1
                p238g3.AbstractC14711b.m51823a(r2)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3d
                goto L3d
            L39:
                r0 = move-exception
                r1 = r0
                r0 = 1
                goto L3e
            L3d:
                throw r0     // Catch: java.lang.Throwable -> L39
            L3e:
                if (r0 != 0) goto L43
                p238g3.AbstractC14711b.m51823a(r2)
            L43:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.konan.util.DependencyProcessor.DependencyFile.save():void");
        }
    }

    public DependencyProcessor(@NotNull final File dependenciesRoot, @NotNull String dependenciesUrl, @NotNull Map<String, ? extends List<? extends DependencySource>> dependencyToCandidates, @NotNull final File homeDependencyCache, boolean z11, int i11, long j11, @Nullable Function3<? super String, ? super Long, ? super Long, Unit> function3, boolean z12, boolean z13, @NotNull ArchiveType archiveType) {
        Intrinsics.checkNotNullParameter(dependenciesRoot, "dependenciesRoot");
        Intrinsics.checkNotNullParameter(dependenciesUrl, "dependenciesUrl");
        Intrinsics.checkNotNullParameter(dependencyToCandidates, "dependencyToCandidates");
        Intrinsics.checkNotNullParameter(homeDependencyCache, "homeDependencyCache");
        Intrinsics.checkNotNullParameter(archiveType, "archiveType");
        this.dependenciesUrl = dependenciesUrl;
        this.airplaneMode = z11;
        this.keepUnstable = z12;
        this.deleteArchives = z13;
        this.archiveType = archiveType;
        this.dependenciesDirectory = LazyKt.lazy(new Function0<File>() { // from class: org.jetbrains.kotlin.konan.util.DependencyProcessor$dependenciesDirectory$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                File file = dependenciesRoot;
                file.mkdirs();
                return file;
            }
        });
        this.cacheDirectory = LazyKt.lazy(new Function0<File>() { // from class: org.jetbrains.kotlin.konan.util.DependencyProcessor$cacheDirectory$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                File file = homeDependencyCache;
                file.mkdirs();
                return file;
            }
        });
        this.lockFile = LazyKt.lazy(new Function0<File>() { // from class: org.jetbrains.kotlin.konan.util.DependencyProcessor$lockFile$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final File invoke() throws IOException {
                File file = new File(this.this$0.getCacheDirectory(), ".lock");
                if (!file.exists()) {
                    file.createNewFile();
                }
                return file;
            }
        });
        this.showInfo = true;
        this.downloader = new DependencyDownloader(i11, j11, function3);
        ArrayList arrayList = new ArrayList(dependencyToCandidates.size());
        for (Map.Entry<String, ? extends List<? extends DependencySource>> entry : dependencyToCandidates.entrySet()) {
            String key = entry.getKey();
            List<? extends DependencySource> value = entry.getValue();
            DependencySource dependencySource = (DependencySource) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(value), new Function1<DependencySource, DependencySource>() { // from class: org.jetbrains.kotlin.konan.util.DependencyProcessor$resolvedDependencies$1$candidate$1
                @Override // kotlin.jvm.functions.Function1
                public final DependencySource invoke(DependencySource candidate) {
                    Intrinsics.checkNotNullParameter(candidate, "candidate");
                    if (candidate instanceof DependencySource.Local) {
                        if (!((DependencySource.Local) candidate).getPath().exists()) {
                            return null;
                        }
                    } else {
                        if (candidate instanceof DependencySource.Remote.Public) {
                            return candidate;
                        }
                        if (!Intrinsics.areEqual(candidate, DependencySource.Remote.Internal.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!InternalServer.INSTANCE.isAvailable()) {
                            return null;
                        }
                    }
                    return candidate;
                }
            }));
            if (dependencySource == null) {
                throw new IllegalStateException((key + " is not available; candidates:\n" + CollectionsKt.joinToString$default(value, "\n", null, null, 0, null, null, 62, null)).toString());
            }
            arrayList.add(TuplesKt.m57998to(key, dependencySource));
        }
        this.resolvedDependencies = MapsKt.toMap(arrayList);
    }

    private final void downloadDependency(String dependency, String baseUrl, ArchiveExtractor archiveExtractor) throws Exception {
        File file = new File(getDependenciesDirectory(), dependency);
        String depName = file.getName();
        String str = depName + '.' + this.archiveType.getFileExtension();
        File fileResolve = FilesKt.resolve(getCacheDirectory(), str);
        URL url = new URL(baseUrl + '/' + str);
        DependencyFile dependencyFile = new DependencyFile(getDependenciesDirectory(), ".extracted");
        Intrinsics.checkNotNullExpressionValue(depName, "depName");
        if (dependencyFile.contains(depName) && file.exists() && file.isDirectory()) {
            String[] list = file.list();
            Intrinsics.checkNotNullExpressionValue(list, "depDir.list()");
            if (!(list.length == 0)) {
                if (this.keepUnstable) {
                    return;
                }
                String[] list2 = file.list();
                Intrinsics.checkNotNullExpressionValue(list2, "depDir.list()");
                if (!ArraysKt.contains(list2, ".unstable")) {
                    return;
                }
                FilesKt.deleteRecursively(file);
                fileResolve.delete();
                dependencyFile.removeAndSave(dependency);
            }
        }
        if (this.showInfo && !this.isInfoShown) {
            System.out.println((Object) "Downloading native dependencies (LLVM, sysroot etc). This is a one-time action performed only on the first run of the compiler.");
            this.isInfoShown = true;
        }
        if (!fileResolve.exists()) {
            if (this.airplaneMode) {
                throw new FileNotFoundException(StringsKt.trimIndent("\n                    Cannot find a dependency locally: " + dependency + ".\n                    Set `airplaneMode = false` in konan.properties to download it.\n                "));
            }
            DependencyDownloader.download$default(this.downloader, url, fileResolve, null, 4, null);
        }
        System.out.println((Object) ("Extracting dependency: " + fileResolve + " into " + getDependenciesDirectory()));
        archiveExtractor.extract(fileResolve, getDependenciesDirectory(), this.archiveType);
        if (this.deleteArchives) {
            fileResolve.delete();
        }
        dependencyFile.addAndSave(depName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheDirectory() {
        return (File) this.cacheDirectory.getValue();
    }

    private final File getDependenciesDirectory() {
        return (File) this.dependenciesDirectory.getValue();
    }

    private final File getLockFile() {
        return (File) this.lockFile.getValue();
    }

    private final File resolveDependency(String dependency) {
        DependencySource dependencySource = this.resolvedDependencies.get(dependency);
        if (dependencySource instanceof DependencySource.Local) {
            return ((DependencySource.Local) dependencySource).getPath();
        }
        if (dependencySource instanceof DependencySource.Remote) {
            return new File(getDependenciesDirectory(), dependency);
        }
        if (dependencySource != null) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException((dependency + " not declared as dependency").toString());
    }

    private final File resolveRelative(String relative) {
        Path path = Paths.get(relative, new String[0]);
        if (path.isAbsolute()) {
            throw new IllegalStateException(("not a relative path: " + relative).toString());
        }
        Intrinsics.checkNotNullExpressionValue(path, "path");
        File fileResolveDependency = resolveDependency(CollectionsKt.first(path).toString());
        if (path.getNameCount() > 1) {
            fileResolveDependency = fileResolveDependency.toPath().resolve(path.subpath(1, path.getNameCount())).toFile();
        }
        Intrinsics.checkNotNullExpressionValue(fileResolveDependency, "resolveDependency(depend…t\n            }\n        }");
        return fileResolveDependency;
    }

    public static /* synthetic */ void run$default(DependencyProcessor dependencyProcessor, ArchiveExtractor archiveExtractor, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            archiveExtractor = new DependencyExtractor();
        }
        dependencyProcessor.run(archiveExtractor);
    }

    public final boolean getShowInfo() {
        return this.showInfo;
    }

    @NotNull
    public final File resolve(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return Paths.get(path, new String[0]).isAbsolute() ? new File(path) : resolveRelative(path);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0105 A[Catch: all -> 0x00e8, TRY_ENTER, TryCatch #3 {, blocks: (B:20:0x005f, B:50:0x00e3, B:71:0x0105, B:72:0x0108), top: B:81:0x005f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run(@org.jetbrains.annotations.NotNull org.jetbrains.kotlin.konan.util.ArchiveExtractor r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.kotlin.konan.util.DependencyProcessor.run(org.jetbrains.kotlin.konan.util.ArchiveExtractor):void");
    }

    public final void setShowInfo(boolean z11) {
        this.showInfo = z11;
    }

    public /* synthetic */ DependencyProcessor(File file, String str, Map map, File file2, boolean z11, int i11, long j11, Function3 function3, boolean z12, boolean z13, ArchiveType archiveType, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, str, map, (i12 & 8) != 0 ? DependencyDirectories.INSTANCE.getDependencyCacheDir(file.getAbsolutePath()) : file2, (i12 & 16) != 0 ? false : z11, (i12 & 32) != 0 ? 10 : i11, (i12 & 64) != 0 ? 3000L : j11, (i12 & 128) != 0 ? null : function3, (i12 & 256) != 0 ? true : z12, (i12 & 512) != 0 ? true : z13, (i12 & 1024) != 0 ? ArchiveType.INSTANCE.getSystemDefault() : archiveType);
    }

    public /* synthetic */ DependencyProcessor(File file, KonanPropertiesLoader konanPropertiesLoader, String str, boolean z11, ArchiveType archiveType, Function3 function3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, konanPropertiesLoader, (i11 & 4) != 0 ? DependencyProcessorKt.getDependenciesUrl(konanPropertiesLoader) : str, (i11 & 8) != 0 ? true : z11, (i11 & 16) != 0 ? ArchiveType.INSTANCE.getSystemDefault() : archiveType, (i11 & 32) != 0 ? null : function3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DependencyProcessor(@NotNull File dependenciesRoot, @NotNull KonanPropertiesLoader properties, @NotNull String dependenciesUrl, boolean z11, @NotNull ArchiveType archiveType, @Nullable Function3<? super String, ? super Long, ? super Long, Unit> function3) {
        this(dependenciesRoot, properties.getProperties(), properties.getDependencies(), dependenciesUrl, z11, archiveType, function3);
        Intrinsics.checkNotNullParameter(dependenciesRoot, "dependenciesRoot");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(dependenciesUrl, "dependenciesUrl");
        Intrinsics.checkNotNullParameter(archiveType, "archiveType");
    }

    public /* synthetic */ DependencyProcessor(File file, Properties properties, List list, String str, boolean z11, ArchiveType archiveType, Function3 function3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, properties, list, (i11 & 8) != 0 ? DependencyProcessorKt.getDependenciesUrl(properties) : str, (i11 & 16) != 0 ? true : z11, (i11 & 32) != 0 ? ArchiveType.INSTANCE.getSystemDefault() : archiveType, (i11 & 64) != 0 ? null : function3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DependencyProcessor(@NotNull File dependenciesRoot, @NotNull Properties properties, @NotNull List<String> dependencies, @NotNull String dependenciesUrl, boolean z11, @NotNull ArchiveType archiveType, @Nullable Function3<? super String, ? super Long, ? super Long, Unit> function3) {
        this(dependenciesRoot, dependenciesUrl, DependencyProcessorKt.findCandidates(properties, dependencies), null, DependencyProcessorKt.getAirplaneMode(properties), DependencyProcessorKt.getDownloadingAttempts(properties), DependencyProcessorKt.getDownloadingAttemptIntervalMs(properties), function3, z11, false, archiveType, 520, null);
        Intrinsics.checkNotNullParameter(dependenciesRoot, "dependenciesRoot");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        Intrinsics.checkNotNullParameter(dependenciesUrl, "dependenciesUrl");
        Intrinsics.checkNotNullParameter(archiveType, "archiveType");
    }
}
