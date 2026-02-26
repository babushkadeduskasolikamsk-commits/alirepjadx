package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p732x4.InterfaceC22905c;

/* loaded from: classes.dex */
public final class WorkerParameters {

    /* renamed from: a */
    public UUID f10549a;

    /* renamed from: b */
    public C2926e f10550b;

    /* renamed from: c */
    public Set f10551c;

    /* renamed from: d */
    public C2921a f10552d;

    /* renamed from: e */
    public int f10553e;

    /* renamed from: f */
    public Executor f10554f;

    /* renamed from: g */
    public InterfaceC22905c f10555g;

    /* renamed from: h */
    public AbstractC3004v f10556h;

    /* renamed from: i */
    public InterfaceC2999q f10557i;

    /* renamed from: j */
    public InterfaceC2928g f10558j;

    /* renamed from: k */
    public int f10559k;

    /* renamed from: androidx.work.WorkerParameters$a */
    public static class C2921a {

        /* renamed from: a */
        public List f10560a;

        /* renamed from: b */
        public List f10561b;

        /* renamed from: c */
        public Network f10562c;

        public C2921a() {
            List list = Collections.EMPTY_LIST;
            this.f10560a = list;
            this.f10561b = list;
        }
    }

    public WorkerParameters(UUID uuid, C2926e c2926e, Collection collection, C2921a c2921a, int i11, int i12, Executor executor, InterfaceC22905c interfaceC22905c, AbstractC3004v abstractC3004v, InterfaceC2999q interfaceC2999q, InterfaceC2928g interfaceC2928g) {
        this.f10549a = uuid;
        this.f10550b = c2926e;
        this.f10551c = new HashSet(collection);
        this.f10552d = c2921a;
        this.f10553e = i11;
        this.f10559k = i12;
        this.f10554f = executor;
        this.f10555g = interfaceC22905c;
        this.f10556h = abstractC3004v;
        this.f10557i = interfaceC2999q;
        this.f10558j = interfaceC2928g;
    }

    /* renamed from: a */
    public Executor m13725a() {
        return this.f10554f;
    }

    /* renamed from: b */
    public InterfaceC2928g m13726b() {
        return this.f10558j;
    }

    /* renamed from: c */
    public UUID m13727c() {
        return this.f10549a;
    }

    /* renamed from: d */
    public C2926e m13728d() {
        return this.f10550b;
    }

    /* renamed from: e */
    public Network m13729e() {
        return this.f10552d.f10562c;
    }

    /* renamed from: f */
    public InterfaceC2999q m13730f() {
        return this.f10557i;
    }

    /* renamed from: g */
    public int m13731g() {
        return this.f10553e;
    }

    /* renamed from: h */
    public Set m13732h() {
        return this.f10551c;
    }

    /* renamed from: i */
    public InterfaceC22905c m13733i() {
        return this.f10555g;
    }

    /* renamed from: j */
    public List m13734j() {
        return this.f10552d.f10560a;
    }

    /* renamed from: k */
    public List m13735k() {
        return this.f10552d.f10561b;
    }

    /* renamed from: l */
    public AbstractC3004v m13736l() {
        return this.f10556h;
    }
}
