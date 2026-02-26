package p334ji;

import android.support.v4.media.AbstractC0272a;
import ck.AbstractC3706a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: ji.a */
/* loaded from: classes4.dex */
public abstract class AbstractC17521a extends AbstractC3706a {

    /* renamed from: h */
    public final List f50638h = new ArrayList();

    @Override // ck.AbstractC3706a, androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        Iterator it = this.f50638h.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        this.f50638h.clear();
    }
}
