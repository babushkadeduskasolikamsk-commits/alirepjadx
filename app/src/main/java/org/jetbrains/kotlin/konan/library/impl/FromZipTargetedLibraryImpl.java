package org.jetbrains.kotlin.konan.library.impl;

import java.nio.file.FileSystem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.library.impl.FromZipBaseLibraryImpl;
import wc0.AbstractC22729b;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/impl/FromZipTargetedLibraryImpl;", "Lorg/jetbrains/kotlin/library/impl/FromZipBaseLibraryImpl;", "Lorg/jetbrains/kotlin/konan/library/TargetedKotlinLibraryLayout;", "zipped", "Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryLayoutImpl;", "zipFileSystem", "Ljava/nio/file/FileSystem;", "(Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryLayoutImpl;Ljava/nio/file/FileSystem;)V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
class FromZipTargetedLibraryImpl extends FromZipBaseLibraryImpl implements TargetedKotlinLibraryLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromZipTargetedLibraryImpl(@NotNull TargetedLibraryLayoutImpl zipped, @NotNull FileSystem zipFileSystem) {
        super(zipped, zipFileSystem);
        Intrinsics.checkNotNullParameter(zipped, "zipped");
        Intrinsics.checkNotNullParameter(zipFileSystem, "zipFileSystem");
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout
    public /* synthetic */ File getIncludedDir() {
        return AbstractC22729b.m72348a(this);
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout
    public /* synthetic */ KonanTarget getTarget() {
        return AbstractC22729b.m72349b(this);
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
