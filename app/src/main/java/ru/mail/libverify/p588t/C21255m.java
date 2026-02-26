package ru.mail.libverify.p588t;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import yg0.C23216e;

/* renamed from: ru.mail.libverify.t.m */
/* loaded from: classes6.dex */
final class C21255m extends Lambda implements Function0<Object> {

    /* renamed from: a */
    final /* synthetic */ C23216e f63080a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21255m(C23216e c23216e) {
        super(0);
        this.f63080a = c23216e;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() {
        return AbstractC21266x.m68319d(this.f63080a.getContext(), this.f63080a.getSimCardData());
    }
}
