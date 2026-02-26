package mv;

import com.bumptech.glide.load.engine.InterfaceC8361o;
import p375kv.AbstractC18786e;

/* renamed from: mv.e */
/* loaded from: classes4.dex */
public class C19246e extends AbstractC18786e implements InterfaceC8361o {
    public C19246e(C19244c c19244c) {
        super(c19244c);
    }

    @Override // p375kv.AbstractC18786e, com.bumptech.glide.load.engine.InterfaceC8361o
    /* renamed from: a */
    public void mo31593a() {
        ((C19244c) this.f54418a).getFirstFrame().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: b */
    public Class mo31588b() {
        return C19244c.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public int getSize() {
        return ((C19244c) this.f54418a).getSize();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: l */
    public void mo31592l() {
        ((C19244c) this.f54418a).stop();
        ((C19244c) this.f54418a).m61748d();
    }
}
