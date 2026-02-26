package fg0;

import java.util.HashMap;
import java.util.Timer;
import java.util.UUID;
import ug0.HandlerC22240a;

/* renamed from: fg0.c */
/* loaded from: classes6.dex */
public final class C14491c implements InterfaceC14489a {

    /* renamed from: b */
    public static C14491c f42849b;

    /* renamed from: a */
    public final HashMap f42850a = new HashMap();

    @Override // fg0.InterfaceC14489a
    /* renamed from: a */
    public final boolean mo50991a(String str) {
        Timer timer = (Timer) this.f42850a.get(str);
        if (timer == null) {
            return false;
        }
        timer.cancel();
        this.f42850a.remove(str);
        return true;
    }

    @Override // fg0.InterfaceC14489a
    /* renamed from: b */
    public final boolean mo50993b(String str) {
        return this.f42850a.containsKey(str);
    }

    @Override // fg0.InterfaceC14489a
    /* renamed from: b */
    public final String mo50992b(String str, HandlerC22240a handlerC22240a, long j11, Runnable runnable) {
        if (this.f42850a.containsKey(str)) {
            mo50991a(str);
        }
        Timer timer = new Timer(str, false);
        timer.schedule(new C14490b(this, str, handlerC22240a, runnable), j11);
        this.f42850a.put(str, timer);
        return str;
    }

    @Override // fg0.InterfaceC14489a
    /* renamed from: a */
    public final String mo50990a(HandlerC22240a handlerC22240a, long j11, Runnable runnable) {
        UUID uuidRandomUUID;
        do {
            uuidRandomUUID = UUID.randomUUID();
        } while (this.f42850a.containsKey(uuidRandomUUID.toString()));
        return mo50992b(uuidRandomUUID.toString(), handlerC22240a, j11, runnable);
    }
}
