package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinSourceSetTree;", "", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toString", "Companion", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KotlinSourceSetTree {

    @NotNull
    private final String name;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final KotlinSourceSetTree main = new KotlinSourceSetTree("main");

    @NotNull
    private static final KotlinSourceSetTree test = new KotlinSourceSetTree("test");

    @NotNull
    private static final KotlinSourceSetTree unitTest = new KotlinSourceSetTree("unitTest");

    @NotNull
    private static final KotlinSourceSetTree instrumentedTest = new KotlinSourceSetTree("instrumentedTest");

    @NotNull
    private static final KotlinSourceSetTree integrationTest = new KotlinSourceSetTree("integrationTest");

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinSourceSetTree$Companion;", "", "()V", "instrumentedTest", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinSourceSetTree;", "getInstrumentedTest", "()Lorg/jetbrains/kotlin/gradle/plugin/KotlinSourceSetTree;", "integrationTest", "getIntegrationTest", "main", "getMain", "test", "getTest", "unitTest", "getUnitTest", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KotlinSourceSetTree getInstrumentedTest() {
            return KotlinSourceSetTree.instrumentedTest;
        }

        @NotNull
        public final KotlinSourceSetTree getIntegrationTest() {
            return KotlinSourceSetTree.integrationTest;
        }

        @NotNull
        public final KotlinSourceSetTree getMain() {
            return KotlinSourceSetTree.main;
        }

        @NotNull
        public final KotlinSourceSetTree getTest() {
            return KotlinSourceSetTree.test;
        }

        @NotNull
        public final KotlinSourceSetTree getUnitTest() {
            return KotlinSourceSetTree.unitTest;
        }

        private Companion() {
        }
    }

    public KotlinSourceSetTree(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public boolean equals(@Nullable Object other) {
        if (other instanceof KotlinSourceSetTree) {
            return Intrinsics.areEqual(this.name, ((KotlinSourceSetTree) other).name);
        }
        return false;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return this.name;
    }
}
