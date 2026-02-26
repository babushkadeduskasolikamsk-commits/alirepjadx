package org.jetbrains.kotlin.konan.target;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.exec.Command;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J,\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0010\u0010\u0012\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u00130\f2\n\u0010\u0014\u001a\u00060\rj\u0002`\u0013H\u0016J\u001c\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\bH\u0016J\u0012\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\f*\u00020\u0019H&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/LinkerFlags;", "", "configurables", "Lorg/jetbrains/kotlin/konan/target/Configurables;", "(Lorg/jetbrains/kotlin/konan/target/Configurables;)V", "getConfigurables", "()Lorg/jetbrains/kotlin/konan/target/Configurables;", "useCompilerDriverAsLinker", "", "getUseCompilerDriverAsLinker", "()Z", "filterStaticLibraries", "", "", "binaries", "linkStaticLibraries", "preLinkCommands", "Lorg/jetbrains/kotlin/konan/exec/Command;", "objectFiles", "Lorg/jetbrains/kotlin/konan/target/ObjectFile;", "output", "provideCompilerRtLibrary", "libraryName", "isDynamic", "finalLinkCommands", "Lorg/jetbrains/kotlin/konan/target/LinkerArguments;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public abstract class LinkerFlags {

    @NotNull
    private final Configurables configurables;

    public LinkerFlags(@NotNull Configurables configurables) {
        Intrinsics.checkNotNullParameter(configurables, "configurables");
        this.configurables = configurables;
    }

    public static /* synthetic */ String provideCompilerRtLibrary$default(LinkerFlags linkerFlags, String str, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideCompilerRtLibrary");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return linkerFlags.provideCompilerRtLibrary(str, z11);
    }

    @NotNull
    public abstract List<String> filterStaticLibraries(@NotNull List<String> binaries);

    @NotNull
    public abstract List<Command> finalLinkCommands(@NotNull LinkerArguments linkerArguments);

    @NotNull
    public final Configurables getConfigurables() {
        return this.configurables;
    }

    public boolean getUseCompilerDriverAsLinker() {
        return false;
    }

    @NotNull
    public List<String> linkStaticLibraries(@NotNull List<String> binaries) {
        Intrinsics.checkNotNullParameter(binaries, "binaries");
        return filterStaticLibraries(binaries);
    }

    @NotNull
    public List<Command> preLinkCommands(@NotNull List<String> objectFiles, @NotNull String output) {
        Intrinsics.checkNotNullParameter(objectFiles, "objectFiles");
        Intrinsics.checkNotNullParameter(output, "output");
        throw new IllegalStateException(("Pre-link is unsupported for " + this.configurables.getTarget() + '.').toString());
    }

    @Nullable
    public String provideCompilerRtLibrary(@NotNull String libraryName, boolean isDynamic) {
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        System.err.println("Can't provide " + libraryName + '.');
        return null;
    }
}
