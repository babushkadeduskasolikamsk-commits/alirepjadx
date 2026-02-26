package org.jetbrains.kotlin.konan.target;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.accs.common.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.lang.ProcessBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.TempFiles;
import org.jetbrains.kotlin.konan.exec.Command;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.file.FileKt;
import org.jetbrains.kotlin.konan.file.NativeFileTypeKt;
import org.jetbrains.kotlin.konan.target.RelocationModeFlags;

@Metadata(m57990d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010\\\u001a\u00020\u00062\b\u0010]\u001a\u0004\u0018\u00010\u0006H\u0096\u0001J\t\u0010^\u001a\u00020_H\u0096\u0001J\u001a\u0010`\u001a\u00020a2\n\u0010b\u001a\u00060\u0006j\u0002`c2\u0006\u0010d\u001a\u00020\u0006J \u0010e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\n\u0010b\u001a\u00060\u0006j\u0002`c2\u0006\u0010d\u001a\u00020\u0006J\u0016\u0010f\u001a\u00020g2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0002J\u001c\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0016J\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010l\u001a\u00020\u0006H\u0096\u0001J\u0013\u0010m\u001a\u0004\u0018\u00010\u00062\u0006\u0010l\u001a\u00020\u0006H\u0096\u0001J\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010l\u001a\u00020\u0006H\u0096\u0001J\u0013\u0010o\u001a\u0004\u0018\u00010\u00062\u0006\u0010l\u001a\u00020\u0006H\u0096\u0001J\u000e\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0002J,\u0010q\u001a\b\u0012\u0004\u0012\u00020a0\u00102\u0010\u0010r\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`s0\u00102\n\u0010t\u001a\u00060\u0006j\u0002`sH\u0016J\u001a\u0010u\u001a\u0004\u0018\u00010\u00062\u0006\u0010v\u001a\u00020\u00062\u0006\u0010w\u001a\u00020xH\u0016J \u0010y\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010z\u001a\u00020x2\b\u0010{\u001a\u0004\u0018\u00010|H\u0002J\u0017\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010l\u001a\u00020\u0006H\u0096\u0001J\u0013\u0010~\u001a\u0004\u0018\u00010\u00062\u0006\u0010l\u001a\u00020\u0006H\u0096\u0001J\u0013\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020a0\u0010*\u00030\u0080\u0001H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010\u0012R\u001d\u0010!\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010\bR\u001d\u0010%\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b&\u0010\bR\u000e\u0010(\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\u00020*8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020*8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0016\u0010/\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u0010\bR\u000e\u00101\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u0010\u0012R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b6\u0010\u0012R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u0010\u0012R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010\u0012R\u0016\u0010;\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u0010\bR\u0016\u0010=\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b>\u0010\bR\u0016\u0010?\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b@\u0010\bR\u0014\u0010A\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010\bR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bD\u0010\u0012R\u0014\u0010E\u001a\u00020\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u0010\bR\u0014\u0010G\u001a\u00020*8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bH\u0010,R\u000e\u0010I\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bK\u0010\u0012R\u0012\u0010L\u001a\u00020MX\u0096\u0005¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0016\u0010P\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bQ\u0010\bR\u0016\u0010R\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bS\u0010\bR\u0016\u0010T\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010\bR\u0016\u0010V\u001a\u0004\u0018\u00010\u00068VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bW\u0010\bR\u0014\u0010X\u001a\u00020Y8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006\u0081\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/MacOSBasedLinker;", "Lorg/jetbrains/kotlin/konan/target/LinkerFlags;", "Lorg/jetbrains/kotlin/konan/target/AppleConfigurables;", "targetProperties", "(Lorg/jetbrains/kotlin/konan/target/AppleConfigurables;)V", "absoluteAdditionalToolsDir", "", "getAbsoluteAdditionalToolsDir", "()Ljava/lang/String;", "absoluteLlvmHome", "getAbsoluteLlvmHome", "absoluteTargetSysRoot", "getAbsoluteTargetSysRoot", "absoluteTargetToolchain", "getAbsoluteTargetToolchain", "additionalCacheFlags", "", "getAdditionalCacheFlags", "()Ljava/util/List;", "additionalToolsDir", "getAdditionalToolsDir", "arch", "getArch", "cacheableTargets", "getCacheableTargets", "clangDebugFlags", "getClangDebugFlags", "clangFlags", "getClangFlags", "clangNooptFlags", "getClangNooptFlags", "clangOptFlags", "getClangOptFlags", "compilerRtDir", "getCompilerRtDir", "compilerRtDir$delegate", "Lkotlin/Lazy;", "compilerRtLibrary", "getCompilerRtLibrary", "compilerRtLibrary$delegate", "dsymutil", "dynamicLibraryRelocationMode", "Lorg/jetbrains/kotlin/konan/target/RelocationModeFlags$Mode;", "getDynamicLibraryRelocationMode", "()Lorg/jetbrains/kotlin/konan/target/RelocationModeFlags$Mode;", "executableRelocationMode", "getExecutableRelocationMode", "libffiDir", "getLibffiDir", "libtool", "linker", "linkerDynamicFlags", "getLinkerDynamicFlags", "linkerKonanFlags", "getLinkerKonanFlags", "linkerNoDebugFlags", "getLinkerNoDebugFlags", "linkerOptimizationFlags", "getLinkerOptimizationFlags", "llvmHome", "getLlvmHome", "llvmInlineThreshold", "getLlvmInlineThreshold", "llvmVersion", "getLlvmVersion", "osVersionMin", "getOsVersionMin", "runtimeDefinitions", "getRuntimeDefinitions", Constants.KEY_SDK_VERSION, "getSdkVersion", "staticLibraryRelocationMode", "getStaticLibraryRelocationMode", "strip", "stripFlags", "getStripFlags", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "getTarget", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "targetCpu", "getTargetCpu", "targetCpuFeatures", "getTargetCpuFeatures", "targetSysRoot", "getTargetSysRoot", "targetToolchain", "getTargetToolchain", "targetTriple", "Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "getTargetTriple", "()Lorg/jetbrains/kotlin/konan/target/TargetTriple;", "absolute", "value", "downloadDependencies", "", "dsymUtilCommand", "Lorg/jetbrains/kotlin/konan/exec/Command;", "executable", "Lorg/jetbrains/kotlin/konan/target/ExecutableFile;", "outputDsymBundle", "dsymutilCommand", "executeCommandWithFilter", "", "command", "filterStaticLibraries", "binaries", "hostList", ExperimentGroupDO.COLUMN_KEY, "hostString", "hostTargetList", "hostTargetString", "platformVersionFlags", "preLinkCommands", "objectFiles", "Lorg/jetbrains/kotlin/konan/target/ObjectFile;", "output", "provideCompilerRtLibrary", "libraryName", "isDynamic", "", "rpath", "dynamic", "sanitizer", "Lorg/jetbrains/kotlin/konan/target/SanitizerKind;", "targetList", "targetString", "finalLinkCommands", "Lorg/jetbrains/kotlin/konan/target/LinkerArguments;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nLinker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Linker.kt\norg/jetbrains/kotlin/konan/target/MacOSBasedLinker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,519:1\n774#2:520\n865#2,2:521\n1374#2:528\n1460#2,5:529\n1#3:523\n37#4:524\n36#4,3:525\n*S KotlinDebug\n*F\n+ 1 Linker.kt\norg/jetbrains/kotlin/konan/target/MacOSBasedLinker\n*L\n216#1:520\n216#1:521,2\n320#1:528\n320#1:529,5\n299#1:524\n299#1:525,3\n*E\n"})
/* loaded from: classes6.dex */
public final class MacOSBasedLinker extends LinkerFlags implements AppleConfigurables {
    private final /* synthetic */ AppleConfigurables $$delegate_0;

    /* renamed from: compilerRtDir$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy compilerRtDir;

    /* renamed from: compilerRtLibrary$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy compilerRtLibrary;

    @NotNull
    private final String dsymutil;

    @NotNull
    private final String libtool;

    @NotNull
    private final String linker;

    @NotNull
    private final String strip;

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Family.values().length];
            try {
                iArr[Family.IOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Family.WATCHOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Family.TVOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Family.OSX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SanitizerKind.values().length];
            try {
                iArr2[SanitizerKind.ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SanitizerKind.THREAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MacOSBasedLinker(@NotNull AppleConfigurables targetProperties) {
        super(targetProperties);
        Intrinsics.checkNotNullParameter(targetProperties, "targetProperties");
        this.$$delegate_0 = targetProperties;
        this.libtool = getAbsoluteTargetToolchain() + "/bin/libtool";
        this.linker = getAbsoluteTargetToolchain() + "/bin/ld";
        this.strip = getAbsoluteTargetToolchain() + "/bin/strip";
        this.dsymutil = getAbsoluteTargetToolchain() + "/bin/dsymutil";
        this.compilerRtDir = LazyKt.lazy(new Function0<String>() { // from class: org.jetbrains.kotlin.konan.target.MacOSBasedLinker$compilerRtDir$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                File file = (File) CollectionsKt.firstOrNull((List) new File(this.this$0.getAbsoluteTargetToolchain() + "/lib/clang/").getListFiles());
                String absolutePath = file != null ? file.getAbsolutePath() : null;
                if (absolutePath == null) {
                    return null;
                }
                return absolutePath + "/lib/darwin/";
            }
        });
        this.compilerRtLibrary = LazyKt.lazy(new Function0<String>() { // from class: org.jetbrains.kotlin.konan.target.MacOSBasedLinker$compilerRtLibrary$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return LinkerFlags.provideCompilerRtLibrary$default(this.this$0, "", false, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int executeCommandWithFilter(List<String> command) throws IOException {
        ProcessBuilder processBuilder = new ProcessBuilder(command);
        boolean zAreEqual = Intrinsics.areEqual(command.get(0), this.dsymutil);
        ProcessBuilder.Redirect redirect = ProcessBuilder.Redirect.INHERIT;
        processBuilder.redirectOutput(redirect);
        processBuilder.redirectInput(redirect);
        if (!zAreEqual) {
            processBuilder.redirectError(redirect);
        }
        Process processStart = processBuilder.start();
        if (zAreEqual) {
            BufferedReader bufferedReader = FileKt.bufferedReader(processStart.getErrorStream());
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (!StringsKt.contains$default((CharSequence) line, (CharSequence) "warning: could not find object file symbol for symbol _main", false, 2, (Object) null)) {
                    System.err.println(line);
                }
            }
            bufferedReader.close();
        }
        return processStart.waitFor();
    }

    private final String getCompilerRtDir() {
        return (String) this.compilerRtDir.getValue();
    }

    private final String getCompilerRtLibrary() {
        return (String) this.compilerRtLibrary.getValue();
    }

    private final List<String> platformVersionFlags() {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add("-platform_version");
        StringBuilder sb2 = new StringBuilder();
        int i11 = WhenMappings.$EnumSwitchMapping$0[getTarget().getFamily().ordinal()];
        if (i11 == 1) {
            str = "ios";
        } else if (i11 == 2) {
            str = "watchos";
        } else if (i11 == 3) {
            str = "tvos";
        } else {
            if (i11 != 4) {
                throw new IllegalStateException(("Unexpected Apple target family: " + getTarget().getFamily()).toString());
            }
            str = "macos";
        }
        sb2.append(str);
        sb2.append(TargetTripleKt.isSimulator(getTargetTriple()) ? "-simulator" : "");
        arrayList.add(sb2.toString());
        arrayList.add(getOsVersionMin() + ".0");
        arrayList.add(getSdkVersion());
        return CollectionsKt.toList(arrayList);
    }

    private final List<String> rpath(boolean dynamic, SanitizerKind sanitizer) {
        String str;
        int i11 = WhenMappings.$EnumSwitchMapping$0[getTarget().getFamily().ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            str = "@executable_path/Frameworks";
        } else {
            if (i11 != 4) {
                throw new IllegalStateException(getTarget().toString());
            }
            str = "@executable_path/../Frameworks";
        }
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{str, dynamic ? "@loader_path/Frameworks" : null, sanitizer != null ? getCompilerRtDir() : null});
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOfNotNull.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new String[]{"-rpath", (String) it.next()}));
        }
        return arrayList;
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

    @NotNull
    public final Command dsymUtilCommand(@NotNull String executable, @NotNull String outputDsymBundle) {
        Intrinsics.checkNotNullParameter(executable, "executable");
        Intrinsics.checkNotNullParameter(outputDsymBundle, "outputDsymBundle");
        return new Command(dsymutilCommand(executable, outputDsymBundle)) { // from class: org.jetbrains.kotlin.konan.target.MacOSBasedLinker.dsymUtilCommand.1
            {
                java.io.File file = null;
                int i11 = 2;
                byte b11 = 0 == true ? 1 : 0;
            }

            @Override // org.jetbrains.kotlin.konan.exec.Command
            public int runProcess() {
                return MacOSBasedLinker.this.executeCommandWithFilter(getCommand());
            }
        };
    }

    @NotNull
    public final List<String> dsymutilCommand(@NotNull String executable, @NotNull String outputDsymBundle) {
        Intrinsics.checkNotNullParameter(executable, "executable");
        Intrinsics.checkNotNullParameter(outputDsymBundle, "outputDsymBundle");
        return CollectionsKt.listOf((Object[]) new String[]{this.dsymutil, executable, "-o", outputDsymBundle});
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
    public List<Command> finalLinkCommands(@NotNull LinkerArguments linkerArguments) throws IOException {
        List<String> listListOf;
        Intrinsics.checkNotNullParameter(linkerArguments, "<this>");
        if (linkerArguments.getLibraries().isEmpty()) {
            listListOf = linkerArguments.getLibraries();
        } else {
            File fileCreate$default = TempFiles.create$default(linkerArguments.getTempFiles(), "libraries", null, 2, null);
            fileCreate$default.writeLines(linkerArguments.getLibraries());
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"-filelist", fileCreate$default.getAbsolutePath()});
        }
        if (linkerArguments.getKind() == LinkerOutputKind.STATIC_LIBRARY) {
            if (linkerArguments.getSanitizer() != null) {
                throw new IllegalArgumentException("Sanitizers are unsupported");
            }
            Command command = new Command(this.libtool);
            command.unaryPlus("-static");
            command.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-o", linkerArguments.getExecutable()}));
            command.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-arch_only", getArch()}));
            command.unaryPlus(linkerArguments.getObjectFiles());
            command.unaryPlus(listListOf);
            return CollectionsKt.listOf(command);
        }
        boolean z11 = linkerArguments.getKind() == LinkerOutputKind.DYNAMIC_LIBRARY;
        ArrayList arrayList = new ArrayList();
        Command command2 = new Command(this.linker);
        command2.unaryPlus("-demangle");
        command2.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-dynamic", "-arch", getArch()}));
        command2.unaryPlus(platformVersionFlags());
        command2.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-syslibroot", getAbsoluteTargetSysRoot(), "-o", linkerArguments.getExecutable()}));
        command2.unaryPlus(linkerArguments.getObjectFiles());
        if (linkerArguments.getOptimize()) {
            command2.unaryPlus(getLinkerOptimizationFlags());
        }
        if (!linkerArguments.getDebug()) {
            command2.unaryPlus(getLinkerNoDebugFlags());
        }
        if (z11) {
            command2.unaryPlus(getLinkerDynamicFlags());
        }
        command2.unaryPlus(getLinkerKonanFlags());
        if (getCompilerRtLibrary() != null) {
            String compilerRtLibrary = getCompilerRtLibrary();
            Intrinsics.checkNotNull(compilerRtLibrary);
            command2.unaryPlus(compilerRtLibrary);
        }
        command2.unaryPlus(listListOf);
        command2.unaryPlus(linkerArguments.getLinkerArgs());
        command2.unaryPlus(rpath(z11, linkerArguments.getSanitizer()));
        SanitizerKind sanitizer = linkerArguments.getSanitizer();
        int i11 = sanitizer == null ? -1 : WhenMappings.$EnumSwitchMapping$1[sanitizer.ordinal()];
        if (i11 == 1) {
            String strProvideCompilerRtLibrary = provideCompilerRtLibrary("asan", true);
            Intrinsics.checkNotNull(strProvideCompilerRtLibrary);
            command2.unaryPlus(strProvideCompilerRtLibrary);
        } else if (i11 == 2) {
            String strProvideCompilerRtLibrary2 = provideCompilerRtLibrary("tsan", true);
            Intrinsics.checkNotNull(strProvideCompilerRtLibrary2);
            command2.unaryPlus(strProvideCompilerRtLibrary2);
        }
        arrayList.add(command2);
        if (linkerArguments.getDebug()) {
            arrayList.add(dsymUtilCommand(linkerArguments.getExecutable(), linkerArguments.getOutputDsymBundle()));
            if (linkerArguments.getOptimize()) {
                SpreadBuilder spreadBuilder = new SpreadBuilder(3);
                spreadBuilder.add(this.strip);
                spreadBuilder.addSpread(getStripFlags().toArray(new String[0]));
                spreadBuilder.add(linkerArguments.getExecutable());
                arrayList.add(new Command((String[]) spreadBuilder.toArray(new String[spreadBuilder.size()])));
            }
        }
        return arrayList;
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    @NotNull
    public String getAbsoluteAdditionalToolsDir() {
        return this.$$delegate_0.getAbsoluteAdditionalToolsDir();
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

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    @Nullable
    public String getAdditionalToolsDir() {
        return this.$$delegate_0.getAdditionalToolsDir();
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    @NotNull
    public String getArch() {
        return this.$$delegate_0.getArch();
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

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    @NotNull
    public String getOsVersionMin() {
        return this.$$delegate_0.getOsVersionMin();
    }

    @Override // org.jetbrains.kotlin.konan.target.Configurables
    @NotNull
    public List<String> getRuntimeDefinitions() {
        return this.$$delegate_0.getRuntimeDefinitions();
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    @NotNull
    public String getSdkVersion() {
        return this.$$delegate_0.getSdkVersion();
    }

    @Override // org.jetbrains.kotlin.konan.target.RelocationModeFlags
    @NotNull
    public RelocationModeFlags.Mode getStaticLibraryRelocationMode() {
        return this.$$delegate_0.getStaticLibraryRelocationMode();
    }

    @Override // org.jetbrains.kotlin.konan.target.AppleConfigurables
    @NotNull
    public List<String> getStripFlags() {
        return this.$$delegate_0.getStripFlags();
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
    @NotNull
    public List<Command> preLinkCommands(@NotNull List<String> objectFiles, @NotNull String output) {
        Intrinsics.checkNotNullParameter(objectFiles, "objectFiles");
        Intrinsics.checkNotNullParameter(output, "output");
        Command command = new Command(this.linker);
        command.unaryPlus("-r");
        command.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-arch", getArch()}));
        command.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-syslibroot", getAbsoluteTargetSysRoot()}));
        command.unaryPlus(objectFiles);
        command.unaryPlus(CollectionsKt.listOf((Object[]) new String[]{"-o", output}));
        return CollectionsKt.listOf(command);
    }

    @Override // org.jetbrains.kotlin.konan.target.LinkerFlags
    @Nullable
    public String provideCompilerRtLibrary(@NotNull String libraryName, boolean isDynamic) {
        String str;
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        int i11 = WhenMappings.$EnumSwitchMapping$0[getTarget().getFamily().ordinal()];
        if (i11 == 1) {
            str = "ios";
        } else if (i11 == 2) {
            str = "watchos";
        } else if (i11 == 3) {
            str = "tvos";
        } else {
            if (i11 != 4) {
                throw new IllegalStateException(("Target " + getTarget() + " is unsupported").toString());
            }
            str = "osx";
        }
        String str2 = "";
        String str3 = TargetTripleKt.isSimulator(getTargetTriple()) ? "sim" : "";
        String compilerRtDir = getCompilerRtDir();
        if (libraryName.length() != 0) {
            str2 = libraryName + '_';
        }
        String str4 = isDynamic ? "_dynamic.dylib" : ".a";
        if (compilerRtDir == null) {
            return null;
        }
        return compilerRtDir + "/libclang_rt." + str2 + str + str3 + str4;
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
