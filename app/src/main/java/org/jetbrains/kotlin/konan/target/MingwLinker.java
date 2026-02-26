package org.jetbrains.kotlin.konan.target;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.ArrayList;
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
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.konan.target.RelocationModeFlags;

@Metadata(m57990d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010[\u001a\u00020\u00062\b\u0010\\\u001a\u0004\u0018\u00010\u0006H\u0096\u0001J\t\u0010]\u001a\u00020^H\u0096\u0001J\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0016J\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010b\u001a\u00020\u0006H\u0096\u0001J\u0013\u0010c\u001a\u0004\u0018\u00010\u00062\u0006\u0010b\u001a\u00020\u0006H\u0096\u0001J\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010b\u001a\u00020\u0006H\u0096\u0001J\u0013\u0010e\u001a\u0004\u0018\u00010\u00062\u0006\u0010b\u001a\u00020\u0006H\u0096\u0001J\u001a\u0010f\u001a\u0004\u0018\u00010\u00062\u0006\u0010g\u001a\u00020\u00062\u0006\u0010h\u001a\u00020RH\u0016J\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010b\u001a\u00020\u0006H\u0096\u0001J\u0013\u0010j\u001a\u0004\u0018\u00010\u00062\u0006\u0010b\u001a\u00020\u0006H\u0096\u0001J\u0012\u0010k\u001a\b\u0012\u0004\u0012\u00020l0\u0010*\u00020mH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0016\u0010%\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010\bR\u0014\u0010'\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b(\u0010\bR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b*\u0010\u0012R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010\u0012R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010\u0012R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u0010\u0012R\u0016\u00101\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b2\u0010\bR\u0016\u00103\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u0010\bR\u0016\u00105\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b6\u0010\bR\u0012\u00107\u001a\u000208X\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u0010\bR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b>\u0010\u0012R\u0014\u0010?\u001a\u00020 8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b@\u0010\"R\u0012\u0010A\u001a\u00020BX\u0096\u0005¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0016\u0010E\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u0010\bR\u0016\u0010G\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bH\u0010\bR\u0016\u0010I\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010\bR\u0016\u0010K\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u0010\bR\u0014\u0010M\u001a\u00020N8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0012\u0010U\u001a\u00020VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010Y\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010\b¨\u0006n"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/MingwLinker;", "Lorg/jetbrains/kotlin/konan/target/LinkerFlags;", "Lorg/jetbrains/kotlin/konan/target/MingwConfigurables;", "targetProperties", "(Lorg/jetbrains/kotlin/konan/target/MingwConfigurables;)V", "absoluteLinker", "", "getAbsoluteLinker", "()Ljava/lang/String;", "absoluteLlvmHome", "getAbsoluteLlvmHome", "absoluteTargetSysRoot", "getAbsoluteTargetSysRoot", "absoluteTargetToolchain", "getAbsoluteTargetToolchain", "additionalCacheFlags", "", "getAdditionalCacheFlags", "()Ljava/util/List;", "ar", "cacheableTargets", "getCacheableTargets", "clang", "clangDebugFlags", "getClangDebugFlags", "clangFlags", "getClangFlags", "clangNooptFlags", "getClangNooptFlags", "clangOptFlags", "getClangOptFlags", "dynamicLibraryRelocationMode", "Lorg/jetbrains/kotlin/konan/target/RelocationModeFlags$Mode;", "getDynamicLibraryRelocationMode", "()Lorg/jetbrains/kotlin/konan/target/RelocationModeFlags$Mode;", "executableRelocationMode", "getExecutableRelocationMode", "libffiDir", "getLibffiDir", "linker", "getLinker", "linkerDynamicFlags", "getLinkerDynamicFlags", "linkerKonanFlags", "getLinkerKonanFlags", "linkerNoDebugFlags", "getLinkerNoDebugFlags", "linkerOptimizationFlags", "getLinkerOptimizationFlags", "llvmHome", "getLlvmHome", "llvmInlineThreshold", "getLlvmInlineThreshold", "llvmVersion", "getLlvmVersion", "msvc", "Lorg/jetbrains/kotlin/konan/target/Msvc;", "getMsvc", "()Lorg/jetbrains/kotlin/konan/target/Msvc;", "msvcParts", "getMsvcParts", "runtimeDefinitions", "getRuntimeDefinitions", "staticLibraryRelocationMode", "getStaticLibraryRelocationMode", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getTarget", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "targetCpu", "getTargetCpu", "targetCpuFeatures", "getTargetCpuFeatures", "targetSysRoot", "getTargetSysRoot", "targetToolchain", "getTargetToolchain", "targetTriple", "Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "getTargetTriple", "()Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "useCompilerDriverAsLinker", "", "getUseCompilerDriverAsLinker", "()Z", "windowsKit", "Lorg/jetbrains/kotlin/konan/target/WindowsKit;", "getWindowsKit", "()Lorg/jetbrains/kotlin/konan/target/WindowsKit;", "windowsKitParts", "getWindowsKitParts", "absolute", "value", "downloadDependencies", "", "filterStaticLibraries", "binaries", "hostList", ExperimentGroupDO.COLUMN_KEY, "hostString", "hostTargetList", "hostTargetString", "provideCompilerRtLibrary", "libraryName", "isDynamic", "targetList", "targetString", "finalLinkCommands", "Lorg/jetbrains/kotlin/konan/exec/Command;", "Lorg/jetbrains/kotlin/konan/target/LinkerArguments;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLinker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Linker.kt\norg/jetbrains/kotlin/konan/target/MingwLinker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,519:1\n774#2:520\n865#2,2:521\n827#2:523\n855#2,2:524\n*S KotlinDebug\n*F\n+ 1 Linker.kt\norg/jetbrains/kotlin/konan/target/MingwLinker\n*L\n458#1:520\n458#1:521,2\n503#1:523\n503#1:524,2\n*E\n"})
/* loaded from: classes6.dex */
public final class MingwLinker extends LinkerFlags implements MingwConfigurables {
    private final /* synthetic */ MingwConfigurables $$delegate_0;

    @NotNull
    private final String ar;

    @NotNull
    private final String clang;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MingwLinker(@NotNull MingwConfigurables targetProperties) {
        String str;
        super(targetProperties);
        Intrinsics.checkNotNullParameter(targetProperties, "targetProperties");
        this.$$delegate_0 = targetProperties;
        if (HostManager.INSTANCE.getHostIsMingw()) {
            str = getAbsoluteTargetToolchain() + "/bin/ar";
        } else {
            str = getAbsoluteLlvmHome() + "/bin/llvm-ar";
        }
        this.ar = str;
        this.clang = getAbsoluteLlvmHome() + "/bin/clang++";
    }

    private static final Command finalLinkCommands$constructLinkerArguments(Command command, MingwLinker mingwLinker, LinkerArguments linkerArguments, boolean z11, List<String> list, List<String> list2) {
        command.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"--sysroot", mingwLinker.getAbsoluteTargetSysRoot()}));
        command.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-target", mingwLinker.getTargetTriple().toString()}));
        command.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-o", linkerArguments.getExecutable()}));
        command.unaryPlus(linkerArguments.getObjectFiles());
        if (linkerArguments.getOptimize() && !z11) {
            command.unaryPlus(mingwLinker.getLinkerOptimizationFlags());
        }
        if (!linkerArguments.getDebug()) {
            command.unaryPlus(mingwLinker.getLinkerNoDebugFlags());
        }
        if (z11) {
            command.unaryPlus(mingwLinker.getLinkerDynamicFlags());
        }
        command.unaryPlus(linkerArguments.getLibraries());
        command.unaryPlus(linkerArguments.getLinkerArgs());
        List<String> linkerKonanFlags = mingwLinker.getLinkerKonanFlags();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkerKonanFlags) {
            if (!list2.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        command.unaryPlus(arrayList);
        command.unaryPlus(list);
        return command;
    }

    public static /* synthetic */ Command finalLinkCommands$constructLinkerArguments$default(Command command, MingwLinker mingwLinker, LinkerArguments linkerArguments, boolean z11, List list, List list2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        List list3 = list;
        if ((i11 & 16) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return finalLinkCommands$constructLinkerArguments(command, mingwLinker, linkerArguments, z11, list3, list2);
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
            String str = (String) obj;
            if (NativeFileTypeKt.isWindowsStaticLib(str) || NativeFileTypeKt.isUnixStaticLib(str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // org.jetbrains.kotlin.konan.target.LinkerFlags
    @NotNull
    public List<Command> finalLinkCommands(@NotNull LinkerArguments linkerArguments) {
        Intrinsics.checkNotNullParameter(linkerArguments, "<this>");
        if (linkerArguments.getSanitizer() != null) {
            throw new IllegalArgumentException("Sanitizers are unsupported");
        }
        if (linkerArguments.getKind() == LinkerOutputKind.STATIC_LIBRARY) {
            return LinkerKt.staticGnuArCommands(this.ar, linkerArguments.getExecutable(), linkerArguments.getObjectFiles(), linkerArguments.getLibraries());
        }
        boolean z11 = linkerArguments.getKind() == LinkerOutputKind.DYNAMIC_LIBRARY;
        return CollectionsKt.listOf(finalLinkCommands$constructLinkerArguments$default(new Command(this.clang), this, linkerArguments, z11, CollectionsKt.listOf("-fuse-ld=" + getAbsoluteLinker()), null, 16, null));
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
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

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    @NotNull
    public RelocationModeFlags.Mode getDynamicLibraryRelocationMode() {
        return this.$$delegate_0.getDynamicLibraryRelocationMode();
    }

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    @NotNull
    public RelocationModeFlags.Mode getExecutableRelocationMode() {
        return this.$$delegate_0.getExecutableRelocationMode();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @Nullable
    public String getLibffiDir() {
        return this.$$delegate_0.getLibffiDir();
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    @NotNull
    public String getLinker() {
        return this.$$delegate_0.getLinker();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getLinkerDynamicFlags() {
        return this.$$delegate_0.getLinkerDynamicFlags();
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

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    @NotNull
    public Msvc getMsvc() {
        return this.$$delegate_0.getMsvc();
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    @NotNull
    public String getMsvcParts() {
        return this.$$delegate_0.getMsvcParts();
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

    @Override // org.jetbrains.kotlin.konan.target.LinkerFlags
    public boolean getUseCompilerDriverAsLinker() {
        return true;
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    @NotNull
    public WindowsKit getWindowsKit() {
        return this.$$delegate_0.getWindowsKit();
    }

    @Override // org.jetbrains.kotlin.konan.target.MingwConfigurables
    @NotNull
    public String getWindowsKitParts() {
        return this.$$delegate_0.getWindowsKitParts();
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
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        if (isDynamic) {
            throw new IllegalArgumentException("Dynamic compiler rt librares are unsupported");
        }
        if (!Intrinsics.areEqual(getTarget(), KonanTarget.MINGW_X64.INSTANCE)) {
            throw new IllegalStateException((getTarget() + " is not supported.").toString());
        }
        File file = (File) CollectionsKt.firstOrNull((List) new File(getAbsoluteLlvmHome() + "/lib/clang/").getListFiles());
        String absolutePath = file != null ? file.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        return absolutePath + "/lib/windows/libclang_rt." + libraryName + "-x86_64.a";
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
