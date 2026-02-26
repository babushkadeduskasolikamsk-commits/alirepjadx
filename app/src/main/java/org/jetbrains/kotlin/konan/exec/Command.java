package org.jetbrains.kotlin.konan.exec;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p369io.FilesKt;
import kotlin.p369io.TextStreamsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.KonanExternalToolFailure;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0001/B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0006\"\u00020\u0003¢\u0006\u0002\u0010\u0007B\u001f\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u001f\u001a\u00020\u0017H\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010!\u001a\u00020\"J\u0018\u0010#\u001a\u00020$2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"J \u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0002J\b\u0010*\u001a\u00020\u0017H\u0002J \u0010+\u001a\u00020\u00002\u0018\u0010,\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0016\u0012\u0004\u0012\u00020\u00170\u0015J\b\u0010-\u001a\u00020(H\u0016J\r\u0010.\u001a\u00020\u0000*\u00020\u0003H\u0086\u0002J\u0013\u0010.\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00030\tH\u0086\u0002R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR.\u0010\u0014\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/exec/Command;", "", "tool", "", "(Ljava/lang/String;)V", "command", "", "([Ljava/lang/String;)V", "initialCommand", "", "redirectInputFile", "Ljava/io/File;", "(Ljava/util/List;Ljava/io/File;)V", "args", "getArgs", "()Ljava/util/List;", "argsWithExecutable", "getArgsWithExecutable", "", "getCommand", "logger", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "getLogger", "()Lkotlin/jvm/functions/Function1;", "setLogger", "(Lkotlin/jvm/functions/Function1;)V", "getRedirectInputFile", "()Ljava/io/File;", "stdError", "execute", "getOutputLines", "withErrors", "", "getResult", "Lorg/jetbrains/kotlin/konan/exec/Command$Result;", "handleError", "handleExitCode", "code", "", "output", "log", "logWith", "newLogger", "runProcess", "unaryPlus", "Result", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nExecuteCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExecuteCommand.kt\norg/jetbrains/kotlin/konan/exec/Command\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
/* loaded from: classes6.dex */
public class Command {

    @NotNull
    private final List<String> argsWithExecutable;

    @NotNull
    private final List<String> command;

    @Nullable
    private Function1<? super Function0<String>, Unit> logger;

    @Nullable
    private final File redirectInputFile;

    @NotNull
    private List<String> stdError;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/exec/Command$Result;", "", "exitCode", "", "outputLines", "", "", "(ILjava/util/List;)V", "getExitCode", "()I", "getOutputLines", "()Ljava/util/List;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Result {
        private final int exitCode;

        @NotNull
        private final List<String> outputLines;

        public Result(int i11, @NotNull List<String> outputLines) {
            Intrinsics.checkNotNullParameter(outputLines, "outputLines");
            this.exitCode = i11;
            this.outputLines = outputLines;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        @NotNull
        public final List<String> getOutputLines() {
            return this.outputLines;
        }
    }

    public Command(@NotNull List<String> initialCommand, @Nullable File file) {
        Intrinsics.checkNotNullParameter(initialCommand, "initialCommand");
        this.redirectInputFile = file;
        List<String> mutableList = CollectionsKt.toMutableList((Collection) initialCommand);
        this.command = mutableList;
        this.argsWithExecutable = mutableList;
        this.stdError = CollectionsKt.emptyList();
    }

    public static /* synthetic */ List getOutputLines$default(Command command, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOutputLines");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return command.getOutputLines(z11);
    }

    public static /* synthetic */ Result getResult$default(Command command, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getResult");
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        return command.getResult(z11, z12);
    }

    private final void handleExitCode(int code, List<String> output) throws KonanExternalToolFailure {
        Unit unit;
        if (code == 0) {
            if (this.stdError.isEmpty()) {
                return;
            }
            final String strJoinToString$default = CollectionsKt.joinToString$default(this.stdError, "\n", null, null, 0, null, null, 62, null);
            Function1<? super Function0<String>, Unit> function1 = this.logger;
            if (function1 != null) {
                function1.invoke(new Function0<String>() { // from class: org.jetbrains.kotlin.konan.exec.Command$handleExitCode$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return strJoinToString$default;
                    }
                });
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                System.out.println((Object) strJoinToString$default);
                return;
            }
            return;
        }
        throw new KonanExternalToolFailure(StringsKt.trimIndent("\n            The " + this.command.get(0) + " command returned non-zero exit code: " + code + ".\n            output:\n            ") + '\n' + CollectionsKt.joinToString$default(output, "\n", null, null, 0, null, null, 62, null), this.command.get(0), null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleExitCode$default(Command command, int i11, List list, int i12, Object obj) throws KonanExternalToolFailure {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleExitCode");
        }
        if ((i12 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        command.handleExitCode(i11, list);
    }

    private final void log() {
        Function1<? super Function0<String>, Unit> function1 = this.logger;
        if (function1 != null) {
            Intrinsics.checkNotNull(function1);
            function1.invoke(new Function0<String>() { // from class: org.jetbrains.kotlin.konan.exec.Command.log.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return CollectionsKt.joinToString$default(Command.this.getCommand(), " ", null, null, 0, null, null, 62, null);
                }
            });
        }
    }

    public void execute() throws KonanExternalToolFailure {
        log();
        handleExitCode(runProcess(), this.stdError);
    }

    @NotNull
    public final List<String> getArgs() {
        return CollectionsKt.drop(this.command, 1);
    }

    @NotNull
    public final List<String> getArgsWithExecutable() {
        return this.argsWithExecutable;
    }

    @NotNull
    public final List<String> getCommand() {
        return this.command;
    }

    @Nullable
    public final Function1<Function0<String>, Unit> getLogger() {
        return this.logger;
    }

    @NotNull
    public final List<String> getOutputLines(boolean withErrors) {
        return getResult(withErrors, true).getOutputLines();
    }

    @Nullable
    public final File getRedirectInputFile() {
        return this.redirectInputFile;
    }

    @NotNull
    public final Result getResult(boolean withErrors, boolean handleError) {
        log();
        File outputFile = Files.createTempFile(null, null, new FileAttribute[0]).toFile();
        outputFile.deleteOnExit();
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(this.command);
            File file = this.redirectInputFile;
            if (file == null) {
                processBuilder.redirectInput(ProcessBuilder.Redirect.INHERIT);
            } else {
                processBuilder.redirectInput(file);
            }
            processBuilder.redirectError(ProcessBuilder.Redirect.INHERIT);
            processBuilder.redirectOutput(ProcessBuilder.Redirect.to(outputFile)).redirectErrorStream(withErrors);
            int iWaitFor = processBuilder.start().waitFor();
            if (handleError) {
                Intrinsics.checkNotNullExpressionValue(outputFile, "outputFile");
                handleExitCode(iWaitFor, FilesKt.readLines$default(outputFile, null, 1, null));
            }
            Intrinsics.checkNotNullExpressionValue(outputFile, "outputFile");
            Result result = new Result(iWaitFor, FilesKt.readLines$default(outputFile, null, 1, null));
            outputFile.delete();
            return result;
        } catch (Throwable th2) {
            outputFile.delete();
            throw th2;
        }
    }

    @NotNull
    public final Command logWith(@NotNull Function1<? super Function0<String>, Unit> newLogger) {
        Intrinsics.checkNotNullParameter(newLogger, "newLogger");
        this.logger = newLogger;
        return this;
    }

    public int runProcess() throws IOException {
        this.stdError = CollectionsKt.emptyList();
        ProcessBuilder processBuilder = new ProcessBuilder(this.command);
        ProcessBuilder.Redirect redirect = ProcessBuilder.Redirect.INHERIT;
        processBuilder.redirectOutput(redirect);
        File file = this.redirectInputFile;
        if (file == null) {
            processBuilder.redirectInput(redirect);
        } else {
            processBuilder.redirectInput(file);
        }
        Process processStart = processBuilder.start();
        this.stdError = TextStreamsKt.readLines(new BufferedReader(new InputStreamReader(processStart.getErrorStream())));
        return processStart.waitFor();
    }

    public final void setLogger(@Nullable Function1<? super Function0<String>, Unit> function1) {
        this.logger = function1;
    }

    @NotNull
    public final Command unaryPlus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        this.command.add(str);
        return this;
    }

    @NotNull
    public final Command unaryPlus(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        this.command.addAll(list);
        return this;
    }

    public /* synthetic */ Command(List list, File file, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : file);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Command(@NotNull String tool) {
        this(CollectionsKt.listOf(tool), null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(tool, "tool");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Command(@NotNull String... command) {
        this(ArraysKt.toList(command), null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(command, "command");
    }
}
