package ru.mail.libverify.p588t;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;
import yg0.C23216e;

/* renamed from: ru.mail.libverify.t.i */
/* loaded from: classes6.dex */
final class C21251i extends Lambda implements Function0<Object> {

    /* renamed from: a */
    final /* synthetic */ C23216e f63075a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21251i(C23216e c23216e) {
        super(0);
        this.f63075a = c23216e;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() {
        return AbstractC21229m.m68292v(this.f63075a.getStringProperty(InstanceConfig$PropertyType.SYSTEM_ID));
    }
}
