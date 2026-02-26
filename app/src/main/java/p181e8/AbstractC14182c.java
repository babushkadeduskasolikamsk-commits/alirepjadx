package p181e8;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.bumptech.glide.request.C8450i;
import com.bumptech.glide.request.InterfaceC8445d;
import p533qv.AbstractC20531f;
import p735x7.C22922b;
import p735x7.InterfaceC22929i;
import p771y6.AbstractC23146c;

/* renamed from: e8.c */
/* loaded from: classes4.dex */
public abstract class AbstractC14182c extends AbstractC20531f {

    /* renamed from: i */
    public final C22922b f41922i;

    /* renamed from: j */
    public InterfaceC22929i f41923j;

    /* renamed from: k */
    public boolean f41924k;

    /* renamed from: l */
    public boolean f41925l;

    public AbstractC14182c(ImageView imageView, InterfaceC22929i interfaceC22929i, C22922b c22922b, boolean z11) {
        super(imageView);
        this.f41924k = false;
        this.f41925l = false;
        m50158t(interfaceC22929i);
        this.f41922i = c22922b;
        this.f41925l = z11;
    }

    @Override // p533qv.AbstractC20531f, p533qv.AbstractC20535j, p533qv.AbstractC20526a, p533qv.InterfaceC20534i
    /* renamed from: e */
    public void mo28296e(Drawable drawable) {
        super.mo28296e(drawable);
    }

    @Override // p533qv.AbstractC20526a, com.bumptech.glide.manager.InterfaceC8434k
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // p533qv.AbstractC20531f, com.bumptech.glide.manager.InterfaceC8434k
    public void onStart() {
        super.onStart();
        if (this.f41924k && this.f41925l) {
            RequestParams requestParams = (RequestParams) ((ImageView) getView()).getTag(AbstractC23146c.f68641c);
            if (requestParams != null) {
                this.f41922i.mo49509c((ImageView) getView(), requestParams);
            }
            this.f41924k = false;
        }
    }

    @Override // p533qv.AbstractC20531f, com.bumptech.glide.manager.InterfaceC8434k
    public void onStop() {
        InterfaceC8445d interfaceC8445dMo31909a;
        super.onStop();
        if (this.f41924k || !this.f41925l || (interfaceC8445dMo31909a = mo31909a()) == null || !interfaceC8445dMo31909a.isComplete()) {
            return;
        }
        interfaceC8445dMo31909a.clear();
        if (interfaceC8445dMo31909a instanceof C8450i) {
            mo28296e(null);
        }
        this.f41924k = true;
    }

    /* renamed from: s */
    public InterfaceC22929i m50157s() {
        return this.f41923j;
    }

    /* renamed from: t */
    public void m50158t(InterfaceC22929i interfaceC22929i) {
        this.f41923j = interfaceC22929i;
    }
}
