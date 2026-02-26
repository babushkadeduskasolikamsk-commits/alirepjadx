package b00;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8907a;
import d00.AbstractC13880c;
import d00.C13884d0;
import java.util.ArrayList;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: b00.h0 */
/* loaded from: classes5.dex */
public final class C3159h0 extends AbstractRunnableC3179m0 {

    /* renamed from: b */
    public final Map f11442b;

    /* renamed from: c */
    public final /* synthetic */ C3183n0 f11443c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3159h0(C3183n0 c3183n0, Map map) {
        super(c3183n0, null);
        Objects.requireNonNull(c3183n0);
        this.f11443c = c3183n0;
        this.f11442b = map;
    }

    @Override // b00.AbstractRunnableC3179m0
    /* renamed from: a */
    public final void mo14719a() {
        C3183n0 c3183n0 = this.f11443c;
        C13884d0 c13884d0 = new C13884d0(c3183n0.m14774D());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map map = this.f11442b;
        for (C8907a.f fVar : map.keySet()) {
            if (!fVar.m34029j() || ((C3147e0) map.get(fVar)).m14665b()) {
                arrayList2.add(fVar);
            } else {
                arrayList.add(fVar);
            }
        }
        int i11 = 0;
        int iM49267a = -1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i11 < size) {
                iM49267a = c13884d0.m49267a(c3183n0.m14773C(), (C8907a.f) arrayList.get(i11));
                i11++;
                if (iM49267a != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i11 < size2) {
                iM49267a = c13884d0.m49267a(c3183n0.m14773C(), (C8907a.f) arrayList2.get(i11));
                i11++;
                if (iM49267a == 0) {
                    break;
                }
            }
        }
        if (iM49267a != 0) {
            c3183n0.m14771A().m14872k(new C3151f0(this, c3183n0, new ConnectionResult(iM49267a, null)));
            return;
        }
        if (c3183n0.m14776F() && c3183n0.m14775E() != null) {
            c3183n0.m14775E().mo50770a();
        }
        for (C8907a.f fVar2 : map.keySet()) {
            AbstractC13880c.c cVar = (AbstractC13880c.c) map.get(fVar2);
            if (!fVar2.m34029j() || c13884d0.m49267a(c3183n0.m14773C(), fVar2) == 0) {
                fVar2.m34037s(cVar);
            } else {
                c3183n0.m14771A().m14872k(new C3155g0(this, c3183n0, cVar));
            }
        }
    }
}
