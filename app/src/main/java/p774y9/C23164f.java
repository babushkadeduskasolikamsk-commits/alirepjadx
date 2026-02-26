package p774y9;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.List;

/* renamed from: y9.f */
/* loaded from: classes4.dex */
public class C23164f extends AbstractC23159a {

    /* renamed from: n */
    public InterfaceC23160b f68737n;

    /* renamed from: o */
    public InterfaceC23160b f68738o;

    /* renamed from: p */
    public boolean f68739p;

    public C23164f(Paint paint, Paint paint2) {
        super(paint, paint2);
        this.f68739p = false;
    }

    @Override // p774y9.InterfaceC23160b
    /* renamed from: b */
    public void mo73415b(View view, Canvas canvas, List list) {
        if (list.size() == 5) {
            this.f68739p = true;
            this.f68738o.mo73415b(view, canvas, list);
        } else if (list.size() == 3) {
            if (this.f68739p) {
                view.requestLayout();
                this.f68739p = false;
            }
            this.f68737n.mo73415b(view, canvas, list);
            view.invalidate();
        }
    }

    @Override // p774y9.InterfaceC23160b
    /* renamed from: c */
    public int mo73416c(List list) {
        if (list.size() == 5) {
            return this.f68738o.mo73416c(list);
        }
        if (list.size() == 3) {
            return this.f68737n.mo73416c(list);
        }
        return 0;
    }

    @Override // p774y9.AbstractC23159a, p774y9.InterfaceC23160b
    /* renamed from: d */
    public int mo73401d(List list) {
        return list.size() == 5 ? this.f68738o.mo73401d(list) : list.size() == 3 ? this.f68737n.mo73401d(list) : this.f68737n.mo73401d(list);
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: i */
    public void mo73406i() {
        if (this.f68713k > 0) {
            this.f68738o = C23161c.m73417a(this.f68705c, this.f68704b).m73426j(1).m73424h(this.f68703a).m73421e(this.f68712j).m73422f(this.f68713k).m73420d(this.f68711i).m73419c(this.f68710h).m73423g(this.f68709g).m73418b();
        } else {
            this.f68738o = C23161c.m73417a(this.f68705c, this.f68704b).m73426j(1).m73424h(this.f68703a).m73421e(this.f68712j).m73420d(this.f68711i).m73419c(this.f68710h).m73423g(this.f68709g).m73418b();
        }
        this.f68737n = C23161c.m73417a(this.f68705c, this.f68704b).m73426j(0).m73424h(this.f68703a).m73419c(this.f68710h).m73423g(this.f68709g).m73418b();
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: j */
    public void mo73407j(Context context, long j11, List list) {
        if (j11 >= 86400000) {
            this.f68738o.mo73400a(context, j11, list);
        } else {
            this.f68737n.mo73400a(context, j11, list);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: k */
    public void mo73408k(int i11) {
        super.mo73408k(i11);
        InterfaceC23160b interfaceC23160b = this.f68737n;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73408k(i11);
        }
        InterfaceC23160b interfaceC23160b2 = this.f68738o;
        if (interfaceC23160b2 instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b2).mo73408k(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: l */
    public void mo73409l(int i11) {
        super.mo73409l(i11);
        InterfaceC23160b interfaceC23160b = this.f68738o;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73409l(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: m */
    public void mo73410m(int i11) {
        super.mo73410m(i11);
        InterfaceC23160b interfaceC23160b = this.f68738o;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73410m(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: n */
    public void mo73411n(int i11) {
        super.mo73411n(i11);
        InterfaceC23160b interfaceC23160b = this.f68738o;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73411n(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: o */
    public void mo73412o(int i11) {
        super.mo73412o(i11);
        InterfaceC23160b interfaceC23160b = this.f68737n;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73412o(i11);
        }
        InterfaceC23160b interfaceC23160b2 = this.f68738o;
        if (interfaceC23160b2 instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b2).mo73412o(i11);
        }
    }

    @Override // p774y9.AbstractC23159a
    /* renamed from: p */
    public void mo73413p(boolean z11) {
        super.mo73413p(z11);
        InterfaceC23160b interfaceC23160b = this.f68737n;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73413p(z11);
        }
        InterfaceC23160b interfaceC23160b2 = this.f68738o;
        if (interfaceC23160b2 instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b2).mo73413p(z11);
        }
    }
}
