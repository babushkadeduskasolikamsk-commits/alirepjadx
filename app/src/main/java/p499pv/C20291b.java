package p499pv;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* renamed from: pv.b */
/* loaded from: classes.dex */
public final class C20291b {

    /* renamed from: a */
    public final List f59726a = new ArrayList();

    /* renamed from: a */
    public synchronized void m64953a(ImageHeaderParser imageHeaderParser) {
        this.f59726a.add(imageHeaderParser);
    }

    /* renamed from: b */
    public synchronized List m64954b() {
        return this.f59726a;
    }
}
