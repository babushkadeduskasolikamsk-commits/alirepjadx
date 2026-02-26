package f00;

import android.content.Context;
import b00.AbstractC3210u;
import b00.InterfaceC3190p;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.Task;
import d00.C13925r;
import d00.InterfaceC13922q;
import i10.C15270j;
import y00.AbstractC23091d;

/* renamed from: f00.d */
/* loaded from: classes5.dex */
public final class C14337d extends AbstractC8909c implements InterfaceC13922q {

    /* renamed from: l */
    public static final C8907a.g f42441l;

    /* renamed from: m */
    public static final C8907a.a f42442m;

    /* renamed from: n */
    public static final C8907a f42443n;

    static {
        C8907a.g gVar = new C8907a.g();
        f42441l = gVar;
        C14335b c14335b = new C14335b();
        f42442m = c14335b;
        f42443n = new C8907a("ClientTelemetry.API", c14335b, gVar);
    }

    public C14337d(Context context, C13925r c13925r) {
        super(context, f42443n, c13925r, AbstractC8909c.a.f28159c);
    }

    @Override // d00.InterfaceC13922q
    /* renamed from: c */
    public final Task mo49354c(final TelemetryData telemetryData) {
        AbstractC3210u.a aVarM14834a = AbstractC3210u.m14834a();
        aVarM14834a.m14841d(AbstractC23091d.f68468a);
        aVarM14834a.m14840c(false);
        aVarM14834a.m14839b(new InterfaceC3190p() { // from class: f00.c
            @Override // b00.InterfaceC3190p
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                C8907a.g gVar = C14337d.f42441l;
                ((C14334a) ((C14338e) obj).m49200H()).m50569E2(telemetryData);
                ((C15270j) obj2).m53169c(null);
            }
        });
        return m34043l(aVarM14834a.m14838a());
    }
}
