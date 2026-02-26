package org.jetbrains.kotlin.konan.library.impl;

import java.nio.file.FileSystem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.BitcodeKotlinLibraryLayout;
import wc0.AbstractC22728a;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/impl/FromZipBitcodeLibraryImpl;", "Lorg/jetbrains/kotlin/konan/library/impl/FromZipTargetedLibraryImpl;", "Lorg/jetbrains/kotlin/konan/library/BitcodeKotlinLibraryLayout;", "zipped", "Lorg/jetbrains/kotlin/konan/library/impl/BitcodeLibraryLayoutImpl;", "zipFileSystem", "Ljava/nio/file/FileSystem;", "(Lorg/jetbrains/kotlin/konan/library/impl/BitcodeLibraryLayoutImpl;Ljava/nio/file/FileSystem;)V", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
final class FromZipBitcodeLibraryImpl extends FromZipTargetedLibraryImpl implements BitcodeKotlinLibraryLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromZipBitcodeLibraryImpl(@NotNull BitcodeLibraryLayoutImpl zipped, @NotNull FileSystem zipFileSystem) {
        super(zipped, zipFileSystem);
        Intrinsics.checkNotNullParameter(zipped, "zipped");
        Intrinsics.checkNotNullParameter(zipFileSystem, "zipFileSystem");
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
}
