package org.jetbrains.kotlin.konan.target;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.exec.Command;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.file.NativeFileTypeKt;
import org.jetbrains.kotlin.konan.target.RelocationModeFlags;

@Metadata(m57990d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010[\u001a\u00020\u00072\b\u0010\\\u001a\u0004\u0018\u00010\u0007H\u0096\u0001J\t\u0010]\u001a\u00020^H\u0096\u0001J\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010b\u001a\u00020\u0007H\u0096\u0001J\u0013\u0010c\u001a\u0004\u0018\u00010\u00072\u0006\u0010b\u001a\u00020\u0007H\u0096\u0001J\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010b\u001a\u00020\u0007H\u0096\u0001J\u0013\u0010e\u001a\u0004\u0018\u00010\u00072\u0006\u0010b\u001a\u00020\u0007H\u0096\u0001J\u001a\u0010f\u001a\u0004\u0018\u00010\u00072\u0006\u0010g\u001a\u00020\u00072\u0006\u0010h\u001a\u00020iH\u0016J\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010b\u001a\u00020\u0007H\u0096\u0001J\u0013\u0010k\u001a\u0004\u0018\u00010\u00072\u0006\u0010b\u001a\u00020\u0007H\u0096\u0001J\u0012\u0010l\u001a\b\u0012\u0004\u0012\u00020m0\u0006*\u00020nH\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\tR\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\tR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010\tR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\tR\u0014\u0010\"\u001a\u00020\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010\fR\u0014\u0010$\u001a\u00020%8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010\fR\u0014\u0010*\u001a\u00020%8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0016\u0010,\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010\fR\u0014\u0010.\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\fR\u0016\u00100\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u0010\fR\u0016\u00102\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u0010\fR\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b5\u0010\tR\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u0010\tR\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010\tR\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b;\u0010\tR\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b=\u0010\tR\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b?\u0010\tR\u0016\u0010@\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bA\u0010\fR\u0016\u0010B\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bC\u0010\fR\u0016\u0010D\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bE\u0010\fR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bG\u0010\tR\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010I\u001a\u00020%8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010'R\u0012\u0010K\u001a\u00020LX\u0096\u0005¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0016\u0010O\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bP\u0010\fR\u0016\u0010Q\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bR\u0010\fR\u0016\u0010S\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bT\u0010\fR\u0016\u0010U\u001a\u0004\u0018\u00010\u00078VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bV\u0010\fR\u0014\u0010W\u001a\u00020X8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006o"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/GccBasedLinker;", "Lorg/jetbrains/kotlin/konan/target/LinkerFlags;", "Lorg/jetbrains/kotlin/konan/target/GccConfigurables;", "targetProperties", "(Lorg/jetbrains/kotlin/konan/target/GccConfigurables;)V", "abiSpecificLibraries", "", "", "getAbiSpecificLibraries", "()Ljava/util/List;", "absoluteGccToolchain", "getAbsoluteGccToolchain", "()Ljava/lang/String;", "absoluteLinker", "getAbsoluteLinker", "absoluteLlvmHome", "getAbsoluteLlvmHome", "absoluteTargetSysRoot", "getAbsoluteTargetSysRoot", "absoluteTargetToolchain", "getAbsoluteTargetToolchain", "additionalCacheFlags", "getAdditionalCacheFlags", "ar", "cacheableTargets", "getCacheableTargets", "clangDebugFlags", "getClangDebugFlags", "clangFlags", "getClangFlags", "clangNooptFlags", "getClangNooptFlags", "clangOptFlags", "getClangOptFlags", "crtFilesLocation", "getCrtFilesLocation", "dynamicLibraryRelocationMode", "Lorg/jetbrains/kotlin/konan/target/RelocationModeFlags$Mode;", "getDynamicLibraryRelocationMode", "()Lorg/jetbrains/kotlin/konan/target/RelocationModeFlags$Mode;", "dynamicLinker", "getDynamicLinker", "executableRelocationMode", "getExecutableRelocationMode", "gccToolchain", "getGccToolchain", "libGcc", "getLibGcc", "libffiDir", "getLibffiDir", "linker", "getLinker", "linkerDynamicFlags", "getLinkerDynamicFlags", "linkerGccFlags", "getLinkerGccFlags", "linkerHostSpecificFlags", "getLinkerHostSpecificFlags", "linkerKonanFlags", "getLinkerKonanFlags", "linkerNoDebugFlags", "getLinkerNoDebugFlags", "linkerOptimizationFlags", "getLinkerOptimizationFlags", "llvmHome", "getLlvmHome", "llvmInlineThreshold", "getLlvmInlineThreshold", "llvmVersion", "getLlvmVersion", "runtimeDefinitions", "getRuntimeDefinitions", "specificLibs", "staticLibraryRelocationMode", "getStaticLibraryRelocationMode", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getTarget", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "targetCpu", "getTargetCpu", "targetCpuFeatures", "getTargetCpuFeatures", "targetSysRoot", "getTargetSysRoot", "targetToolchain", "getTargetToolchain", "targetTriple", "Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "getTargetTriple", "()Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "absolute", "value", "downloadDependencies", "", "filterStaticLibraries", "binaries", "hostList", ExperimentGroupDO.COLUMN_KEY, "hostString", "hostTargetList", "hostTargetString", "provideCompilerRtLibrary", "libraryName", "isDynamic", "", "targetList", "targetString", "finalLinkCommands", "Lorg/jetbrains/kotlin/konan/exec/Command;", "Lorg/jetbrains/kotlin/konan/target/LinkerArguments;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLinker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Linker.kt\norg/jetbrains/kotlin/konan/target/GccBasedLinker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,519:1\n1563#2:520\n1634#2,3:521\n774#2:524\n865#2,2:525\n1869#2,2:527\n*S KotlinDebug\n*F\n+ 1 Linker.kt\norg/jetbrains/kotlin/konan/target/GccBasedLinker\n*L\n373#1:520\n373#1:521,3\n386#1:524\n386#1:525,2\n407#1:527,2\n*E\n"})
/* loaded from: classes6.dex */
public final class GccBasedLinker extends LinkerFlags implements GccConfigurables {
    private final /* synthetic */ GccConfigurables $$delegate_0;

    @NotNull
    private final String ar;

    @NotNull
    private final String libGcc;

    @NotNull
    private final List<String> specificLibs;

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SanitizerKind.values().length];
            try {
                iArr[SanitizerKind.ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SanitizerKind.THREAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GccBasedLinker(@NotNull GccConfigurables targetProperties) {
        String str;
        super(targetProperties);
        Intrinsics.checkNotNullParameter(targetProperties, "targetProperties");
        this.$$delegate_0 = targetProperties;
        if (HostManager.INSTANCE.getHostIsLinux()) {
            str = getAbsoluteTargetToolchain() + "/bin/ar";
        } else {
            str = getAbsoluteTargetToolchain() + "/bin/llvm-ar";
        }
        this.ar = str;
        this.libGcc = getAbsoluteTargetSysRoot() + '/' + AbstractC19936e.m64168g(this);
        List<String> abiSpecificLibraries = getAbiSpecificLibraries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(abiSpecificLibraries, 10));
        Iterator<T> it = abiSpecificLibraries.iterator();
        while (it.hasNext()) {
            arrayList.add("-L" + getAbsoluteTargetSysRoot() + '/' + ((String) it.next()));
        }
        this.specificLibs = arrayList;
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @NotNull
    public String absolute(@Nullable String value) {
        return this.$$delegate_0.absolute(value);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    public void downloadDependencies() {
        this.$$delegate_0.downloadDependencies();
    }

    @Override // org.jetbrains.kotlin.konan.target.LinkerFlags
    @NotNull
    public List<String> filterStaticLibraries(@NotNull List<String> binaries) {
        Intrinsics.checkNotNullParameter(binaries, "binaries");
        ArrayList arrayList = new ArrayList();
        for (Object obj : binaries) {
            if (NativeFileTypeKt.isUnixStaticLib((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // org.jetbrains.kotlin.konan.target.LinkerFlags
    @NotNull
    public List<Command> finalLinkCommands(@NotNull LinkerArguments linkerArguments) {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        Intrinsics.checkNotNullParameter(linkerArguments, "<this>");
        if (linkerArguments.getKind() == LinkerOutputKind.STATIC_LIBRARY) {
            if (linkerArguments.getSanitizer() == null) {
                return LinkerKt.staticGnuArCommands(this.ar, linkerArguments.getExecutable(), linkerArguments.getObjectFiles(), linkerArguments.getLibraries());
            }
            throw new IllegalArgumentException("Sanitizers are unsupported");
        }
        boolean z11 = linkerArguments.getKind() == LinkerOutputKind.DYNAMIC_LIBRARY;
        String str3 = getAbsoluteTargetSysRoot() + '/' + getCrtFilesLocation();
        Command command = new Command(getAbsoluteLinker());
        command.unaryPlus("--sysroot=" + getAbsoluteTargetSysRoot());
        command.unaryPlus("-export-dynamic");
        command.unaryPlus("-z");
        command.unaryPlus("relro");
        command.unaryPlus("--build-id");
        command.unaryPlus("--eh-frame-hdr");
        command.unaryPlus("-dynamic-linker");
        command.unaryPlus(getDynamicLinker());
        Iterator<T> it = getLinkerHostSpecificFlags().iterator();
        while (it.hasNext()) {
            command.unaryPlus((String) it.next());
        }
        command.unaryPlus("-o");
        command.unaryPlus(linkerArguments.getExecutable());
        if (!z11) {
            command.unaryPlus(str3 + "/crt1.o");
        }
        command.unaryPlus(str3 + "/crti.o");
        if (z11) {
            sb2 = new StringBuilder();
            sb2.append(getLibGcc());
            str = "/crtbeginS.o";
        } else {
            sb2 = new StringBuilder();
            sb2.append(getLibGcc());
            str = "/crtbegin.o";
        }
        sb2.append(str);
        command.unaryPlus(sb2.toString());
        command.unaryPlus("-L" + getLibGcc());
        command.unaryPlus("--hash-style=gnu");
        command.unaryPlus(this.specificLibs);
        if (linkerArguments.getOptimize()) {
            command.unaryPlus(getLinkerOptimizationFlags());
        }
        if (!linkerArguments.getDebug()) {
            command.unaryPlus(getLinkerNoDebugFlags());
        }
        if (z11) {
            command.unaryPlus(getLinkerDynamicFlags());
        }
        command.unaryPlus(linkerArguments.getObjectFiles());
        SanitizerKind sanitizer = linkerArguments.getSanitizer();
        int i11 = sanitizer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[sanitizer.ordinal()];
        if (i11 == 1) {
            command.unaryPlus("-lrt");
            String strProvideCompilerRtLibrary$default = LinkerFlags.provideCompilerRtLibrary$default(this, "asan", false, 2, null);
            Intrinsics.checkNotNull(strProvideCompilerRtLibrary$default);
            command.unaryPlus(strProvideCompilerRtLibrary$default);
            String strProvideCompilerRtLibrary$default2 = LinkerFlags.provideCompilerRtLibrary$default(this, "asan_cxx", false, 2, null);
            Intrinsics.checkNotNull(strProvideCompilerRtLibrary$default2);
            command.unaryPlus(strProvideCompilerRtLibrary$default2);
        } else if (i11 == 2) {
            command.unaryPlus("-lrt");
            String strProvideCompilerRtLibrary$default3 = LinkerFlags.provideCompilerRtLibrary$default(this, "tsan", false, 2, null);
            Intrinsics.checkNotNull(strProvideCompilerRtLibrary$default3);
            command.unaryPlus(strProvideCompilerRtLibrary$default3);
            String strProvideCompilerRtLibrary$default4 = LinkerFlags.provideCompilerRtLibrary$default(this, "tsan_cxx", false, 2, null);
            Intrinsics.checkNotNull(strProvideCompilerRtLibrary$default4);
            command.unaryPlus(strProvideCompilerRtLibrary$default4);
        }
        command.unaryPlus(linkerArguments.getLibraries());
        command.unaryPlus(linkerArguments.getLinkerArgs());
        command.unaryPlus(getLinkerKonanFlags());
        command.unaryPlus(getLinkerGccFlags());
        if (z11) {
            sb3 = new StringBuilder();
            sb3.append(getLibGcc());
            str2 = "/crtendS.o";
        } else {
            sb3 = new StringBuilder();
            sb3.append(getLibGcc());
            str2 = "/crtend.o";
        }
        sb3.append(str2);
        command.unaryPlus(sb3.toString());
        command.unaryPlus(str3 + "/crtn.o");
        return CollectionsKt.listOf(command);
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @NotNull
    public List<String> getAbiSpecificLibraries() {
        return this.$$delegate_0.getAbiSpecificLibraries();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @NotNull
    public String getAbsoluteGccToolchain() {
        return this.$$delegate_0.getAbsoluteGccToolchain();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @NotNull
    public String getAbsoluteLinker() {
        return this.$$delegate_0.getAbsoluteLinker();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public String getAbsoluteLlvmHome() {
        return this.$$delegate_0.getAbsoluteLlvmHome();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public String getAbsoluteTargetSysRoot() {
        return this.$$delegate_0.getAbsoluteTargetSysRoot();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public String getAbsoluteTargetToolchain() {
        return this.$$delegate_0.getAbsoluteTargetToolchain();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getAdditionalCacheFlags() {
        return this.$$delegate_0.getAdditionalCacheFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getCacheableTargets() {
        return this.$$delegate_0.getCacheableTargets();
    }

    @Override // org.jetbrains.kotlin.konan.target.ClangFlags
    @NotNull
    public List<String> getClangDebugFlags() {
        return this.$$delegate_0.getClangDebugFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.ClangFlags
    @NotNull
    public List<String> getClangFlags() {
        return this.$$delegate_0.getClangFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.ClangFlags
    @NotNull
    public List<String> getClangNooptFlags() {
        return this.$$delegate_0.getClangNooptFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.ClangFlags
    @NotNull
    public List<String> getClangOptFlags() {
        return this.$$delegate_0.getClangOptFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @NotNull
    public String getCrtFilesLocation() {
        return this.$$delegate_0.getCrtFilesLocation();
    }

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    @NotNull
    public RelocationModeFlags.Mode getDynamicLibraryRelocationMode() {
        return this.$$delegate_0.getDynamicLibraryRelocationMode();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @NotNull
    public String getDynamicLinker() {
        return this.$$delegate_0.getDynamicLinker();
    }

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    @NotNull
    public RelocationModeFlags.Mode getExecutableRelocationMode() {
        return this.$$delegate_0.getExecutableRelocationMode();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @Nullable
    public String getGccToolchain() {
        return this.$$delegate_0.getGccToolchain();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @NotNull
    public String getLibGcc() {
        return this.libGcc;
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getLibffiDir() {
        return this.$$delegate_0.getLibffiDir();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @Nullable
    public String getLinker() {
        return this.$$delegate_0.getLinker();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getLinkerDynamicFlags() {
        return this.$$delegate_0.getLinkerDynamicFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @NotNull
    public List<String> getLinkerGccFlags() {
        return this.$$delegate_0.getLinkerGccFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.GccConfigurables
    @NotNull
    public List<String> getLinkerHostSpecificFlags() {
        return this.$$delegate_0.getLinkerHostSpecificFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getLinkerKonanFlags() {
        return this.$$delegate_0.getLinkerKonanFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getLinkerNoDebugFlags() {
        return this.$$delegate_0.getLinkerNoDebugFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getLinkerOptimizationFlags() {
        return this.$$delegate_0.getLinkerOptimizationFlags();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getLlvmHome() {
        return this.$$delegate_0.getLlvmHome();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getLlvmInlineThreshold() {
        return this.$$delegate_0.getLlvmInlineThreshold();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getLlvmVersion() {
        return this.$$delegate_0.getLlvmVersion();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getRuntimeDefinitions() {
        return this.$$delegate_0.getRuntimeDefinitions();
    }

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    @NotNull
    public RelocationModeFlags.Mode getStaticLibraryRelocationMode() {
        return this.$$delegate_0.getStaticLibraryRelocationMode();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public KonanTarget getTarget() {
        return this.$$delegate_0.getTarget();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getTargetCpu() {
        return this.$$delegate_0.getTargetCpu();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getTargetCpuFeatures() {
        return this.$$delegate_0.getTargetCpuFeatures();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getTargetSysRoot() {
        return this.$$delegate_0.getTargetSysRoot();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getTargetToolchain() {
        return this.$$delegate_0.getTargetToolchain();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public TargetTriple getTargetTriple() {
        return this.$$delegate_0.getTargetTriple();
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @NotNull
    public List<String> hostList(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.hostList(key);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @Nullable
    public String hostString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.hostString(key);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @NotNull
    public List<String> hostTargetList(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.hostTargetList(key);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @Nullable
    public String hostTargetString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.hostTargetString(key);
    }

    @Override // org.jetbrains.kotlin.konan.target.LinkerFlags
    @Nullable
    public String provideCompilerRtLibrary(@NotNull String libraryName, boolean isDynamic) {
        String absolutePath;
        String absolutePath2;
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        if (isDynamic) {
            throw new IllegalArgumentException("Dynamic compiler rt librares are unsupported");
        }
        File file = (File) CollectionsKt.firstOrNull((List) new File(getAbsoluteLlvmHome() + "/lib/clang/").getListFiles());
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            File file2 = (File) CollectionsKt.firstOrNull((List) new File(absolutePath + "/lib/").getListFiles());
            if (file2 != null && (absolutePath2 = file2.getAbsolutePath()) != null) {
                File file3 = new File(absolutePath2 + "/libclang_rt." + libraryName + "-x86_64.a");
                if (file3.getExists()) {
                    return file3.getAbsolutePath();
                }
                return absolutePath2 + "/libclang_rt." + libraryName + ".a";
            }
        }
        return null;
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @NotNull
    public List<String> targetList(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.targetList(key);
    }

    @Override // org.jetbrains.kotlin.konan.properties.TargetableExternalStorage
    @Nullable
    public String targetString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.targetString(key);
    }
}
