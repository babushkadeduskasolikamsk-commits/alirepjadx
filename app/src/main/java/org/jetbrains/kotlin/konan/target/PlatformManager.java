package org.jetbrains.kotlin.konan.target;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bB\u0019\b\u0017\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\fB\u000f\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\rB\u000f\b\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001bJ\u000e\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001bJ\b\u0010!\u001a\u00020\"H\u0002R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014*\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00160\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/PlatformManager;", "Lorg/jetbrains/kotlin/konan/target/HostManager;", "Ljava/io/Serializable;", "konanHome", "", "experimental", "", "konanDataDir", "(Ljava/lang/String;ZLjava/lang/String;)V", "distribution", "Lorg/jetbrains/kotlin/konan/target/Distribution;", "(Lorg/jetbrains/kotlin/konan/target/Distribution;Z)V", "(Ljava/lang/String;Ljava/lang/String;)V", "(Lorg/jetbrains/kotlin/konan/target/Distribution;)V", "serialized", "Lorg/jetbrains/kotlin/konan/target/PlatformManager$Serialized;", "(Lorg/jetbrains/kotlin/konan/target/PlatformManager$Serialized;)V", "getDistribution$delegate", "(Lorg/jetbrains/kotlin/konan/target/PlatformManager;)Ljava/lang/Object;", "getDistribution", "()Lorg/jetbrains/kotlin/konan/target/Distribution;", "hostPlatform", "Lorg/jetbrains/kotlin/konan/target/Platform;", "getHostPlatform", "()Lorg/jetbrains/kotlin/konan/target/Platform;", "loaders", "", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "Lorg/jetbrains/kotlin/konan/target/Configurables;", "platforms", "loader", "target", "platform", "writeReplace", "", "Serialized", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.kt\norg/jetbrains/kotlin/konan/target/PlatformManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,84:1\n1563#2:85\n1634#2,3:86\n126#3:89\n153#3,3:90\n*S KotlinDebug\n*F\n+ 1 Platform.kt\norg/jetbrains/kotlin/konan/target/PlatformManager\n*L\n52#1:85\n52#1:86,3\n56#1:89\n56#1:90,3\n*E\n"})
/* loaded from: classes6.dex */
public final class PlatformManager extends HostManager implements Serializable {

    @NotNull
    private final Platform hostPlatform;

    @NotNull
    private final Map<KonanTarget, Configurables> loaders;

    @NotNull
    private final Map<KonanTarget, Platform> platforms;

    @NotNull
    private final Serialized serialized;

    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\b\u0010\u000f\u001a\u00020\fH\u0002J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/target/PlatformManager$Serialized;", "Ljava/io/Serializable;", "distribution", "Lorg/jetbrains/kotlin/konan/target/Distribution;", "(Lorg/jetbrains/kotlin/konan/target/Distribution;)V", "getDistribution", "()Lorg/jetbrains/kotlin/konan/target/Distribution;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "readResolve", "toString", "", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final /* data */ class Serialized implements Serializable {

        @NotNull
        private final Distribution distribution;

        public Serialized(@NotNull Distribution distribution) {
            Intrinsics.checkNotNullParameter(distribution, "distribution");
            this.distribution = distribution;
        }

        public static /* synthetic */ Serialized copy$default(Serialized serialized, Distribution distribution, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                distribution = serialized.distribution;
            }
            return serialized.copy(distribution);
        }

        private final Object readResolve() {
            return new PlatformManager(this, (DefaultConstructorMarker) null);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Distribution getDistribution() {
            return this.distribution;
        }

        @NotNull
        public final Serialized copy(@NotNull Distribution distribution) {
            Intrinsics.checkNotNullParameter(distribution, "distribution");
            return new Serialized(distribution);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Serialized) && Intrinsics.areEqual(this.distribution, ((Serialized) other).distribution);
        }

        @NotNull
        public final Distribution getDistribution() {
            return this.distribution;
        }

        public int hashCode() {
            return this.distribution.hashCode();
        }

        @NotNull
        public String toString() {
            return "Serialized(distribution=" + this.distribution + ')';
        }
    }

    public /* synthetic */ PlatformManager(Serialized serialized, DefaultConstructorMarker defaultConstructorMarker) {
        this(serialized);
    }

    private final Distribution getDistribution() {
        return this.serialized.getDistribution();
    }

    private final Object writeReplace() {
        return this.serialized;
    }

    @NotNull
    public final Platform getHostPlatform() {
        return this.hostPlatform;
    }

    @NotNull
    public final Configurables loader(@NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return (Configurables) MapsKt.getValue(this.loaders, target);
    }

    @NotNull
    public final Platform platform(@NotNull KonanTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return (Platform) MapsKt.getValue(this.platforms, target);
    }

    private PlatformManager(Serialized serialized) throws TargetSupportException {
        this.serialized = serialized;
        List<KonanTarget> enabled = getEnabled();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(enabled, 10));
        for (KonanTarget konanTarget : enabled) {
            arrayList.add(TuplesKt.m57998to(konanTarget, ConfigurablesImplKt.loadConfigurables$default(konanTarget, getDistribution().getProperties(), getDistribution().getDependenciesDir(), null, 8, null)));
        }
        Map<KonanTarget, Configurables> map = MapsKt.toMap(arrayList);
        this.loaders = map;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (Map.Entry<KonanTarget, Configurables> entry : map.entrySet()) {
            arrayList2.add(TuplesKt.m57998to(entry.getKey(), new Platform(entry.getValue())));
        }
        Map<KonanTarget, Platform> map2 = MapsKt.toMap(arrayList2);
        this.platforms = map2;
        this.hostPlatform = (Platform) MapsKt.getValue(map2, HostManager.INSTANCE.getHost());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Kept temporary, should be removed after the bootstrap")
    public PlatformManager(@NotNull String konanHome, boolean z11, @Nullable String str) {
        this(new Distribution(konanHome, false, null, null, str, 14, null));
        Intrinsics.checkNotNullParameter(konanHome, "konanHome");
    }

    public /* synthetic */ PlatformManager(String str, boolean z11, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Kept temporary, should be removed after the bootstrap")
    public PlatformManager(@NotNull Distribution distribution, boolean z11) {
        this(new Serialized(distribution));
        Intrinsics.checkNotNullParameter(distribution, "distribution");
    }

    public /* synthetic */ PlatformManager(Distribution distribution, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(distribution, (i11 & 2) != 0 ? false : z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformManager(@NotNull String konanHome, @Nullable String str) {
        this(new Distribution(konanHome, false, null, null, str, 14, null));
        Intrinsics.checkNotNullParameter(konanHome, "konanHome");
    }

    public /* synthetic */ PlatformManager(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformManager(@NotNull Distribution distribution) {
        this(new Serialized(distribution));
        Intrinsics.checkNotNullParameter(distribution, "distribution");
    }
}
