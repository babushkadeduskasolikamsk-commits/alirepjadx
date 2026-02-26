package org.jetbrains.kotlin.konan.library.impl;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.BitcodeKotlinLibraryLayout;
import org.jetbrains.kotlin.konan.library.BitcodeWriter;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/impl/BitcodeWriterImpl;", "Lorg/jetbrains/kotlin/konan/library/BitcodeWriter;", "Lorg/jetbrains/kotlin/konan/library/impl/TargetedWriterImpl;", "libraryLayout", "Lorg/jetbrains/kotlin/konan/library/BitcodeKotlinLibraryLayout;", "(Lorg/jetbrains/kotlin/konan/library/BitcodeKotlinLibraryLayout;)V", "bitcodeLayout", "getBitcodeLayout", "()Lorg/jetbrains/kotlin/konan/library/BitcodeKotlinLibraryLayout;", "addNativeBitcode", "", "library", "", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class BitcodeWriterImpl extends TargetedWriterImpl implements BitcodeWriter {

    @NotNull
    private final BitcodeKotlinLibraryLayout bitcodeLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BitcodeWriterImpl(@NotNull BitcodeKotlinLibraryLayout libraryLayout) {
        super(libraryLayout);
        Intrinsics.checkNotNullParameter(libraryLayout, "libraryLayout");
        this.bitcodeLayout = libraryLayout;
        libraryLayout.getKotlinDir().mkdirs();
        libraryLayout.getNativeDir().mkdirs();
    }

    @Override // org.jetbrains.kotlin.konan.library.BitcodeWriter
    public void addNativeBitcode(@NotNull String library) throws IOException {
        Intrinsics.checkNotNullParameter(library, "library");
        new File(library).copyTo(new File(this.bitcodeLayout.getNativeDir(), new File(library).getName()));
    }

    @NotNull
    public final BitcodeKotlinLibraryLayout getBitcodeLayout() {
        return this.bitcodeLayout;
    }
}
