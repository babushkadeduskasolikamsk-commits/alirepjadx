package org.jetbrains.kotlin.konan.target;

import com.taobao.orange.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.TempFiles;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u00060\u0006j\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u001b\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006'"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/LinkerArguments;", "", "tempFiles", "Lorg/jetbrains/kotlin/konan/TempFiles;", "objectFiles", "", "", "Lorg/jetbrains/kotlin/konan/target/ObjectFile;", "executable", "Lorg/jetbrains/kotlin/konan/target/ExecutableFile;", "libraries", "linkerArgs", "optimize", "", BuildConfig.BUILD_TYPE, "kind", "Lorg/jetbrains/kotlin/konan/target/LinkerOutputKind;", "outputDsymBundle", "mimallocEnabled", "sanitizer", "Lorg/jetbrains/kotlin/konan/target/SanitizerKind;", "(Lorg/jetbrains/kotlin/konan/TempFiles;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLorg/jetbrains/kotlin/konan/target/LinkerOutputKind;Ljava/lang/String;ZLorg/jetbrains/kotlin/konan/target/SanitizerKind;)V", "getDebug", "()Z", "getExecutable", "()Ljava/lang/String;", "getKind", "()Lorg/jetbrains/kotlin/konan/target/LinkerOutputKind;", "getLibraries", "()Ljava/util/List;", "getLinkerArgs", "getMimallocEnabled", "getObjectFiles", "getOptimize", "getOutputDsymBundle", "getSanitizer", "()Lorg/jetbrains/kotlin/konan/target/SanitizerKind;", "getTempFiles", "()Lorg/jetbrains/kotlin/konan/TempFiles;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class LinkerArguments {
    private final boolean debug;

    @NotNull
    private final String executable;

    @NotNull
    private final LinkerOutputKind kind;

    @NotNull
    private final List<String> libraries;

    @NotNull
    private final List<String> linkerArgs;
    private final boolean mimallocEnabled;

    @NotNull
    private final List<String> objectFiles;
    private final boolean optimize;

    @NotNull
    private final String outputDsymBundle;

    @Nullable
    private final SanitizerKind sanitizer;

    @NotNull
    private final TempFiles tempFiles;

    public LinkerArguments(@NotNull TempFiles tempFiles, @NotNull List<String> objectFiles, @NotNull String executable, @NotNull List<String> libraries, @NotNull List<String> linkerArgs, boolean z11, boolean z12, @NotNull LinkerOutputKind kind, @NotNull String outputDsymBundle, boolean z13, @Nullable SanitizerKind sanitizerKind) {
        Intrinsics.checkNotNullParameter(tempFiles, "tempFiles");
        Intrinsics.checkNotNullParameter(objectFiles, "objectFiles");
        Intrinsics.checkNotNullParameter(executable, "executable");
        Intrinsics.checkNotNullParameter(libraries, "libraries");
        Intrinsics.checkNotNullParameter(linkerArgs, "linkerArgs");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(outputDsymBundle, "outputDsymBundle");
        this.tempFiles = tempFiles;
        this.objectFiles = objectFiles;
        this.executable = executable;
        this.libraries = libraries;
        this.linkerArgs = linkerArgs;
        this.optimize = z11;
        this.debug = z12;
        this.kind = kind;
        this.outputDsymBundle = outputDsymBundle;
        this.mimallocEnabled = z13;
        this.sanitizer = sanitizerKind;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    @NotNull
    public final String getExecutable() {
        return this.executable;
    }

    @NotNull
    public final LinkerOutputKind getKind() {
        return this.kind;
    }

    @NotNull
    public final List<String> getLibraries() {
        return this.libraries;
    }

    @NotNull
    public final List<String> getLinkerArgs() {
        return this.linkerArgs;
    }

    public final boolean getMimallocEnabled() {
        return this.mimallocEnabled;
    }

    @NotNull
    public final List<String> getObjectFiles() {
        return this.objectFiles;
    }

    public final boolean getOptimize() {
        return this.optimize;
    }

    @NotNull
    public final String getOutputDsymBundle() {
        return this.outputDsymBundle;
    }

    @Nullable
    public final SanitizerKind getSanitizer() {
        return this.sanitizer;
    }

    @NotNull
    public final TempFiles getTempFiles() {
        return this.tempFiles;
    }

    public /* synthetic */ LinkerArguments(TempFiles tempFiles, List list, String str, List list2, List list3, boolean z11, boolean z12, LinkerOutputKind linkerOutputKind, String str2, boolean z13, SanitizerKind sanitizerKind, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(tempFiles, list, str, list2, list3, z11, z12, linkerOutputKind, str2, z13, (i11 & 1024) != 0 ? null : sanitizerKind);
    }
}
