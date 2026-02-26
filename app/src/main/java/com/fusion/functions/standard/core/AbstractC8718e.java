package com.fusion.functions.standard.core;

import com.fusion.InterfaceC8554b;
import com.fusion.functions.C8687f;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.functions.standard.core.e */
/* loaded from: classes.dex */
public abstract class AbstractC8718e {
    /* renamed from: a */
    public static final InterfaceC8684c m32902a(InterfaceC8554b interfaceC8554b, String functionName) {
        Intrinsics.checkNotNullParameter(interfaceC8554b, "<this>");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        InterfaceC8684c interfaceC8684c = interfaceC8554b.mo32420l().get(functionName);
        return interfaceC8684c == null ? C8687f.f26840b.get(functionName) : interfaceC8684c;
    }
}
