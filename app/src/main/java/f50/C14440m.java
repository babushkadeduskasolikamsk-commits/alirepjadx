package f50;

import android.content.Context;
import com.google.firebase.C12096f;
import com.google.firebase.remoteconfig.InterfaceC12241c;
import com.google.firebase.remoteconfig.InterfaceC12242d;
import com.google.firebase.remoteconfig.internal.C12250c;
import com.google.firebase.remoteconfig.internal.C12251d;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import l40.InterfaceC18858g;

/* renamed from: f50.m */
/* loaded from: classes.dex */
public class C14440m {

    /* renamed from: a */
    public final Set f42728a;

    /* renamed from: b */
    public final C12250c f42729b;

    /* renamed from: c */
    public final ConfigFetchHandler f42730c;

    /* renamed from: d */
    public final C12096f f42731d;

    /* renamed from: e */
    public final InterfaceC18858g f42732e;

    /* renamed from: f */
    public final C14432e f42733f;

    /* renamed from: g */
    public final Context f42734g;

    /* renamed from: h */
    public final String f42735h;

    /* renamed from: i */
    public final C12251d f42736i;

    /* renamed from: j */
    public final ScheduledExecutorService f42737j;

    /* renamed from: f50.m$a */
    public class a implements InterfaceC12242d {

        /* renamed from: a */
        public final InterfaceC12241c f42738a;

        public a(InterfaceC12241c interfaceC12241c) {
            this.f42738a = interfaceC12241c;
        }

        @Override // com.google.firebase.remoteconfig.InterfaceC12242d
        public void remove() {
            C14440m.this.m50856d(this.f42738a);
        }
    }

    public C14440m(C12096f c12096f, InterfaceC18858g interfaceC18858g, ConfigFetchHandler configFetchHandler, C14432e c14432e, Context context, String str, C12251d c12251d, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f42728a = linkedHashSet;
        this.f42729b = new C12250c(c12096f, interfaceC18858g, configFetchHandler, c14432e, context, str, linkedHashSet, c12251d, scheduledExecutorService);
        this.f42731d = c12096f;
        this.f42730c = configFetchHandler;
        this.f42732e = interfaceC18858g;
        this.f42733f = c14432e;
        this.f42734g = context;
        this.f42735h = str;
        this.f42736i = c12251d;
        this.f42737j = scheduledExecutorService;
    }

    /* renamed from: b */
    public synchronized InterfaceC12242d m50854b(InterfaceC12241c interfaceC12241c) {
        this.f42728a.add(interfaceC12241c);
        m50855c();
        return new a(interfaceC12241c);
    }

    /* renamed from: c */
    public final synchronized void m50855c() {
        if (!this.f42728a.isEmpty()) {
            this.f42729b.m44223C();
        }
    }

    /* renamed from: d */
    public final synchronized void m50856d(InterfaceC12241c interfaceC12241c) {
        this.f42728a.remove(interfaceC12241c);
    }

    /* renamed from: e */
    public synchronized void m50857e(boolean z11) {
        this.f42729b.m44245z(z11);
        if (!z11) {
            m50855c();
        }
    }
}
