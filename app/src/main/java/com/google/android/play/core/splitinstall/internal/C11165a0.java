package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.io.File;

/* renamed from: com.google.android.play.core.splitinstall.internal.a0 */
/* loaded from: classes5.dex */
public final class C11165a0 implements InterfaceC11194o {
    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11194o
    /* renamed from: a */
    public final boolean mo40443a(Object obj, File file, File file2) {
        try {
            return !((Boolean) AbstractC11181h0.m40475f(Class.forName("dalvik.system.DexFile"), "isDexOptNeeded", Boolean.class, String.class, file.getPath())).booleanValue();
        } catch (ClassNotFoundException unused) {
            Log.e("SplitCompat", "Unexpected missing dalvik.system.DexFile.");
            return false;
        }
    }
}
