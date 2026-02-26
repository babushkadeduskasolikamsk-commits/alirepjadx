package org.jetbrains.kotlin.konan.util;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencySource;", "", "()V", "Local", "Remote", "Lorg/jetbrains/kotlin/konan/util/DependencySource$Local;", "Lorg/jetbrains/kotlin/konan/util/DependencySource$Remote;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public abstract class DependencySource {

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencySource$Local;", "Lorg/jetbrains/kotlin/konan/util/DependencySource;", "path", "Ljava/io/File;", "(Ljava/io/File;)V", "getPath", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final /* data */ class Local extends DependencySource {

        @NotNull
        private final File path;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Local(@NotNull File path) {
            super(null);
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
        }

        public static /* synthetic */ Local copy$default(Local local, File file, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                file = local.path;
            }
            return local.copy(file);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final File getPath() {
            return this.path;
        }

        @NotNull
        public final Local copy(@NotNull File path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new Local(path);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Local) && Intrinsics.areEqual(this.path, ((Local) other).path);
        }

        @NotNull
        public final File getPath() {
            return this.path;
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        @NotNull
        public String toString() {
            return "Local(path=" + this.path + ')';
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencySource$Remote;", "Lorg/jetbrains/kotlin/konan/util/DependencySource;", "()V", "Internal", "Public", "Lorg/jetbrains/kotlin/konan/util/DependencySource$Remote$Internal;", "Lorg/jetbrains/kotlin/konan/util/DependencySource$Remote$Public;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static abstract class Remote extends DependencySource {

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencySource$Remote$Internal;", "Lorg/jetbrains/kotlin/konan/util/DependencySource$Remote;", "()V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Internal extends Remote {

            @NotNull
            public static final Internal INSTANCE = new Internal();

            private Internal() {
                super(null);
            }
        }

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/util/DependencySource$Remote$Public;", "Lorg/jetbrains/kotlin/konan/util/DependencySource$Remote;", "subDirectory", "", "(Ljava/lang/String;)V", "getSubDirectory", "()Ljava/lang/String;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Public extends Remote {

            @Nullable
            private final String subDirectory;

            public Public() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            @Nullable
            public final String getSubDirectory() {
                return this.subDirectory;
            }

            public Public(@Nullable String str) {
                super(null);
                this.subDirectory = str;
            }

            public /* synthetic */ Public(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : str);
            }
        }

        public /* synthetic */ Remote(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Remote() {
            super(null);
        }
    }

    public /* synthetic */ DependencySource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DependencySource() {
    }
}
