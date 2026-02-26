package d00;

import a00.C0013d;
import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: d00.e */
/* loaded from: classes.dex */
public abstract class AbstractC13886e extends AbstractC13880c implements C8907a.f, InterfaceC13878b0 {

    /* renamed from: J */
    public static volatile Executor f41293J;

    /* renamed from: G */
    public final C13883d f41294G;

    /* renamed from: H */
    public final Set f41295H;

    /* renamed from: I */
    public final Account f41296I;

    public AbstractC13886e(Context context, Looper looper, int i11, C13883d c13883d, AbstractC8910d.b bVar, AbstractC8910d.c cVar) {
        this(context, looper, i11, c13883d, (InterfaceC3146e) bVar, (InterfaceC3178m) cVar);
    }

    /* renamed from: r0 */
    public static void m49270r0(Executor executor) {
        f41293J = executor;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: A */
    public Executor mo49194A() {
        return f41293J;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: G */
    public final Set mo49199G() {
        return this.f41295H;
    }

    @Override // com.google.android.gms.common.api.C8907a.f
    /* renamed from: l */
    public Set mo34031l() {
        return mo34030k() ? this.f41295H : Collections.EMPTY_SET;
    }

    /* renamed from: o0 */
    public final C13883d m49271o0() {
        return this.f41294G;
    }

    /* renamed from: q0 */
    public final Set m49273q0(Set set) {
        Set setM49272p0 = m49272p0(set);
        Iterator it = setM49272p0.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setM49272p0;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: y */
    public final Account mo49241y() {
        return this.f41296I;
    }

    public AbstractC13886e(Context context, Looper looper, int i11, C13883d c13883d, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
        this(context, looper, AbstractC13889f.m49275b(context), C0013d.m8p(), i11, c13883d, (InterfaceC3146e) AbstractC13910m.m49335l(interfaceC3146e), (InterfaceC3178m) AbstractC13910m.m49335l(interfaceC3178m));
    }

    public AbstractC13886e(Context context, Looper looper, AbstractC13889f abstractC13889f, C0013d c0013d, int i11, C13883d c13883d, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
        super(context, looper, abstractC13889f, c0013d, i11, interfaceC3146e == null ? null : new C13941z(interfaceC3146e), interfaceC3178m != null ? new C13875a0(interfaceC3178m) : null, c13883d.m49258i());
        this.f41294G = c13883d;
        this.f41296I = c13883d.m49250a();
        this.f41295H = m49273q0(c13883d.m49253d());
    }

    /* renamed from: p0 */
    public Set m49272p0(Set set) {
        return set;
    }
}
