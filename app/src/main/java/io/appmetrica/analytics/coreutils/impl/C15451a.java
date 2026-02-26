package io.appmetrica.analytics.coreutils.impl;

import io.appmetrica.analytics.coreutils.internal.system.RootChecker;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.coreutils.impl.a */
/* loaded from: classes5.dex */
public final class C15451a extends ArrayList {
    public C15451a() {
        if (RootChecker.isSuperuserApkExists()) {
            add("Superuser.apk");
        }
        if (RootChecker.isSuperuserNativeLibExists()) {
            add("su.so");
        }
    }
}
