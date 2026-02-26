package g50;

import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.C12249b;
import f50.C14432e;
import i10.InterfaceC15264g;
import i50.AbstractC15321e;
import i50.InterfaceC15322f;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: g50.e */
/* loaded from: classes5.dex */
public class C14756e {

    /* renamed from: a */
    public C14432e f43650a;

    /* renamed from: b */
    public C14752a f43651b;

    /* renamed from: c */
    public Executor f43652c;

    /* renamed from: d */
    public Set f43653d = Collections.newSetFromMap(new ConcurrentHashMap());

    public C14756e(C14432e c14432e, C14752a c14752a, Executor executor) {
        this.f43650a = c14432e;
        this.f43651b = c14752a;
        this.f43652c = executor;
    }

    /* renamed from: a */
    public static /* synthetic */ void m51913a(C14756e c14756e, Task task, final InterfaceC15322f interfaceC15322f, C12249b c12249b) {
        c14756e.getClass();
        try {
            C12249b c12249b2 = (C12249b) task.mo37729m();
            if (c12249b2 != null) {
                final AbstractC15321e abstractC15321eM51911b = c14756e.f43651b.m51911b(c12249b2);
                c14756e.f43652c.execute(new Runnable() { // from class: g50.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC15322f.mo53307a(abstractC15321eM51911b);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException unused) {
        }
    }

    /* renamed from: d */
    public void m51916d(C12249b c12249b) {
        try {
            final AbstractC15321e abstractC15321eM51911b = this.f43651b.m51911b(c12249b);
            for (final InterfaceC15322f interfaceC15322f : this.f43653d) {
                this.f43652c.execute(new Runnable() { // from class: g50.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC15322f.mo53307a(abstractC15321eM51911b);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException unused) {
        }
    }

    /* renamed from: e */
    public void m51917e(final InterfaceC15322f interfaceC15322f) {
        this.f43653d.add(interfaceC15322f);
        final Task taskM50834e = this.f43650a.m50834e();
        taskM50834e.mo37724h(this.f43652c, new InterfaceC15264g() { // from class: g50.c
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                C14756e.m51913a(this.f43645a, taskM50834e, interfaceC15322f, (C12249b) obj);
            }
        });
    }
}
