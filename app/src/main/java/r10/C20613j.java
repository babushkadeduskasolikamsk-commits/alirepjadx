package r10;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.AbstractC10840a;
import com.google.android.material.carousel.C10841b;
import p695w2.AbstractC22626a;

/* renamed from: r10.j */
/* loaded from: classes5.dex */
public final class C20613j extends AbstractC20609f {

    /* renamed from: b */
    public static final int[] f60715b = {1};

    /* renamed from: c */
    public static final int[] f60716c = {1, 0};

    /* renamed from: a */
    public int f60717a = 0;

    @Override // r10.AbstractC20609f
    /* renamed from: d */
    public C10841b mo65927d(InterfaceC20605b interfaceC20605b, View view) {
        float fMo38373b = interfaceC20605b.mo38373b();
        if (interfaceC20605b.mo38380h()) {
            fMo38373b = interfaceC20605b.mo38371a();
        }
        float f11 = fMo38373b;
        RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
        float f12 = ((ViewGroup.MarginLayoutParams) c2571m).topMargin + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (interfaceC20605b.mo38380h()) {
            f12 = ((ViewGroup.MarginLayoutParams) c2571m).leftMargin + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f13 = f12;
        float fM38407h = AbstractC10840a.m38407h(view.getContext()) + f13;
        float fM38406g = AbstractC10840a.m38406g(view.getContext()) + f13;
        float fMin = Math.min(measuredHeight + f13, f11);
        float fM72047b = AbstractC22626a.m72047b((measuredHeight / 3.0f) + f13, AbstractC10840a.m38407h(view.getContext()) + f13, AbstractC10840a.m38406g(view.getContext()) + f13);
        float f14 = (fMin + fM72047b) / 2.0f;
        int[] iArrM65924a = f60715b;
        if (f11 < 2.0f * fM38407h) {
            iArrM65924a = new int[]{0};
        }
        int[] iArrM65924a2 = f60716c;
        if (interfaceC20605b.mo38377f() == 1) {
            iArrM65924a = AbstractC20609f.m65924a(iArrM65924a);
            iArrM65924a2 = AbstractC20609f.m65924a(iArrM65924a2);
        }
        int[] iArr = iArrM65924a2;
        int[] iArr2 = iArrM65924a;
        int iMax = (int) Math.max(1.0d, Math.floor(((f11 - (AbstractC10840a.m38408i(iArr) * f14)) - (AbstractC10840a.m38408i(iArr2) * fM38406g)) / fMin));
        int iCeil = (int) Math.ceil(f11 / fMin);
        int i11 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr3[i12] = iCeil - i12;
        }
        C20604a c20604aM65902c = C20604a.m65902c(f11, fM72047b, fM38407h, fM38406g, iArr2, f14, iArr, fMin, iArr3);
        this.f60717a = c20604aM65902c.m65906e();
        if (m65929f(c20604aM65902c, interfaceC20605b.getItemCount())) {
            c20604aM65902c = C20604a.m65902c(f11, fM72047b, fM38407h, fM38406g, new int[]{c20604aM65902c.f60703c}, f14, new int[]{c20604aM65902c.f60704d}, fMin, new int[]{c20604aM65902c.f60707g});
        }
        return AbstractC10840a.m38403d(view.getContext(), f13, f11, c20604aM65902c, interfaceC20605b.mo38377f());
    }

    @Override // r10.AbstractC20609f
    /* renamed from: e */
    public boolean mo65928e(InterfaceC20605b interfaceC20605b, int i11) {
        if (i11 >= this.f60717a || interfaceC20605b.getItemCount() < this.f60717a) {
            return i11 >= this.f60717a && interfaceC20605b.getItemCount() < this.f60717a;
        }
        return true;
    }

    /* renamed from: f */
    public boolean m65929f(C20604a c20604a, int i11) {
        int iM65906e = c20604a.m65906e() - i11;
        boolean z11 = iM65906e > 0 && (c20604a.f60703c > 0 || c20604a.f60704d > 1);
        while (iM65906e > 0) {
            int i12 = c20604a.f60703c;
            if (i12 > 0) {
                c20604a.f60703c = i12 - 1;
            } else {
                int i13 = c20604a.f60704d;
                if (i13 > 1) {
                    c20604a.f60704d = i13 - 1;
                }
            }
            iM65906e--;
        }
        return z11;
    }
}
