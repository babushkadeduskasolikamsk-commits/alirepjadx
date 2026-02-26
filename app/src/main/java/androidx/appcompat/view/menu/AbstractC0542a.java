package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.view.menu.InterfaceC0550i;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.view.menu.a */
/* loaded from: classes3.dex */
public abstract class AbstractC0542a implements InterfaceC0549h {

    /* renamed from: a */
    public Context f1676a;

    /* renamed from: b */
    public Context f1677b;

    /* renamed from: c */
    public C0545d f1678c;

    /* renamed from: d */
    public LayoutInflater f1679d;

    /* renamed from: e */
    public LayoutInflater f1680e;

    /* renamed from: f */
    public InterfaceC0549h.a f1681f;

    /* renamed from: g */
    public int f1682g;

    /* renamed from: h */
    public int f1683h;

    /* renamed from: i */
    public InterfaceC0550i f1684i;

    /* renamed from: j */
    public int f1685j;

    public AbstractC0542a(Context context, int i11, int i12) {
        this.f1676a = context;
        this.f1679d = LayoutInflater.from(context);
        this.f1682g = i11;
        this.f1683h = i12;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: a */
    public void mo1647a(C0545d c0545d, boolean z11) {
        InterfaceC0549h.a aVar = this.f1681f;
        if (aVar != null) {
            aVar.mo1477a(c0545d, z11);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: c */
    public boolean mo1676c(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    /* renamed from: d */
    public void m1677d(View view, int i11) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f1684i).addView(view, i11);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: e */
    public void mo1650e(InterfaceC0549h.a aVar) {
        this.f1681f = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.d] */
    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: g */
    public boolean mo1652g(SubMenuC0552k subMenuC0552k) {
        InterfaceC0549h.a aVar = this.f1681f;
        SubMenuC0552k subMenuC0552k2 = subMenuC0552k;
        if (aVar == null) {
            return false;
        }
        if (subMenuC0552k == null) {
            subMenuC0552k2 = this.f1678c;
        }
        return aVar.mo1478b(subMenuC0552k2);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    public int getId() {
        return this.f1685j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: i */
    public void mo1654i(boolean z11) {
        ViewGroup viewGroup = (ViewGroup) this.f1684i;
        if (viewGroup == null) {
            return;
        }
        C0545d c0545d = this.f1678c;
        int i11 = 0;
        if (c0545d != null) {
            c0545d.m1752t();
            ArrayList arrayListM1705G = this.f1678c.m1705G();
            int size = arrayListM1705G.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                C0547f c0547f = (C0547f) arrayListM1705G.get(i13);
                if (mo1687t(i12, c0547f)) {
                    View childAt = viewGroup.getChildAt(i12);
                    C0547f itemData = childAt instanceof InterfaceC0550i.a ? ((InterfaceC0550i.a) childAt).getItemData() : null;
                    View viewMo1684q = mo1684q(c0547f, childAt, viewGroup);
                    if (c0547f != itemData) {
                        viewMo1684q.setPressed(false);
                        viewMo1684q.jumpDrawablesToCurrentState();
                    }
                    if (viewMo1684q != childAt) {
                        m1677d(viewMo1684q, i12);
                    }
                    i12++;
                }
            }
            i11 = i12;
        }
        while (i11 < viewGroup.getChildCount()) {
            if (!mo1682o(viewGroup, i11)) {
                i11++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: k */
    public boolean mo1678k(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: l */
    public void mo1679l(Context context, C0545d c0545d) {
        this.f1677b = context;
        this.f1680e = LayoutInflater.from(context);
        this.f1678c = c0545d;
    }

    /* renamed from: m */
    public abstract void mo1680m(C0547f c0547f, InterfaceC0550i.a aVar);

    /* renamed from: n */
    public InterfaceC0550i.a m1681n(ViewGroup viewGroup) {
        return (InterfaceC0550i.a) this.f1679d.inflate(this.f1683h, viewGroup, false);
    }

    /* renamed from: o */
    public boolean mo1682o(ViewGroup viewGroup, int i11) {
        viewGroup.removeViewAt(i11);
        return true;
    }

    /* renamed from: p */
    public InterfaceC0549h.a m1683p() {
        return this.f1681f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public View mo1684q(C0547f c0547f, View view, ViewGroup viewGroup) {
        InterfaceC0550i.a aVarM1681n = view instanceof InterfaceC0550i.a ? (InterfaceC0550i.a) view : m1681n(viewGroup);
        mo1680m(c0547f, aVarM1681n);
        return (View) aVarM1681n;
    }

    /* renamed from: r */
    public InterfaceC0550i mo1685r(ViewGroup viewGroup) {
        if (this.f1684i == null) {
            InterfaceC0550i interfaceC0550i = (InterfaceC0550i) this.f1679d.inflate(this.f1682g, viewGroup, false);
            this.f1684i = interfaceC0550i;
            interfaceC0550i.initialize(this.f1678c);
            mo1654i(true);
        }
        return this.f1684i;
    }

    /* renamed from: s */
    public void m1686s(int i11) {
        this.f1685j = i11;
    }

    /* renamed from: t */
    public abstract boolean mo1687t(int i11, C0547f c0547f);
}
