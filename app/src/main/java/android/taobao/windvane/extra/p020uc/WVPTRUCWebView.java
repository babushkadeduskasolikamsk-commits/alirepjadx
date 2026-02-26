package android.taobao.windvane.extra.p020uc;

import android.content.Context;
import android.util.AttributeSet;
import p235g0.AbstractC14662c;
import p235g0.AbstractC14669j;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17369b;

/* loaded from: classes3.dex */
public class WVPTRUCWebView extends WVUCWebView {

    /* renamed from: p */
    public int f822p;

    /* renamed from: q */
    public int f823q;

    /* renamed from: r */
    public int f824r;

    /* renamed from: s */
    public boolean f825s;

    /* renamed from: t */
    public boolean f826t;

    public WVPTRUCWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f822p = AbstractC14669j.m51717a();
        this.f823q = 50;
        this.f824r = AbstractC14662c.m51684a(50.0f);
        this.f825s = false;
        this.f826t = false;
    }

    @Override // android.taobao.windvane.extra.p020uc.WVUCWebView
    public void OnScrollChanged(int i11, int i12, int i13, int i14) {
        super.OnScrollChanged(i11, i12, i13, i14);
        if (this.f822p + i12 <= getContentHeight() - this.f824r) {
            this.f826t = false;
            this.f825s = false;
            return;
        }
        if (i12 < i14) {
            this.f826t = true;
        }
        if (!this.f825s) {
            AbstractC14671l.m51722d("scroll", "attach bottom level");
            this.f825s = true;
        } else if (this.f826t && i12 + this.f822p == getContentHeight()) {
            AbstractC14671l.m51722d("scroll", "attach bottom level");
        }
    }

    public void setBottomLevelDP(int i11) {
        this.f823q = i11;
    }

    public void setAttachBottomListener(InterfaceC17369b interfaceC17369b) {
    }
}
