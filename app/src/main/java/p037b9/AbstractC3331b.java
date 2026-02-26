package p037b9;

import com.alibaba.analytics.core.p060db.annotation.Column;
import com.alibaba.analytics.core.p060db.annotation.Ingore;
import p773y8.C23156d;

/* renamed from: b9.b */
/* loaded from: classes4.dex */
public abstract class AbstractC3331b {

    @Ingore
    private static boolean hasCheckdb = false;

    @Column("_id")
    public long _id = -1;

    public void delete() {
        C23156d.m73331o().m73375l().m15067f(this);
    }

    public void store() {
        C23156d.m73331o().m73375l().m15077p(this);
    }
}
