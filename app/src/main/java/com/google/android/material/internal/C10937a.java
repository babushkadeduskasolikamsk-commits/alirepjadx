package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.InterfaceC10952j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.material.internal.a */
/* loaded from: classes5.dex */
public class C10937a {

    /* renamed from: a */
    public final Map f33657a = new HashMap();

    /* renamed from: b */
    public final Set f33658b = new HashSet();

    /* renamed from: c */
    public b f33659c;

    /* renamed from: d */
    public boolean f33660d;

    /* renamed from: e */
    public boolean f33661e;

    /* renamed from: com.google.android.material.internal.a$a */
    public class a implements InterfaceC10952j.a {
        public a() {
        }

        @Override // com.google.android.material.internal.InterfaceC10952j.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo38998a(InterfaceC10952j interfaceC10952j, boolean z11) {
            if (!z11) {
                C10937a c10937a = C10937a.this;
                if (!c10937a.m38997r(interfaceC10952j, c10937a.f33661e)) {
                    return;
                }
            } else if (!C10937a.this.m38986g(interfaceC10952j)) {
                return;
            }
            C10937a.this.m38992m();
        }
    }

    /* renamed from: com.google.android.material.internal.a$b */
    public interface b {
        /* renamed from: a */
        void mo38512a(Set set);
    }

    /* renamed from: e */
    public void m38984e(InterfaceC10952j interfaceC10952j) {
        this.f33657a.put(Integer.valueOf(interfaceC10952j.getId()), interfaceC10952j);
        if (interfaceC10952j.isChecked()) {
            m38986g(interfaceC10952j);
        }
        interfaceC10952j.setInternalOnCheckedChangeListener(new a());
    }

    /* renamed from: f */
    public void m38985f(int i11) {
        InterfaceC10952j interfaceC10952j = (InterfaceC10952j) this.f33657a.get(Integer.valueOf(i11));
        if (interfaceC10952j != null && m38986g(interfaceC10952j)) {
            m38992m();
        }
    }

    /* renamed from: g */
    public final boolean m38986g(InterfaceC10952j interfaceC10952j) {
        int id2 = interfaceC10952j.getId();
        if (this.f33658b.contains(Integer.valueOf(id2))) {
            return false;
        }
        InterfaceC10952j interfaceC10952j2 = (InterfaceC10952j) this.f33657a.get(Integer.valueOf(m38990k()));
        if (interfaceC10952j2 != null) {
            m38997r(interfaceC10952j2, false);
        }
        boolean zAdd = this.f33658b.add(Integer.valueOf(id2));
        if (!interfaceC10952j.isChecked()) {
            interfaceC10952j.setChecked(true);
        }
        return zAdd;
    }

    /* renamed from: h */
    public void m38987h() {
        boolean zIsEmpty = this.f33658b.isEmpty();
        Iterator it = this.f33657a.values().iterator();
        while (it.hasNext()) {
            m38997r((InterfaceC10952j) it.next(), false);
        }
        if (zIsEmpty) {
            return;
        }
        m38992m();
    }

    /* renamed from: i */
    public Set m38988i() {
        return new HashSet(this.f33658b);
    }

    /* renamed from: j */
    public List m38989j(ViewGroup viewGroup) {
        Set setM38988i = m38988i();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof InterfaceC10952j) && setM38988i.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public int m38990k() {
        if (!this.f33660d || this.f33658b.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f33658b.iterator().next()).intValue();
    }

    /* renamed from: l */
    public boolean m38991l() {
        return this.f33660d;
    }

    /* renamed from: m */
    public final void m38992m() {
        b bVar = this.f33659c;
        if (bVar != null) {
            bVar.mo38512a(m38988i());
        }
    }

    /* renamed from: n */
    public void m38993n(InterfaceC10952j interfaceC10952j) {
        interfaceC10952j.setInternalOnCheckedChangeListener(null);
        this.f33657a.remove(Integer.valueOf(interfaceC10952j.getId()));
        this.f33658b.remove(Integer.valueOf(interfaceC10952j.getId()));
    }

    /* renamed from: o */
    public void m38994o(b bVar) {
        this.f33659c = bVar;
    }

    /* renamed from: p */
    public void m38995p(boolean z11) {
        this.f33661e = z11;
    }

    /* renamed from: q */
    public void m38996q(boolean z11) {
        if (this.f33660d != z11) {
            this.f33660d = z11;
            m38987h();
        }
    }

    /* renamed from: r */
    public final boolean m38997r(InterfaceC10952j interfaceC10952j, boolean z11) {
        int id2 = interfaceC10952j.getId();
        if (!this.f33658b.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (z11 && this.f33658b.size() == 1 && this.f33658b.contains(Integer.valueOf(id2))) {
            interfaceC10952j.setChecked(true);
            return false;
        }
        boolean zRemove = this.f33658b.remove(Integer.valueOf(id2));
        if (interfaceC10952j.isChecked()) {
            interfaceC10952j.setChecked(false);
        }
        return zRemove;
    }
}
