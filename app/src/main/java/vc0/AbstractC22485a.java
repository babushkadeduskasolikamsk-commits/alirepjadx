package vc0;

import org.jetbrains.kotlin.buildtools.api.jvm.ClasspathSnapshotBasedIncrementalJvmCompilationConfiguration;

/* renamed from: vc0.a */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC22485a {
    /* renamed from: a */
    public static /* synthetic */ ClasspathSnapshotBasedIncrementalJvmCompilationConfiguration m71769a(ClasspathSnapshotBasedIncrementalJvmCompilationConfiguration classpathSnapshotBasedIncrementalJvmCompilationConfiguration, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: assureNoClasspathSnapshotsChanges");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return classpathSnapshotBasedIncrementalJvmCompilationConfiguration.assureNoClasspathSnapshotsChanges(z11);
    }
}
