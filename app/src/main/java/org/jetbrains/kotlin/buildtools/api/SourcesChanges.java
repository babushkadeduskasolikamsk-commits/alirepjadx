package org.jetbrains.kotlin.buildtools.api;

import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges;", "Ljava/io/Serializable;", "Known", "ToBeCalculated", "Unknown", "Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges$Known;", "Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges$ToBeCalculated;", "Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges$Unknown;", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface SourcesChanges extends Serializable {

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges$Known;", "Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges;", "modifiedFiles", "", "Ljava/io/File;", "removedFiles", "(Ljava/util/List;Ljava/util/List;)V", "getModifiedFiles", "()Ljava/util/List;", "getRemovedFiles", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Known implements SourcesChanges {

        @NotNull
        private final List<File> modifiedFiles;

        @NotNull
        private final List<File> removedFiles;

        /* JADX WARN: Multi-variable type inference failed */
        public Known(@NotNull List<? extends File> modifiedFiles, @NotNull List<? extends File> removedFiles) {
            Intrinsics.checkNotNullParameter(modifiedFiles, "modifiedFiles");
            Intrinsics.checkNotNullParameter(removedFiles, "removedFiles");
            this.modifiedFiles = modifiedFiles;
            this.removedFiles = removedFiles;
        }

        @NotNull
        public final List<File> getModifiedFiles() {
            return this.modifiedFiles;
        }

        @NotNull
        public final List<File> getRemovedFiles() {
            return this.removedFiles;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges$ToBeCalculated;", "Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges;", "()V", "readResolve", "", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class ToBeCalculated implements SourcesChanges {

        @NotNull
        public static final ToBeCalculated INSTANCE = new ToBeCalculated();

        private ToBeCalculated() {
        }

        private final Object readResolve() {
            return INSTANCE;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges$Unknown;", "Lorg/jetbrains/kotlin/buildtools/api/SourcesChanges;", "()V", "readResolve", "", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Unknown implements SourcesChanges {

        @NotNull
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }

        private final Object readResolve() {
            return INSTANCE;
        }
    }
}
