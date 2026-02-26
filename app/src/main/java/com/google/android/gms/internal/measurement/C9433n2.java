package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.internal.AbstractC10720w6;
import d00.AbstractC13910m;
import p315j$.util.Objects;
import q00.BinderC20341b;

/* renamed from: com.google.android.gms.internal.measurement.n2 */
/* loaded from: classes5.dex */
public final class C9433n2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Context f29191e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f29192f;

    /* renamed from: g */
    public final /* synthetic */ C9502r3 f29193g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9433n2(C9502r3 c9502r3, Context context, Bundle bundle) {
        super(c9502r3, true);
        this.f29191e = context;
        this.f29192f = bundle;
        Objects.requireNonNull(c9502r3);
        this.f29193g = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        try {
            Context context = this.f29191e;
            AbstractC13910m.m49335l(context);
            String strM37657a = AbstractC10720w6.m37657a(context);
            AbstractC13910m.m49335l(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strM37657a)) {
                strM37657a = AbstractC10720w6.m37657a(context);
            }
            Boolean boolM37659c = AbstractC10720w6.m37659c("google_analytics_force_disable_updates", resources, strM37657a);
            C9502r3 c9502r3 = this.f29193g;
            c9502r3.m35496l(c9502r3.m35501r(context, boolM37659c == null || !boolM37659c.booleanValue()));
            if (c9502r3.m35495k() == null) {
                c9502r3.m35493i();
                return;
            }
            int iM34207a = DynamiteModule.m34207a(context, ModuleDescriptor.MODULE_ID);
            ((InterfaceC9551u1) AbstractC13910m.m49335l(c9502r3.m35495k())).initialize(BinderC20341b.m65073D2(context), new zzdd(130000L, Math.max(iM34207a, r0), Boolean.TRUE.equals(boolM37659c) || DynamiteModule.m34208b(context, ModuleDescriptor.MODULE_ID) < iM34207a, this.f29192f, AbstractC10720w6.m37657a(context)), this.f29059a);
        } catch (Exception e11) {
            this.f29193g.m35492h(e11, true, false);
        }
    }
}
