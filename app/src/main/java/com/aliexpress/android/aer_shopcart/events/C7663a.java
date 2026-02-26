package com.aliexpress.android.aer_shopcart.events;

import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p716wo.AbstractC22812v;
import va0.C22471z;
import zd0.C23396b;
import zd0.InterfaceC23395a;

/* renamed from: com.aliexpress.android.aer_shopcart.events.a */
/* loaded from: classes4.dex */
public final class C7663a implements InterfaceC23395a {

    /* renamed from: a */
    public final Fragment f23709a;

    /* renamed from: b */
    public final C23396b f23710b;

    /* renamed from: c */
    public final String f23711c;

    /* renamed from: d */
    public final String f23712d;

    /* renamed from: e */
    public final KClass f23713e;

    /* renamed from: f */
    public final String f23714f;

    /* renamed from: com.aliexpress.android.aer_shopcart.events.a$a */
    public static final class a extends MaterialDialog.AbstractC4418e {
        public a() {
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.AbstractC4418e
        /* renamed from: c */
        public void mo18528c(MaterialDialog dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            super.mo18528c(dialog);
            C23396b.m74045g(C7663a.this.f23710b, "deletionEvent", new JSONObject(), null, 4, null);
            C23396b c23396b = C7663a.this.f23710b;
            C22471z c22471z = new C22471z();
            Unit unit = Unit.INSTANCE;
            C23396b.m74045g(c23396b, "deletionEvent", c22471z.m71745a(), null, 4, null);
        }
    }

    public C7663a(Fragment fragment, C23396b mixerEventsController) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mixerEventsController, "mixerEventsController");
        this.f23709a = fragment;
        this.f23710b = mixerEventsController;
        this.f23711c = "onDeleteEvent";
        this.f23712d = "ShopcartScreen_" + getKey();
        this.f23713e = Reflection.getOrCreateKotlinClass(Object.class);
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: a */
    public KClass mo698a() {
        return this.f23713e;
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: b */
    public String mo699b() {
        return this.f23714f;
    }

    @Override // zd0.InterfaceC23395a
    public String getId() {
        return this.f23712d;
    }

    @Override // zd0.InterfaceC23395a
    public String getKey() {
        return this.f23711c;
    }

    @Override // zd0.InterfaceC23395a
    public void onEvent(@NotNull Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        new MaterialDialog.C4417d(this.f23709a.m9619r4()).m18509f(AbstractC22812v.f67713c).m18521r(AbstractC22812v.f67712b).m18519p(AbstractC22812v.f67711a).m18506c(new a()).m18523t();
    }
}
