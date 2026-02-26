package ru.mail.libverify.p588t;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* renamed from: ru.mail.libverify.t.u */
/* loaded from: classes6.dex */
final class C21263u extends Lambda implements Function0<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f63089a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21263u(Context context) {
        super(0);
        this.f63089a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() throws ClassNotFoundException {
        Boolean boolM68316a = AbstractC21266x.m68316a(this.f63089a);
        return boolM68316a == null ? "no_data" : boolM68316a;
    }
}
