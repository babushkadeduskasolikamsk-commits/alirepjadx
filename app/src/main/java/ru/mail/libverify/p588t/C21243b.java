package ru.mail.libverify.p588t;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import ru.mail.libverify.p568c.C21116a;
import vg0.AbstractC22499a;

/* renamed from: ru.mail.libverify.t.b */
/* loaded from: classes6.dex */
final class C21243b extends Lambda implements Function0<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f63066a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21243b(Context context) {
        super(0);
        this.f63066a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Object invoke() {
        return new JSONArray(AbstractC22499a.m71810q(new C21116a(this.f63066a).m67759b()));
    }
}
