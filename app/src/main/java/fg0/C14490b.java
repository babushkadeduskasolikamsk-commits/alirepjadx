package fg0;

import java.util.TimerTask;
import ug0.HandlerC22240a;

/* renamed from: fg0.b */
/* loaded from: classes6.dex */
public final class C14490b extends TimerTask {

    /* renamed from: a */
    public final /* synthetic */ C14491c f42845a;

    /* renamed from: b */
    public final /* synthetic */ String f42846b;

    /* renamed from: c */
    public final /* synthetic */ HandlerC22240a f42847c;

    /* renamed from: d */
    public final /* synthetic */ Runnable f42848d;

    public C14490b(C14491c c14491c, String str, HandlerC22240a handlerC22240a, Runnable runnable) {
        this.f42845a = c14491c;
        this.f42846b = str;
        this.f42847c = handlerC22240a;
        this.f42848d = runnable;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f42845a.f42850a.remove(this.f42846b);
        HandlerC22240a handlerC22240a = this.f42847c;
        if (handlerC22240a != null) {
            handlerC22240a.post(this.f42848d);
        } else {
            this.f42848d.run();
        }
    }
}
