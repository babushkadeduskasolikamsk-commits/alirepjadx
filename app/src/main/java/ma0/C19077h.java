package ma0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlinx.coroutines.AbstractC18456p0;

/* renamed from: ma0.h */
/* loaded from: classes3.dex */
public final class C19077h extends AbstractRunnableC19076g {

    /* renamed from: c */
    public final Runnable f55548c;

    public C19077h(Runnable runnable, long j11, boolean z11) {
        super(j11, z11);
        this.f55548c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f55548c.run();
    }

    public String toString() {
        return "Task[" + AbstractC18456p0.m59194a(this.f55548c) + '@' + AbstractC18456p0.m59195b(this.f55548c) + AVFSCacheConstants.COMMA_SEP + this.f55546a + AVFSCacheConstants.COMMA_SEP + AbstractC19078i.m61160c(this.f55547b) + ']';
    }
}
