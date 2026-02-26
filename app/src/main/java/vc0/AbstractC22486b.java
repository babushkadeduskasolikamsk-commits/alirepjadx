package vc0;

import org.jetbrains.kotlin.buildtools.api.jvm.IncrementalJvmCompilationConfiguration;

/* renamed from: vc0.b */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC22486b {
    /* renamed from: a */
    public static /* synthetic */ IncrementalJvmCompilationConfiguration m71770a(IncrementalJvmCompilationConfiguration incrementalJvmCompilationConfiguration, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceNonIncrementalMode");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return incrementalJvmCompilationConfiguration.forceNonIncrementalMode(z11);
    }
}
