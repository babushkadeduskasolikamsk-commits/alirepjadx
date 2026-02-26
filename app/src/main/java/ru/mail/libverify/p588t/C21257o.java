package ru.mail.libverify.p588t;

import android.content.Context;
import android.telephony.TelephonyManager;
import hh0.AbstractC15131a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* renamed from: ru.mail.libverify.t.o */
/* loaded from: classes6.dex */
final class C21257o extends Lambda implements Function0<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f63082a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21257o(Context context) {
        super(0);
        this.f63082a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() {
        try {
            return Boolean.valueOf(((TelephonyManager) this.f63082a.getSystemService("phone")).isNetworkRoaming());
        } catch (Throwable unused) {
            AbstractC15131a.m52857f("Utils", "failed to detect roaming");
            return null;
        }
    }
}
