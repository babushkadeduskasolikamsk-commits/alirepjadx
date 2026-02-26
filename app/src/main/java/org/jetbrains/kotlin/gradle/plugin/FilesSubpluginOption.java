package org.jetbrains.kotlin.gradle.plugin;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.FilesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B3\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0002\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/FilesSubpluginOption;", "Lorg/jetbrains/kotlin/gradle/plugin/SubpluginOption;", ExperimentGroupDO.COLUMN_KEY, "", AVFSCacheConstants.AVFS_FIlE_PATH_NAME, "", "Ljava/io/File;", "kind", "Lorg/jetbrains/kotlin/gradle/plugin/FilesOptionKind;", "value", "(Ljava/lang/String;Ljava/util/List;Lorg/jetbrains/kotlin/gradle/plugin/FilesOptionKind;Ljava/lang/String;)V", "", "lazyValue", "Lkotlin/Lazy;", "(Ljava/lang/String;Ljava/lang/Iterable;Lorg/jetbrains/kotlin/gradle/plugin/FilesOptionKind;Lkotlin/Lazy;)V", "getFiles", "()Ljava/lang/Iterable;", "getKind", "()Lorg/jetbrains/kotlin/gradle/plugin/FilesOptionKind;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class FilesSubpluginOption extends SubpluginOption {

    @NotNull
    private final Iterable<File> files;

    @NotNull
    private final FilesOptionKind kind;

    public /* synthetic */ FilesSubpluginOption(String str, final Iterable iterable, FilesOptionKind filesOptionKind, Lazy lazy, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (Iterable<? extends File>) iterable, (i11 & 4) != 0 ? FilesOptionKind.INTERNAL : filesOptionKind, (Lazy<String>) ((i11 & 8) != 0 ? LazyKt.lazy(new Function0<String>() { // from class: org.jetbrains.kotlin.gradle.plugin.FilesSubpluginOption.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Iterable<File> iterable2 = iterable;
                String pathSeparator = File.pathSeparator;
                Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
                return CollectionsKt.joinToString$default(iterable2, pathSeparator, null, null, 0, null, new Function1<File, CharSequence>() { // from class: org.jetbrains.kotlin.gradle.plugin.FilesSubpluginOption.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final CharSequence invoke(File it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        String absolutePath = FilesKt.normalize(it).getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "it.normalize().absolutePath");
                        return absolutePath;
                    }
                }, 30, null);
            }
        }) : lazy));
    }

    @NotNull
    public final Iterable<File> getFiles() {
        return this.files;
    }

    @NotNull
    public final FilesOptionKind getKind() {
        return this.kind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FilesSubpluginOption(@NotNull String key, @NotNull Iterable<? extends File> files, @NotNull FilesOptionKind kind, @NotNull Lazy<String> lazyValue) {
        super(key, lazyValue);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(lazyValue, "lazyValue");
        this.files = files;
        this.kind = kind;
    }

    public /* synthetic */ FilesSubpluginOption(String str, List list, FilesOptionKind filesOptionKind, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (List<? extends File>) list, (i11 & 4) != 0 ? FilesOptionKind.INTERNAL : filesOptionKind, (i11 & 8) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilesSubpluginOption(@NotNull String key, @NotNull final List<? extends File> files, @NotNull FilesOptionKind kind, @Nullable final String str) {
        this(key, files, kind, (Lazy<String>) LazyKt.lazy(new Function0<String>() { // from class: org.jetbrains.kotlin.gradle.plugin.FilesSubpluginOption.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                String str2 = str;
                if (str2 != null) {
                    return str2;
                }
                List<File> list = files;
                String pathSeparator = File.pathSeparator;
                Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
                return CollectionsKt.joinToString$default(list, pathSeparator, null, null, 0, null, new Function1<File, CharSequence>() { // from class: org.jetbrains.kotlin.gradle.plugin.FilesSubpluginOption.2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final CharSequence invoke(File it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        String absolutePath = FilesKt.normalize(it).getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "it.normalize().absolutePath");
                        return absolutePath;
                    }
                }, 30, null);
            }
        }));
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(kind, "kind");
    }
}
