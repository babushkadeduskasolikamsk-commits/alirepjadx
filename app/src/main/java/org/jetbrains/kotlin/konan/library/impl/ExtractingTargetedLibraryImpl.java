package org.jetbrains.kotlin.konan.library.impl;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout;
import org.jetbrains.kotlin.konan.target.KonanTarget;
import org.jetbrains.kotlin.library.impl.ExtractingKotlinLibraryLayout;
import org.jetbrains.kotlin.library.impl.KotlinLibraryLayoutImplKt;
import wc0.AbstractC22729b;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m57991d2 = {"Lorg/jetbrains/kotlin/konan/library/impl/ExtractingTargetedLibraryImpl;", "Lorg/jetbrains/kotlin/library/impl/ExtractingKotlinLibraryLayout;", "Lorg/jetbrains/kotlin/konan/library/TargetedKotlinLibraryLayout;", "zipped", "Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryLayoutImpl;", "(Lorg/jetbrains/kotlin/konan/library/impl/TargetedLibraryLayoutImpl;)V", "includedDir", "Lorg/jetbrains/kotlin/konan/file/File;", "getIncludedDir", "()Lorg/jetbrains/kotlin/konan/file/File;", "includedDir$delegate", "Lkotlin/Lazy;", "kotlin-native-utils"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public class ExtractingTargetedLibraryImpl extends ExtractingKotlinLibraryLayout implements TargetedKotlinLibraryLayout {

    /* renamed from: includedDir$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy includedDir;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractingTargetedLibraryImpl(@NotNull final TargetedLibraryLayoutImpl zipped) {
        super(zipped);
        Intrinsics.checkNotNullParameter(zipped, "zipped");
        this.includedDir = LazyKt.lazy(new Function0<File>() { // from class: org.jetbrains.kotlin.konan.library.impl.ExtractingTargetedLibraryImpl$includedDir$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                TargetedLibraryLayoutImpl targetedLibraryLayoutImpl = zipped;
                return KotlinLibraryLayoutImplKt.extractDir(targetedLibraryLayoutImpl, targetedLibraryLayoutImpl.getIncludedDir());
            }
        });
    }

    @Override // org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout
    @NotNull
    public File getIncludedDir() {
        return (File) this.includedDir.getValue();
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
