package com.fusion.functions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.functions.f */
/* loaded from: classes.dex */
public final class C8687f implements InterfaceC8685d {

    /* renamed from: b */
    public static final C8687f f26840b = new C8687f();

    /* renamed from: a */
    public final /* synthetic */ C8686e f26841a = new C8686e();

    @Override // com.fusion.functions.InterfaceC8685d
    /* renamed from: a */
    public void mo32889a(InterfaceC8684c function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f26841a.mo32889a(function);
    }

    @Override // com.fusion.functions.InterfaceC8685d
    /* renamed from: b */
    public void mo32890b(InterfaceC8684c function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f26841a.mo32890b(function);
    }

    @Override // com.fusion.functions.InterfaceC8685d
    /* renamed from: c */
    public void mo32891c(List functions) {
        Intrinsics.checkNotNullParameter(functions, "functions");
        this.f26841a.mo32891c(functions);
    }

    @Override // com.fusion.functions.InterfaceC8685d
    public void clearAll() {
        this.f26841a.clearAll();
    }

    @Override // com.fusion.functions.InterfaceC8685d
    public InterfaceC8684c get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f26841a.get(name);
    }
}
