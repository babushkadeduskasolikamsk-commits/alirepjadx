package org.jetbrains.kotlin.konan.library.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.KonanLibraryLayout;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.library.impl.KotlinLibraryLayoutForWriter;
import wc0.AbstractC22728a;
import wc0.AbstractC22729b;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/impl/KonanLibraryLayoutForWriter;", "Lorg/jetbrains/kotlin/konan/library/KonanLibraryLayout;", "Lorg/jetbrains/kotlin/library/impl/KotlinLibraryLayoutForWriter;", "libFile", "Lorg/jetbrains/kotlin/konan/file/File;", "unzippedDir", "target", "Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "(Lorg/jetbrains/kotlin/konan/file/File;Lorg/jetbrains/kotlin/konan/file/File;Lorg/jetbrains/kotlin/konan/target/KonanTarget;)V", "getTarget", "()Lorg/jetbrains/kotlin/konan/target/KonanTarget;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KonanLibraryLayoutForWriter extends KotlinLibraryLayoutForWriter implements KonanLibraryLayout {

    @NotNull
    private final KonanTarget target;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KonanLibraryLayoutForWriter(@NotNull File libFile, @NotNull File unzippedDir, @NotNull KonanTarget target) {
        super(libFile, unzippedDir, (String) null, 4, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(libFile, "libFile");
        Intrinsics.checkNotNullParameter(unzippedDir, "unzippedDir");
        Intrinsics.checkNotNullParameter(target, "target");
        this.target = target;
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout
    public /* synthetic */ File getIncludedDir() {
        return AbstractC22729b.m72348a(this);
    }

    @Override // org.jetbrains.kotlin.konan.library.BitcodeKotlinLibraryLayout
    public /* synthetic */ File getKotlinDir() {
        return AbstractC22728a.m72344a(this);
    }

    @Override // org.jetbrains.kotlin.konan.library.BitcodeKotlinLibraryLayout
    public /* synthetic */ File getMainBitcodeFile() {
        return AbstractC22728a.m72345b(this);
    }

    @Override // org.jetbrains.kotlin.konan.library.BitcodeKotlinLibraryLayout
    public /* synthetic */ String getMainBitcodeFileName() {
        return AbstractC22728a.m72346c(this);
    }

    @Override // org.jetbrains.kotlin.konan.library.BitcodeKotlinLibraryLayout
    public /* synthetic */ File getNativeDir() {
        return AbstractC22728a.m72347d(this);
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout
    @NotNull
    public KonanTarget getTarget() {
        return this.target;
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout
    public /* synthetic */ File getTargetDir() {
        return AbstractC22729b.m72350c(this);
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout
    public /* synthetic */ File getTargetsDir() {
        return AbstractC22729b.m72351d(this);
    }
}
