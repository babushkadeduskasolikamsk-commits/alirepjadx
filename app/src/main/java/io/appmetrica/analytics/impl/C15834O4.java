package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.O4 */
/* loaded from: classes6.dex */
public final class C15834O4 implements InterfaceC16703xa, InterfaceC16113Zk, InterfaceC16753za {

    /* renamed from: a */
    public final Context f46615a;

    /* renamed from: b */
    public final C16173c5 f46616b;

    /* renamed from: c */
    public final C15803Ml f46617c;

    /* renamed from: d */
    public final C16160bh f46618d;

    /* renamed from: e */
    public final C15972U f46619e;

    /* renamed from: f */
    public final C16001V4 f46620f;

    /* renamed from: g */
    public final C16590sm f46621g;

    /* renamed from: h */
    public ArrayList f46622h;

    /* renamed from: i */
    public final C16198d5 f46623i;

    /* renamed from: j */
    public final C15749Kf f46624j;

    /* renamed from: k */
    public final C16522q4 f46625k;

    /* renamed from: l */
    public final C15869Pf f46626l;

    /* renamed from: m */
    public final Object f46627m;

    public C15834O4(@NonNull Context context, @NonNull C15898Qk c15898Qk, @NonNull C16173c5 c16173c5, @NonNull C15639G4 c15639g4, @NonNull C15749Kf c15749Kf) {
        this(context, c15898Qk, c16173c5, c15639g4, new C16160bh(c15639g4.f46138b), c15749Kf, new C16198d5(), new C15882Q4(), new C15972U(new C15948T(), new C15853P(), new C15781M(), C16278ga.m54855h().m54876u().m53641a(), "ServicePublic"), new C15869Pf());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16703xa
    /* renamed from: a */
    public final void mo53884a(@NonNull C15614F4 c15614f4) {
        C16160bh c16160bh = this.f46618d;
        c16160bh.f47395a = c16160bh.f47395a.mergeFrom(c15614f4);
    }

    /* renamed from: b */
    public final synchronized void m54117b(@NonNull C15762L4 c15762l4) {
        this.f46623i.f47510a.remove(c15762l4);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16703xa
    @NonNull
    /* renamed from: c */
    public final EnumC15906R5 mo54118c() {
        return EnumC15906R5.f46766e;
    }

    @NonNull
    /* renamed from: d */
    public final C15614F4 m54119d() {
        return this.f46618d.f47395a;
    }

    @NonNull
    /* renamed from: e */
    public final C15749Kf m54120e() {
        return this.f46624j;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16703xa
    @NonNull
    public final Context getContext() {
        return this.f46615a;
    }

    public C15834O4(Context context, C15898Qk c15898Qk, C16173c5 c16173c5, C15639G4 c15639g4, C16160bh c16160bh, C15749Kf c15749Kf, C16198d5 c16198d5, C15882Q4 c15882q4, C15972U c15972u, C15869Pf c15869Pf) {
        this.f46622h = new ArrayList();
        this.f46627m = new Object();
        Context applicationContext = context.getApplicationContext();
        this.f46615a = applicationContext;
        this.f46616b = c16173c5;
        this.f46618d = c16160bh;
        this.f46623i = c16198d5;
        this.f46620f = C15882Q4.m54140a(this);
        C15803Ml c15803MlM54158a = c15898Qk.m54158a(applicationContext, c16173c5, c15639g4.f46137a);
        this.f46617c = c15803MlM54158a;
        this.f46619e = c15972u;
        c15972u.mo54305a(applicationContext, c15803MlM54158a.m54069e());
        this.f46625k = AbstractC16547r4.m55302a(c15803MlM54158a, c15972u, applicationContext);
        this.f46621g = c15882q4.m54141a(this, c15803MlM54158a);
        this.f46624j = c15749Kf;
        this.f46626l = c15869Pf;
        c15898Qk.m54159a(c16173c5, this);
    }

    /* renamed from: a */
    public final synchronized void m54113a(@NonNull C15762L4 c15762l4) {
        this.f46623i.f47510a.add(c15762l4);
        ResultReceiverC15541C6.m53703a(c15762l4.f46427c, this.f46625k.m55248a(AbstractC15899Ql.m54161a(this.f46617c.m54069e().f48427l)));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16703xa
    @NonNull
    /* renamed from: b */
    public final C16173c5 mo54116b() {
        return this.f46616b;
    }

    /* renamed from: a */
    public final void m54115a(@NonNull C15954T5 c15954t5, @NonNull C15762L4 c15762l4) {
        C16001V4 c16001v4 = this.f46620f;
        c16001v4.getClass();
        c16001v4.m54363a(c15954t5, new C15977U4(c15762l4));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16113Zk
    /* renamed from: a */
    public final void mo53887a(@NonNull C16539ql c16539ql) {
        this.f46619e.f46902c = c16539ql;
        synchronized (this.f46627m) {
            try {
                Iterator it = this.f46623i.f47510a.iterator();
                while (it.hasNext()) {
                    C15762L4 c15762l4 = (C15762L4) it.next();
                    ResultReceiverC15541C6.m53703a(c15762l4.f46427c, this.f46625k.m55248a(AbstractC15899Ql.m54161a(c16539ql.f48427l)));
                }
                ArrayList arrayList = new ArrayList();
                Iterator it2 = this.f46622h.iterator();
                while (it2.hasNext()) {
                    C15888Qa c15888Qa = (C15888Qa) it2.next();
                    if (AbstractC16414ll.m55093a(c16539ql, c15888Qa.f46735b, c15888Qa.f46736c, new C15840Oa())) {
                        ResultReceiverC15541C6.m53703a(c15888Qa.f46734a, this.f46625k.m55248a(c15888Qa.f46736c));
                    } else {
                        arrayList.add(c15888Qa);
                    }
                }
                this.f46622h = new ArrayList(arrayList);
                if (!arrayList.isEmpty()) {
                    this.f46621g.m55402b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16113Zk
    /* renamed from: a */
    public final void mo53885a(@NonNull EnumC15945Sk enumC15945Sk, @Nullable C16539ql c16539ql) {
        synchronized (this.f46627m) {
            try {
                Iterator it = this.f46622h.iterator();
                while (it.hasNext()) {
                    C15888Qa c15888Qa = (C15888Qa) it.next();
                    ResultReceiverC15541C6.m53702a(c15888Qa.f46734a, enumC15945Sk, this.f46625k.m55248a(c15888Qa.f46736c));
                }
                this.f46622h.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public final void m54114a(@Nullable C15888Qa c15888Qa) {
        ResultReceiver resultReceiver;
        HashMap map;
        List<String> list;
        HashMap map2 = new HashMap();
        if (c15888Qa != null) {
            list = c15888Qa.f46735b;
            resultReceiver = c15888Qa.f46734a;
            map = c15888Qa.f46736c;
        } else {
            resultReceiver = null;
            map = map2;
            list = null;
        }
        boolean zM54064a = this.f46617c.m54064a(list, map);
        if (!zM54064a) {
            ResultReceiverC15541C6.m53703a(resultReceiver, this.f46625k.m55248a(map));
        }
        if (!this.f46617c.m54070f()) {
            if (zM54064a) {
                ResultReceiverC15541C6.m53703a(resultReceiver, this.f46625k.m55248a(map));
                return;
            }
            return;
        }
        synchronized (this.f46627m) {
            if (zM54064a && c15888Qa != null) {
                try {
                    this.f46622h.add(c15888Qa);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f46621g.m55402b();
    }

    /* renamed from: a */
    public final void m54111a(@Nullable ResultReceiver resultReceiver) {
        this.f46626l.m54138a(new C15810N4(resultReceiver));
    }

    @NonNull
    /* renamed from: a */
    public final C16522q4 m54110a() {
        return this.f46625k;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16753za
    /* renamed from: a */
    public final void mo54112a(@NonNull C15639G4 c15639g4) {
        this.f46617c.m54061a(c15639g4.f46137a);
        mo53884a(c15639g4.f46138b);
    }
}
