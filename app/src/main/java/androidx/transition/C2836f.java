package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;
import p239g4.AbstractC14720d;
import p239g4.AbstractC14725i;
import p239g4.C14727k;
import p239g4.C14728l;

/* renamed from: androidx.transition.f */
/* loaded from: classes.dex */
public class C2836f extends Transition {

    /* renamed from: L */
    public int f10267L;

    /* renamed from: J */
    public ArrayList f10265J = new ArrayList();

    /* renamed from: K */
    public boolean f10266K = true;

    /* renamed from: M */
    public boolean f10268M = false;

    /* renamed from: N */
    public int f10269N = 0;

    /* renamed from: androidx.transition.f$a */
    /* loaded from: classes3.dex */
    public class a extends AbstractC2834d {

        /* renamed from: a */
        public final /* synthetic */ Transition f10270a;

        public a(Transition transition) {
            this.f10270a = transition;
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) {
            this.f10270a.mo13296X();
            transition.mo13292T(this);
        }
    }

    /* renamed from: androidx.transition.f$b */
    /* loaded from: classes3.dex */
    public static class b extends AbstractC2834d {

        /* renamed from: a */
        public C2836f f10272a;

        public b(C2836f c2836f) {
            this.f10272a = c2836f;
        }

        @Override // androidx.transition.AbstractC2834d, androidx.transition.Transition.InterfaceC2827f
        /* renamed from: b */
        public void mo13327b(Transition transition) {
            C2836f c2836f = this.f10272a;
            if (c2836f.f10268M) {
                return;
            }
            c2836f.m13307f0();
            this.f10272a.f10268M = true;
        }

        @Override // androidx.transition.Transition.InterfaceC2827f
        /* renamed from: d */
        public void mo13329d(Transition transition) {
            C2836f c2836f = this.f10272a;
            int i11 = c2836f.f10267L - 1;
            c2836f.f10267L = i11;
            if (i11 == 0) {
                c2836f.f10268M = false;
                c2836f.m13318s();
            }
            transition.mo13292T(this);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: R */
    public void mo13290R(View view) {
        super.mo13290R(view);
        int size = this.f10265J.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Transition) this.f10265J.get(i11)).mo13290R(view);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: V */
    public void mo13294V(View view) {
        super.mo13294V(view);
        int size = this.f10265J.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Transition) this.f10265J.get(i11)).mo13294V(view);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: X */
    public void mo13296X() {
        if (this.f10265J.isEmpty()) {
            m13307f0();
            m13318s();
            return;
        }
        m13379t0();
        if (this.f10266K) {
            Iterator it = this.f10265J.iterator();
            while (it.hasNext()) {
                ((Transition) it.next()).mo13296X();
            }
            return;
        }
        for (int i11 = 1; i11 < this.f10265J.size(); i11++) {
            ((Transition) this.f10265J.get(i11 - 1)).mo13299a(new a((Transition) this.f10265J.get(i11)));
        }
        Transition transition = (Transition) this.f10265J.get(0);
        if (transition != null) {
            transition.mo13296X();
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: Z */
    public void mo13298Z(Transition.AbstractC2826e abstractC2826e) {
        super.mo13298Z(abstractC2826e);
        this.f10269N |= 8;
        int size = this.f10265J.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Transition) this.f10265J.get(i11)).mo13298Z(abstractC2826e);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: b0 */
    public void mo13301b0(AbstractC14720d abstractC14720d) {
        super.mo13301b0(abstractC14720d);
        this.f10269N |= 4;
        if (this.f10265J != null) {
            for (int i11 = 0; i11 < this.f10265J.size(); i11++) {
                ((Transition) this.f10265J.get(i11)).mo13301b0(abstractC14720d);
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: c0 */
    public void mo13303c0(AbstractC14725i abstractC14725i) {
        super.mo13303c0(abstractC14725i);
        this.f10269N |= 2;
        int size = this.f10265J.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Transition) this.f10265J.get(i11)).mo13303c0(abstractC14725i);
        }
    }

    @Override // androidx.transition.Transition
    public void cancel() {
        super.cancel();
        int size = this.f10265J.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Transition) this.f10265J.get(i11)).cancel();
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: g0 */
    public String mo13308g0(String str) {
        String strMo13308g0 = super.mo13308g0(str);
        for (int i11 = 0; i11 < this.f10265J.size(); i11++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strMo13308g0);
            sb2.append("\n");
            sb2.append(((Transition) this.f10265J.get(i11)).mo13308g0(str + "  "));
            strMo13308g0 = sb2.toString();
        }
        return strMo13308g0;
    }

    @Override // androidx.transition.Transition
    /* renamed from: h */
    public void mo13309h(C14727k c14727k) {
        if (m13284K(c14727k.f43593b)) {
            Iterator it = this.f10265J.iterator();
            while (it.hasNext()) {
                Transition transition = (Transition) it.next();
                if (transition.m13284K(c14727k.f43593b)) {
                    transition.mo13309h(c14727k);
                    c14727k.f43594c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public C2836f mo13299a(Transition.InterfaceC2827f interfaceC2827f) {
        return (C2836f) super.mo13299a(interfaceC2827f);
    }

    @Override // androidx.transition.Transition
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public C2836f mo13302c(View view) {
        for (int i11 = 0; i11 < this.f10265J.size(); i11++) {
            ((Transition) this.f10265J.get(i11)).mo13302c(view);
        }
        return (C2836f) super.mo13302c(view);
    }

    /* renamed from: j0 */
    public C2836f m13369j0(Transition transition) {
        m13370k0(transition);
        long j11 = this.f10149c;
        if (j11 >= 0) {
            transition.mo13297Y(j11);
        }
        if ((this.f10269N & 1) != 0) {
            transition.mo13300a0(m13321w());
        }
        if ((this.f10269N & 2) != 0) {
            m13275A();
            transition.mo13303c0(null);
        }
        if ((this.f10269N & 4) != 0) {
            transition.mo13301b0(m13324z());
        }
        if ((this.f10269N & 8) != 0) {
            transition.mo13298Z(m13320v());
        }
        return this;
    }

    /* renamed from: k0 */
    public final void m13370k0(Transition transition) {
        this.f10265J.add(transition);
        transition.f10164r = this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo13311l(C14727k c14727k) {
        super.mo13311l(c14727k);
        int size = this.f10265J.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Transition) this.f10265J.get(i11)).mo13311l(c14727k);
        }
    }

    /* renamed from: l0 */
    public Transition m13371l0(int i11) {
        if (i11 < 0 || i11 >= this.f10265J.size()) {
            return null;
        }
        return (Transition) this.f10265J.get(i11);
    }

    @Override // androidx.transition.Transition
    /* renamed from: m */
    public void mo13312m(C14727k c14727k) {
        if (m13284K(c14727k.f43593b)) {
            Iterator it = this.f10265J.iterator();
            while (it.hasNext()) {
                Transition transition = (Transition) it.next();
                if (transition.m13284K(c14727k.f43593b)) {
                    transition.mo13312m(c14727k);
                    c14727k.f43594c.add(transition);
                }
            }
        }
    }

    /* renamed from: m0 */
    public int m13372m0() {
        return this.f10265J.size();
    }

    @Override // androidx.transition.Transition
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public C2836f mo13292T(Transition.InterfaceC2827f interfaceC2827f) {
        return (C2836f) super.mo13292T(interfaceC2827f);
    }

    @Override // androidx.transition.Transition
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public C2836f mo13293U(View view) {
        for (int i11 = 0; i11 < this.f10265J.size(); i11++) {
            ((Transition) this.f10265J.get(i11)).mo13293U(view);
        }
        return (C2836f) super.mo13293U(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        C2836f c2836f = (C2836f) super.clone();
        c2836f.f10265J = new ArrayList();
        int size = this.f10265J.size();
        for (int i11 = 0; i11 < size; i11++) {
            c2836f.m13370k0(((Transition) this.f10265J.get(i11)).clone());
        }
        return c2836f;
    }

    @Override // androidx.transition.Transition
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public C2836f mo13297Y(long j11) {
        ArrayList arrayList;
        super.mo13297Y(j11);
        if (this.f10149c >= 0 && (arrayList = this.f10265J) != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((Transition) this.f10265J.get(i11)).mo13297Y(j11);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public C2836f mo13300a0(TimeInterpolator timeInterpolator) {
        this.f10269N |= 1;
        ArrayList arrayList = this.f10265J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((Transition) this.f10265J.get(i11)).mo13300a0(timeInterpolator);
            }
        }
        return (C2836f) super.mo13300a0(timeInterpolator);
    }

    @Override // androidx.transition.Transition
    /* renamed from: r */
    public void mo13317r(ViewGroup viewGroup, C14728l c14728l, C14728l c14728l2, ArrayList arrayList, ArrayList arrayList2) {
        long jM13276C = m13276C();
        int size = this.f10265J.size();
        for (int i11 = 0; i11 < size; i11++) {
            Transition transition = (Transition) this.f10265J.get(i11);
            if (jM13276C > 0 && (this.f10266K || i11 == 0)) {
                long jM13276C2 = transition.m13276C();
                if (jM13276C2 > 0) {
                    transition.mo13305e0(jM13276C2 + jM13276C);
                } else {
                    transition.mo13305e0(jM13276C);
                }
            }
            transition.mo13317r(viewGroup, c14728l, c14728l2, arrayList, arrayList2);
        }
    }

    /* renamed from: r0 */
    public C2836f m13377r0(int i11) {
        if (i11 == 0) {
            this.f10266K = true;
            return this;
        }
        if (i11 == 1) {
            this.f10266K = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i11);
    }

    @Override // androidx.transition.Transition
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public C2836f mo13305e0(long j11) {
        return (C2836f) super.mo13305e0(j11);
    }

    /* renamed from: t0 */
    public final void m13379t0() {
        b bVar = new b(this);
        Iterator it = this.f10265J.iterator();
        while (it.hasNext()) {
            ((Transition) it.next()).mo13299a(bVar);
        }
        this.f10267L = this.f10265J.size();
    }
}
