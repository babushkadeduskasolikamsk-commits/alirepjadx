package ru.mail.libverify.p588t;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import ru.mail.libverify.p582o0.AbstractC21229m;
import uf0.InterfaceC22236o;

/* renamed from: ru.mail.libverify.t.r */
/* loaded from: classes6.dex */
final class C21260r extends Lambda implements Function0<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f63085a;

    /* renamed from: b */
    final /* synthetic */ InterfaceC22236o f63086b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21260r(Context context, InterfaceC22236o interfaceC22236o) {
        super(0);
        this.f63085a = context;
        this.f63086b = interfaceC22236o;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() {
        if (AbstractC21229m.m68283m(this.f63085a, "android.permission.READ_PHONE_STATE")) {
            return Boolean.valueOf(this.f63086b.mo52153e());
        }
        return null;
    }
}
