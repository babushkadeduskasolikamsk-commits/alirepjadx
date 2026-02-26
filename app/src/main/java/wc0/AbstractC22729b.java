package wc0;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.konan.file.File;
import org.jetbrains.kotlin.konan.library.TargetedKotlinLibraryLayout;
import org.jetbrains.kotlin.konan.target.KonanTarget;

/* renamed from: wc0.b */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC22729b {
    /* renamed from: a */
    public static File m72348a(TargetedKotlinLibraryLayout targetedKotlinLibraryLayout) {
        return new File(targetedKotlinLibraryLayout.getTargetDir(), "included");
    }

    /* renamed from: b */
    public static KonanTarget m72349b(TargetedKotlinLibraryLayout targetedKotlinLibraryLayout) {
        return null;
    }

    /* renamed from: c */
    public static File m72350c(TargetedKotlinLibraryLayout targetedKotlinLibraryLayout) {
        File targetsDir = targetedKotlinLibraryLayout.getTargetsDir();
        KonanTarget target = targetedKotlinLibraryLayout.getTarget();
        Intrinsics.checkNotNull(target);
        return new File(targetsDir, target.getVisibleName());
    }

    /* renamed from: d */
    public static File m72351d(TargetedKotlinLibraryLayout targetedKotlinLibraryLayout) {
        return new File(targetedKotlinLibraryLayout.getComponentDir(), "targets");
    }
}
