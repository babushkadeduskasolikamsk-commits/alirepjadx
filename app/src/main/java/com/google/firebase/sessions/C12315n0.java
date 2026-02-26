package com.google.firebase.sessions;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.n0 */
/* loaded from: classes5.dex */
public final class C12315n0 implements InterfaceC12313m0 {

    /* renamed from: a */
    public static final C12315n0 f37043a = new C12315n0();

    @Override // com.google.firebase.sessions.InterfaceC12313m0
    public UUID next() {
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        return uuidRandomUUID;
    }
}
