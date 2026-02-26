package org.jetbrains.kotlin.konan.file;

import com.taobao.accs.common.Constants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p369io.path.C17891b;
import kotlin.p369io.path.C17901j;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.util.UtilKt;
import p238g3.AbstractC14711b;
import p315j$.util.function.Consumer$CC;
import p315j$.util.stream.Stream;

@Metadata(m57990d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b\u0086\b\u0018\u0000 n2\u00020\u0001:\u0001nB\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0002\u0010\bB\u000f\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nB\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bB\r\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\u0016\u00106\u001a\n 7*\u0004\u0018\u00010\u00030\u00032\u0006\u00108\u001a\u000209J\u0014\u0010:\u001a\u00020;2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050=J\u000e\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020\u0005J\u000e\u0010@\u001a\n 7*\u0004\u0018\u00010A0AJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0005J\u000e\u0010B\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bCJ\u0013\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u000e\u0010E\u001a\u00020;2\u0006\u0010F\u001a\u00020\u0000J\u000e\u0010G\u001a\u00020;2\u0006\u0010H\u001a\u00020\u0005J\u0006\u0010I\u001a\u00020\u001bJ\u0006\u0010J\u001a\u00020\u001bJ\u0006\u0010K\u001a\u00020\u0000J\u0006\u0010L\u001a\u00020;J\u0006\u0010M\u001a\u00020;J\u0013\u0010N\u001a\u00020\u001b2\b\u0010O\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u001a\u0010P\u001a\u00020;2\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020;0RJ\b\u0010S\u001a\u00020TH\u0016J$\u0010U\u001a\u00020V2\b\b\u0002\u0010W\u001a\u00020X2\b\b\u0002\u0010Y\u001a\u00020Z2\b\b\u0002\u0010[\u001a\u00020ZJ\u000e\u0010\\\u001a\n 7*\u0004\u0018\u00010\u00030\u0003J\u000e\u0010]\u001a\n 7*\u0004\u0018\u00010^0^J\u001a\u0010_\u001a\u00020;2\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020;0RJ\u001a\u0010a\u001a\u00020;2\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020;0RJ\u0006\u0010b\u001a\u00020cJ\u000e\u0010d\u001a\n 7*\u0004\u0018\u00010909J\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00050fJ\u000e\u0010g\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\u0000J\u000e\u0010h\u001a\u00020\u001b2\u0006\u0010i\u001a\u00020\u0000J\b\u0010j\u001a\u00020\u0005H\u0016J\u0016\u0010k\u001a\n 7*\u0004\u0018\u00010\u00030\u00032\u0006\u00108\u001a\u000209J\u0014\u0010l\u001a\u00020;2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050=J\u000e\u0010m\u001a\u00020;2\u0006\u0010?\u001a\u00020\u0005R\u0011\u0010\u000e\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010 \u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001dR\u0011\u0010$\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001dR\u0011\u0010%\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001dR\u0014\u0010\f\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00000)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00000)8F¢\u0006\u0006\u001a\u0004\b-\u0010+R\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u0013R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050)8F¢\u0006\u0006\u001a\u0004\b1\u0010+R\u0011\u0010\u0002\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b2\u0010\u0013R\u0011\u00103\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b4\u0010\u0010R\u0011\u0010\t\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b5\u0010\u0013¨\u0006o"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/file/File;", "", "parent", "Ljava/nio/file/Path;", "child", "", "(Ljava/nio/file/Path;Ljava/lang/String;)V", "(Lorg/jetbrains/kotlin/konan/file/File;Ljava/lang/String;)V", "(Lorg/jetbrains/kotlin/konan/file/File;Lorg/jetbrains/kotlin/konan/file/File;)V", "path", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "javaPath", "(Ljava/nio/file/Path;)V", "absoluteFile", "getAbsoluteFile", "()Lorg/jetbrains/kotlin/konan/file/File;", "absolutePath", "getAbsolutePath", "()Ljava/lang/String;", "canonicalFile", "getCanonicalFile", "canonicalPath", "getCanonicalPath", "canonicalPath$delegate", "Lkotlin/Lazy;", "exists", "", "getExists", "()Z", "extension", "getExtension", "fileKey", "getFileKey", "()Ljava/lang/Object;", "isAbsolute", "isDirectory", "isFile", "getJavaPath$kotlin_util_io", "()Ljava/nio/file/Path;", "listFiles", "", "getListFiles", "()Ljava/util/List;", "listFilesOrEmpty", "getListFilesOrEmpty", "name", "getName", "nameSegments", "getNameSegments", "getParent", "parentFile", "getParentFile", "getPath", "appendBytes", "kotlin.jvm.PlatformType", "bytes", "", "appendLines", "", "lines", "", "appendText", "text", "bufferedReader", "Ljava/io/BufferedReader;", "component1", "component1$kotlin_util_io", "copy", "copyTo", "destination", "createAsSymlink", "target", "createNew", "delete", "deleteOnExit", "deleteOnExitRecursively", "deleteRecursively", "equals", "other", "forEachLine", "action", "Lkotlin/Function1;", "hashCode", "", "map", "Ljava/nio/MappedByteBuffer;", Constants.KEY_MODE, "Ljava/nio/channels/FileChannel$MapMode;", "start", "", "size", "mkdirs", "outputStream", "Ljava/io/OutputStream;", "postorder", "task", "preorder", "printWriter", "Ljava/io/PrintWriter;", "readBytes", "readStrings", "", "renameTo", "startsWith", "another", "toString", "writeBytes", "writeLines", "writeText", "Companion", "kotlin-util-io"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 File.kt\norg/jetbrains/kotlin/konan/file/File\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 File.kt\norg/jetbrains/kotlin/konan/file/FileKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1563#2:229\n1634#2,3:230\n1563#2:236\n1634#2,3:237\n212#3,3:233\n223#3,2:240\n215#3,7:242\n212#3,13:250\n1#4:249\n*S KotlinDebug\n*F\n+ 1 File.kt\norg/jetbrains/kotlin/konan/file/File\n*L\n42#1:229\n42#1:230,3\n57#1:236\n57#1:237,3\n57#1:233,3\n57#1:240,2\n57#1:242,7\n156#1:250,13\n*E\n"})
/* loaded from: classes6.dex */
public final /* data */ class File {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String pathSeparator = java.io.File.pathSeparator;
    private static final String separator = java.io.File.separator;
    private static final char separatorChar = java.io.File.separatorChar;

    /* renamed from: canonicalPath$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy canonicalPath;

    @NotNull
    private final Path javaPath;

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u0011\u0010\u0014\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0016"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/file/File$Companion;", "", "()V", "javaHome", "Lorg/jetbrains/kotlin/konan/file/File;", "getJavaHome", "()Lorg/jetbrains/kotlin/konan/file/File;", "pathSeparator", "", "kotlin.jvm.PlatformType", "getPathSeparator", "()Ljava/lang/String;", "separator", "getSeparator", "separatorChar", "", "getSeparatorChar", "()C", "userDir", "getUserDir", "userHome", "getUserHome", "kotlin-util-io"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final File getJavaHome() {
            String property = System.getProperty("java.home");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(\"java.home\")");
            return new File(property);
        }

        public final String getPathSeparator() {
            return File.pathSeparator;
        }

        public final String getSeparator() {
            return File.separator;
        }

        public final char getSeparatorChar() {
            return File.separatorChar;
        }

        @NotNull
        public final File getUserDir() {
            String property = System.getProperty("user.dir");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(\"user.dir\")");
            return new File(property);
        }

        @NotNull
        public final File getUserHome() {
            String property = System.getProperty("user.home");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(\"user.home\")");
            return new File(property);
        }

        private Companion() {
        }
    }

    public File(@NotNull Path javaPath) {
        Intrinsics.checkNotNullParameter(javaPath, "javaPath");
        this.javaPath = javaPath;
        this.canonicalPath = LazyKt.lazy(new Function0<String>() { // from class: org.jetbrains.kotlin.konan.file.File$canonicalPath$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.getJavaPath$kotlin_util_io().toFile().getCanonicalPath();
            }
        });
    }

    public static /* synthetic */ File copy$default(File file, Path path, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            path = file.javaPath;
        }
        return file.copy(path);
    }

    public static /* synthetic */ MappedByteBuffer map$default(File file, FileChannel.MapMode READ_ONLY, long j11, long j12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            READ_ONLY = FileChannel.MapMode.READ_ONLY;
            Intrinsics.checkNotNullExpressionValue(READ_ONLY, "READ_ONLY");
        }
        FileChannel.MapMode mapMode = READ_ONLY;
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        long j13 = j11;
        if ((i11 & 4) != 0) {
            j12 = -1;
        }
        return file.map(mapMode, j13, j12);
    }

    public final Path appendBytes(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return Files.write(this.javaPath, bytes, StandardOpenOption.APPEND);
    }

    public final void appendLines(@NotNull Iterable<String> lines) throws IOException {
        Intrinsics.checkNotNullParameter(lines, "lines");
        Files.write(this.javaPath, lines, StandardOpenOption.APPEND);
    }

    public final void appendText(@NotNull String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        appendLines(CollectionsKt.listOf(text));
    }

    public final BufferedReader bufferedReader() {
        return Files.newBufferedReader(this.javaPath);
    }

    @NotNull
    public final File child(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new File(this, name);
    }

    @NotNull
    /* renamed from: component1$kotlin_util_io, reason: from getter */
    public final Path getJavaPath() {
        return this.javaPath;
    }

    @NotNull
    public final File copy(@NotNull Path javaPath) {
        Intrinsics.checkNotNullParameter(javaPath, "javaPath");
        return new File(javaPath);
    }

    public final void copyTo(@NotNull File destination) throws IOException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Files.copy(this.javaPath, destination.javaPath, StandardCopyOption.REPLACE_EXISTING);
    }

    public final void createAsSymlink(@NotNull String target) throws IOException {
        Intrinsics.checkNotNullParameter(target, "target");
        Path path = Paths.get(target, new String[0]);
        if (Files.isSymbolicLink(this.javaPath) && Intrinsics.areEqual(Files.readSymbolicLink(this.javaPath), path)) {
            return;
        }
        Files.createSymbolicLink(this.javaPath, path, new FileAttribute[0]);
    }

    public final boolean createNew() {
        return this.javaPath.toFile().createNewFile();
    }

    public final boolean delete() {
        return Files.deleteIfExists(this.javaPath);
    }

    @NotNull
    public final File deleteOnExit() {
        this.javaPath.toFile().deleteOnExit();
        return this;
    }

    public final void deleteOnExitRecursively() throws IOException {
        preorder(new Function1<Path, Unit>() { // from class: org.jetbrains.kotlin.konan.file.File.deleteOnExitRecursively.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Path path) {
                invoke2(C17891b.m58051a(path));
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Path it) {
                Intrinsics.checkNotNullParameter(it, "it");
                new File(it).deleteOnExit();
            }
        });
    }

    public final void deleteRecursively() throws IOException {
        postorder(new Function1<Path, Unit>() { // from class: org.jetbrains.kotlin.konan.file.File.deleteRecursively.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Path path) throws IOException {
                invoke2(C17891b.m58051a(path));
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Path it) throws IOException {
                Intrinsics.checkNotNullParameter(it, "it");
                Files.delete(it);
            }
        });
    }

    public boolean equals(@Nullable Object other) {
        File file = other instanceof File ? (File) other : null;
        if (file == null) {
            return false;
        }
        return Intrinsics.areEqual(file.javaPath.toAbsolutePath(), this.javaPath.toAbsolutePath());
    }

    public final void forEachLine(@NotNull final Function1<? super String, Unit> action) throws Exception {
        Intrinsics.checkNotNullParameter(action, "action");
        Stream streamConvert = Stream.VivifiedWrapper.convert(Files.lines(this.javaPath));
        boolean z11 = false;
        try {
            try {
                streamConvert.forEach(new Consumer() { // from class: org.jetbrains.kotlin.konan.file.File$forEachLine$1$1
                    public /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(String it) {
                        Function1<String, Unit> function1 = action;
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        function1.invoke(it);
                    }
                });
                Unit unit = Unit.INSTANCE;
                if (streamConvert != null) {
                    AbstractC14711b.m51823a(streamConvert);
                }
            } catch (Throwable th2) {
                if (!z11 && streamConvert != null) {
                    AbstractC14711b.m51823a(streamConvert);
                }
                throw th2;
            }
        } catch (Exception e11) {
            z11 = true;
            if (streamConvert != null) {
                try {
                    AbstractC14711b.m51823a(streamConvert);
                } catch (Exception unused) {
                }
            }
            throw e11;
        }
    }

    @NotNull
    public final File getAbsoluteFile() {
        return new File(getAbsolutePath());
    }

    @NotNull
    public final String getAbsolutePath() {
        return this.javaPath.toAbsolutePath().toString();
    }

    @NotNull
    public final File getCanonicalFile() {
        return new File(getCanonicalPath());
    }

    @NotNull
    public final String getCanonicalPath() {
        Object value = this.canonicalPath.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-canonicalPath>(...)");
        return (String) value;
    }

    public final boolean getExists() {
        return Files.exists(this.javaPath, new LinkOption[0]);
    }

    @NotNull
    public final String getExtension() {
        return StringsKt.substringAfterLast(getName(), '.', "");
    }

    @NotNull
    public final Object getFileKey() {
        Object key = Files.readAttributes(this.javaPath, C17901j.m58061a(), new LinkOption[0]).fileKey();
        if (key == null) {
            key = getCanonicalPath();
        }
        Intrinsics.checkNotNullExpressionValue(key, "key");
        return key;
    }

    @NotNull
    public final Path getJavaPath$kotlin_util_io() {
        return this.javaPath;
    }

    @NotNull
    public final List<File> getListFiles() throws Exception {
        DirectoryStream<Path> stream = Files.newDirectoryStream(this.javaPath);
        boolean z11 = false;
        try {
            Intrinsics.checkNotNullExpressionValue(stream, "stream");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(stream, 10));
            Iterator<Path> it = stream.iterator();
            while (it.hasNext()) {
                arrayList.add(new File(C17891b.m58051a(it.next())));
            }
            if (stream != null) {
                AbstractC14711b.m51823a(stream);
            }
            return arrayList;
        } catch (Exception e11) {
            if (stream != null) {
                try {
                    try {
                        AbstractC14711b.m51823a(stream);
                    } catch (Exception unused) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z11 = true;
                    if (!z11 && stream != null) {
                        AbstractC14711b.m51823a(stream);
                    }
                    throw th;
                }
            }
            throw e11;
        } catch (Throwable th3) {
            th = th3;
            if (!z11) {
                AbstractC14711b.m51823a(stream);
            }
            throw th;
        }
    }

    @NotNull
    public final List<File> getListFilesOrEmpty() {
        return getExists() ? getListFiles() : CollectionsKt.emptyList();
    }

    @NotNull
    public final String getName() {
        String string = this.javaPath.getFileName().toString();
        String separator2 = separator;
        Intrinsics.checkNotNullExpressionValue(separator2, "separator");
        return UtilKt.removeSuffixIfPresent(string, separator2);
    }

    @NotNull
    public final List<String> getNameSegments() {
        Path path = this.javaPath;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(path, 10));
        Iterator it = path.iterator();
        while (it.hasNext()) {
            arrayList.add(C17891b.m58051a(it.next()).getFileName().toString());
        }
        return arrayList;
    }

    @NotNull
    public final String getParent() {
        return this.javaPath.getParent().toString();
    }

    @NotNull
    public final File getParentFile() {
        Path parent = this.javaPath.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "javaPath.parent");
        return new File(parent);
    }

    @NotNull
    public final String getPath() {
        return this.javaPath.toString();
    }

    public int hashCode() {
        return this.javaPath.toAbsolutePath().hashCode();
    }

    public final boolean isAbsolute() {
        return this.javaPath.isAbsolute();
    }

    public final boolean isDirectory() {
        return Files.isDirectory(this.javaPath, new LinkOption[0]);
    }

    public final boolean isFile() {
        return Files.isRegularFile(this.javaPath, new LinkOption[0]);
    }

    @NotNull
    public final MappedByteBuffer map(@NotNull FileChannel.MapMode mode, long start, long size) throws IOException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        String path = getPath();
        FileChannel.MapMode mapMode = FileChannel.MapMode.READ_ONLY;
        RandomAccessFile randomAccessFile = new RandomAccessFile(path, Intrinsics.areEqual(mode, mapMode) ? "r" : "rw");
        if (Intrinsics.areEqual(mode, mapMode)) {
            size = randomAccessFile.length();
        }
        FileChannel channel = randomAccessFile.getChannel();
        MappedByteBuffer map = channel.map(mode, start, size);
        channel.close();
        Intrinsics.checkNotNullExpressionValue(map, "channel.map(mode, start,….also { channel.close() }");
        return map;
    }

    public final Path mkdirs() {
        return Files.createDirectories(this.javaPath, new FileAttribute[0]);
    }

    public final OutputStream outputStream() {
        return Files.newOutputStream(this.javaPath, new OpenOption[0]);
    }

    public final void postorder(@NotNull final Function1<? super Path, Unit> task) throws IOException {
        Intrinsics.checkNotNullParameter(task, "task");
        if (getExists()) {
            Files.walkFileTree(this.javaPath, new SimpleFileVisitor<Path>() { // from class: org.jetbrains.kotlin.konan.file.File.postorder.1
                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
                    return postVisitDirectory(C17891b.m58051a(obj), iOException);
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
                    return visitFile(C17891b.m58051a(obj), basicFileAttributes);
                }

                public FileVisitResult postVisitDirectory(Path dir, IOException exc) {
                    Function1<Path, Unit> function1 = task;
                    Intrinsics.checkNotNull(dir);
                    function1.invoke(dir);
                    return FileVisitResult.CONTINUE;
                }

                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    Function1<Path, Unit> function1 = task;
                    Intrinsics.checkNotNull(file);
                    function1.invoke(file);
                    return FileVisitResult.CONTINUE;
                }
            });
        }
    }

    public final void preorder(@NotNull final Function1<? super Path, Unit> task) throws IOException {
        Intrinsics.checkNotNullParameter(task, "task");
        if (getExists()) {
            Files.walkFileTree(this.javaPath, new SimpleFileVisitor<Path>() { // from class: org.jetbrains.kotlin.konan.file.File.preorder.1
                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
                    return preVisitDirectory(C17891b.m58051a(obj), basicFileAttributes);
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
                    return visitFile(C17891b.m58051a(obj), basicFileAttributes);
                }

                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                    Function1<Path, Unit> function1 = task;
                    Intrinsics.checkNotNull(dir);
                    function1.invoke(dir);
                    return FileVisitResult.CONTINUE;
                }

                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    Function1<Path, Unit> function1 = task;
                    Intrinsics.checkNotNull(file);
                    function1.invoke(file);
                    return FileVisitResult.CONTINUE;
                }
            });
        }
    }

    @NotNull
    public final PrintWriter printWriter() {
        java.io.File file = this.javaPath.toFile();
        Intrinsics.checkNotNullExpressionValue(file, "javaPath.toFile()");
        return new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8), 8192));
    }

    public final byte[] readBytes() {
        return Files.readAllBytes(this.javaPath);
    }

    @NotNull
    public final List<String> readStrings() throws Exception {
        final ArrayList arrayList = new ArrayList();
        forEachLine(new Function1<String, Unit>() { // from class: org.jetbrains.kotlin.konan.file.File$readStrings$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                arrayList.add(it);
            }
        });
        return arrayList;
    }

    public final boolean renameTo(@NotNull File destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return this.javaPath.toFile().renameTo(destination.javaPath.toFile());
    }

    public final boolean startsWith(@NotNull File another) {
        Intrinsics.checkNotNullParameter(another, "another");
        return this.javaPath.startsWith(another.javaPath);
    }

    @NotNull
    public String toString() {
        return getPath();
    }

    public final Path writeBytes(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return Files.write(this.javaPath, bytes, new OpenOption[0]);
    }

    public final void writeLines(@NotNull Iterable<String> lines) throws IOException {
        Intrinsics.checkNotNullParameter(lines, "lines");
        Files.write(this.javaPath, lines, new OpenOption[0]);
    }

    public final void writeText(@NotNull String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        writeLines(CollectionsKt.listOf(text));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public File(@NotNull Path parent, @NotNull String child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Path pathResolve = parent.resolve(child);
        Intrinsics.checkNotNullExpressionValue(pathResolve, "parent.resolve(child)");
        this(pathResolve);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public File(@NotNull File parent, @NotNull String child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Path pathResolve = parent.javaPath.resolve(child);
        Intrinsics.checkNotNullExpressionValue(pathResolve, "parent.javaPath.resolve(child)");
        this(pathResolve);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public File(@NotNull File parent, @NotNull File child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Path pathResolve = parent.javaPath.resolve(child.javaPath);
        Intrinsics.checkNotNullExpressionValue(pathResolve, "parent.javaPath.resolve(child.javaPath)");
        this(pathResolve);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public File(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Path path2 = Paths.get(path, new String[0]);
        Intrinsics.checkNotNullExpressionValue(path2, "get(path)");
        this(path2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public File(@NotNull String parent, @NotNull String child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Path path = Paths.get(parent, child);
        Intrinsics.checkNotNullExpressionValue(path, "get(parent, child)");
        this(path);
    }
}
