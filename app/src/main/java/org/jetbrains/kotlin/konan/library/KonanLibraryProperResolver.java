package org.jetbrains.kotlin.konan.library;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.file.FileKt;
import org.jetbrains.kotlin.konan.library.impl.KonanLibraryImplKt;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.library.KotlinLibraryProperResolverWithAttributes;
import org.jetbrains.kotlin.library.UnresolvedLibrary;
import org.jetbrains.kotlin.util.Logger;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/KonanLibraryProperResolver;", "Lorg/jetbrains/kotlin/library/KotlinLibraryProperResolverWithAttributes;", "Lorg/jetbrains/kotlin/konan/library/KonanLibrary;", "Lorg/jetbrains/kotlin/konan/library/SearchPathResolverWithTarget;", "directLibs", "", "", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "distributionKlib", "skipCurrentDir", "", "logger", "Lorg/jetbrains/kotlin/util/Logger;", "(Ljava/util/List;Lorg/jetbrains/kotlin/konan/target/KonanTarget;Ljava/lang/String;ZLorg/jetbrains/kotlin/util/Logger;)V", "distPlatformHead", "Lorg/jetbrains/kotlin/konan/file/File;", "getDistPlatformHead", "()Lorg/jetbrains/kotlin/konan/file/File;", "getLogger", "()Lorg/jetbrains/kotlin/util/Logger;", "getTarget", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "libraryComponentBuilder", "file", "isDefault", "libraryMatch", "candidate", "unresolved", "Lorg/jetbrains/kotlin/library/UnresolvedLibrary;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KonanLibraryProperResolver extends KotlinLibraryProperResolverWithAttributes<KonanLibrary> implements SearchPathResolverWithTarget<KonanLibrary> {

    @NotNull
    private final Logger logger;

    @NotNull
    private final KonanTarget target;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KonanLibraryProperResolver(@NotNull List<String> directLibs, @NotNull KonanTarget target, @Nullable String str, boolean z11, @NotNull Logger logger) {
        super(directLibs, str, z11, logger, CollectionsKt.listOf(NativeLibraryConstantsKt.KLIB_INTEROP_IR_PROVIDER_IDENTIFIER));
        Intrinsics.checkNotNullParameter(directLibs, "directLibs");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.target = target;
        this.logger = logger;
    }

    @Nullable
    public File getDistPlatformHead() {
        File File;
        File fileChild;
        String distributionKlib = getDistributionKlib();
        if (distributionKlib == null || (File = FileKt.File(distributionKlib)) == null || (fileChild = File.child("platform")) == null) {
            return null;
        }
        return fileChild.child(getTarget().getVisibleName());
    }

    @NotNull
    public Logger getLogger() {
        return this.logger;
    }

    @Override // org.jetbrains.kotlin.konan.library.SearchPathResolverWithTarget
    @NotNull
    public KonanTarget getTarget() {
        return this.target;
    }

    @NotNull
    public List<KonanLibrary> libraryComponentBuilder(@NotNull File file, boolean isDefault) {
        Intrinsics.checkNotNullParameter(file, "file");
        return KonanLibraryImplKt.createKonanLibraryComponents(file, getTarget(), isDefault);
    }

    public boolean libraryMatch(@NotNull KonanLibrary candidate, @NotNull UnresolvedLibrary unresolved) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(unresolved, "unresolved");
        KonanTarget target = getTarget();
        String absolutePath = candidate.getLibraryFile().getAbsolutePath();
        if (candidate.getTargetList().contains(target.getVisibleName())) {
            return super.libraryMatch(candidate, unresolved);
        }
        getLogger().strongWarning("KLIB resolver: Skipping '" + absolutePath + "'. The target doesn't match. Expected '" + target + "', found " + candidate.getTargetList() + '.');
        return false;
    }
}
