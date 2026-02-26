package p486p6;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p669v6.AbstractC22418k;

/* renamed from: p6.b */
/* loaded from: classes3.dex */
public class C20067b {

    /* renamed from: a */
    public final List f58862a = new ArrayList();

    /* renamed from: a */
    public void m64393a(C20086u c20086u) {
        this.f58862a.add(c20086u);
    }

    /* renamed from: b */
    public void m64394b(Path path) {
        for (int size = this.f58862a.size() - 1; size >= 0; size--) {
            AbstractC22418k.m71521b(path, (C20086u) this.f58862a.get(size));
        }
    }
}
