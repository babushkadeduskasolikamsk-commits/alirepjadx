package org.jetbrains.kotlin.konan.target;

import com.taobao.agoo.control.data.BaseDO;
import com.taobao.orange.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.TempFiles;
import org.jetbrains.kotlin.konan.exec.Command;
import org.jetbrains.kotlin.konan.target.HostManager;

@Metadata(m57990d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001aB\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\bj\u0002`\n2\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\bj\u0002`\f0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0002\u001a~\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00012\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\bj\u0002`\f0\u00052\n\u0010\t\u001a\u00060\bj\u0002`\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\n\u0010\u0019\"\u00020\b2\u00020\b*\n\u0010\u001a\"\u00020\b2\u00020\b¨\u0006\u001b"}, m57991d2 = {"linker", "Lorg/jetbrains/kotlin/konan/target/LinkerFlags;", "configurables", "Lorg/jetbrains/kotlin/konan/target/Configurables;", "staticGnuArCommands", "", "Lorg/jetbrains/kotlin/konan/exec/Command;", "ar", "", "executable", "Lorg/jetbrains/kotlin/konan/target/ExecutableFile;", "objectFiles", "Lorg/jetbrains/kotlin/konan/target/ObjectFile;", "libraries", "finalLinkCommands", "linkerArgs", "optimize", "", BuildConfig.BUILD_TYPE, "kind", "Lorg/jetbrains/kotlin/konan/target/LinkerOutputKind;", "outputDsymBundle", "mimallocEnabled", "sanitizer", "Lorg/jetbrains/kotlin/konan/target/SanitizerKind;", "ExecutableFile", "ObjectFile", "kotlin-native-utils"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class LinkerKt {
    @NotNull
    public static final List<Command> finalLinkCommands(@NotNull LinkerFlags linkerFlags, @NotNull List<String> objectFiles, @NotNull String executable, @NotNull List<String> libraries, @NotNull List<String> linkerArgs, boolean z11, boolean z12, @NotNull LinkerOutputKind kind, @NotNull String outputDsymBundle, boolean z13, @Nullable SanitizerKind sanitizerKind) {
        Intrinsics.checkNotNullParameter(linkerFlags, "<this>");
        Intrinsics.checkNotNullParameter(objectFiles, "objectFiles");
        Intrinsics.checkNotNullParameter(executable, "executable");
        Intrinsics.checkNotNullParameter(libraries, "libraries");
        Intrinsics.checkNotNullParameter(linkerArgs, "linkerArgs");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(outputDsymBundle, "outputDsymBundle");
        return linkerFlags.finalLinkCommands(new LinkerArguments(new TempFiles(null, 1, null), objectFiles, executable, libraries, linkerArgs, z11, z12, kind, outputDsymBundle, z13, sanitizerKind));
    }

    @NotNull
    public static final LinkerFlags linker(@NotNull Configurables configurables) {
        Intrinsics.checkNotNullParameter(configurables, "configurables");
        if (configurables instanceof GccConfigurables) {
            return new GccBasedLinker((GccConfigurables) configurables);
        }
        if (configurables instanceof AppleConfigurables) {
            return new MacOSBasedLinker((AppleConfigurables) configurables);
        }
        if (configurables instanceof AndroidConfigurables) {
            return new AndroidLinker((AndroidConfigurables) configurables);
        }
        if (configurables instanceof MingwConfigurables) {
            return new MingwLinker((MingwConfigurables) configurables);
        }
        throw new IllegalStateException(("Unexpected target: " + configurables.getTarget()).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Command> staticGnuArCommands(String str, String str2, List<String> list, List<String> list2) {
        HostManager.Companion companion = HostManager.INSTANCE;
        if (companion.getHostIsMingw()) {
            String str3 = StringsKt.replace$default(str2, '/', '\\', false, 4, (Object) null) + "__";
            String strReplace$default = StringsKt.replace$default(str, '/', '\\', false, 4, (Object) null);
            Command command = new Command(strReplace$default, "-rucT", str3);
            command.unaryPlus(list);
            command.unaryPlus(list2);
            Unit unit = Unit.INSTANCE;
            Command command2 = new Command(BaseDO.JSON_CMD, "/c");
            command2.unaryPlus("(echo create " + str2 + " & echo addlib " + str3 + " & echo save & echo end) | " + strReplace$default + " -M");
            return CollectionsKt.listOf((Object[]) new Command[]{command, command2, new Command(BaseDO.JSON_CMD, "/c", "del", "/q", str3)});
        }
        if (!companion.getHostIsLinux() && !companion.getHostIsMac()) {
            throw new NotImplementedError("An operation is not implemented: " + ("Unsupported host " + companion.getHost()));
        }
        Command command3 = new Command(str, "cqT", str2);
        command3.unaryPlus(list);
        command3.unaryPlus(list2);
        Unit unit2 = Unit.INSTANCE;
        Command command4 = new Command("/bin/sh", "-c");
        command4.unaryPlus("printf 'create " + str2 + "\\naddlib " + str2 + "\\nsave\\nend' | " + str + " -M");
        return CollectionsKt.listOf((Object[]) new Command[]{command3, command4});
    }
}
