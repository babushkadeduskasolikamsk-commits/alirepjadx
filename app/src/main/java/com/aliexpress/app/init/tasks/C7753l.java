package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.p129ut.mini.UTAnalytics;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lr.C18979d;

/* renamed from: com.aliexpress.app.init.tasks.l */
/* loaded from: classes.dex */
public final class C7753l extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23837f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.app.init.tasks.l$b */
    public static final class b implements C18979d.a {
        @Override // lr.C18979d.a
        /* renamed from: a */
        public void mo29229a(boolean z11) {
        }

        @Override // lr.C18979d.a
        /* renamed from: b */
        public void mo29230b() {
        }

        @Override // lr.C18979d.a
        /* renamed from: c */
        public void mo29231c() {
            if (!C18979d.m60878f().m60882h() || C18979d.m60878f().m60880e() < 0) {
                return;
            }
            UTAnalytics.getInstance().updateSessionProperties(MapsKt.mapOf(TuplesKt.m57998to("ae_u_p_s", String.valueOf(C18979d.m60878f().m60880e()))));
        }
    }

    public C7753l() {
        super("GeoIpUtil");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        C18979d.m60878f().m60881g();
        C18979d.m60878f().m60887m(new b());
    }
}
