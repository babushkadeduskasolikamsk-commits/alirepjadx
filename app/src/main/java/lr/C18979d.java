package lr;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.app.AbstractC8160a;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p789yp.InterfaceC23252a;
import p789yp.InterfaceC23253b;

/* renamed from: lr.d */
/* loaded from: classes.dex */
public class C18979d implements InterfaceC23253b {

    /* renamed from: j */
    public static C18979d f55317j = new C18979d();

    /* renamed from: a */
    public volatile int f55318a = Integer.MIN_VALUE;

    /* renamed from: b */
    public volatile int f55319b = Integer.MIN_VALUE;

    /* renamed from: c */
    public volatile long f55320c = System.currentTimeMillis();

    /* renamed from: d */
    public volatile boolean f55321d = false;

    /* renamed from: e */
    public volatile boolean f55322e = false;

    /* renamed from: f */
    public volatile boolean f55323f = false;

    /* renamed from: g */
    public List f55324g = new CopyOnWriteArrayList();

    /* renamed from: h */
    public Handler f55325h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    public volatile boolean f55326i;

    /* renamed from: lr.d$a */
    public interface a {
        /* renamed from: a */
        void mo29229a(boolean z11);

        /* renamed from: b */
        void mo29230b();

        /* renamed from: c */
        void mo29231c();
    }

    /* renamed from: f */
    public static C18979d m60878f() {
        return f55317j;
    }

    /* renamed from: d */
    public boolean m60879d(int i11) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(AbstractC8160a.m30717b()).edit();
        if (i11 >= 0) {
            this.f55319b = i11;
            this.f55320c = System.currentTimeMillis();
        } else {
            this.f55319b = Integer.MIN_VALUE;
            this.f55320c = System.currentTimeMillis();
        }
        editorEdit.putInt("ae_u_p_s", this.f55319b);
        editorEdit.putLong("ae_u_p_s_stamp", this.f55320c);
        boolean zCommit = editorEdit.commit();
        m60885k();
        this.f55323f = true;
        return zCommit;
    }

    /* renamed from: e */
    public int m60880e() {
        return this.f55319b;
    }

    /* renamed from: g */
    public void m60881g() {
        AbstractC20523e.m65574b().m65568c(new AbstractC20524f.a() { // from class: lr.b
            @Override // p532qu.AbstractC20524f.a
            /* renamed from: a */
            public final Object mo552a(AbstractC20524f.b bVar) {
                return this.f55314a.m60883i(bVar);
            }
        });
    }

    /* renamed from: h */
    public boolean m60882h() {
        return this.f55318a == 1;
    }

    /* renamed from: i */
    public final /* synthetic */ Object m60883i(AbstractC20524f.b bVar) {
        this.f55326i = false;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(AbstractC8160a.m30717b());
        if (defaultSharedPreferences.contains("ae_u_p_s")) {
            this.f55319b = defaultSharedPreferences.getInt("ae_u_p_s", Integer.MIN_VALUE);
            this.f55320c = defaultSharedPreferences.getLong("ae_u_p_s_stamp", System.currentTimeMillis());
            this.f55326i = true;
        }
        if (defaultSharedPreferences.contains("ae_eu_user")) {
            this.f55318a = defaultSharedPreferences.getInt("ae_eu_user", Integer.MIN_VALUE);
            this.f55326i = true;
        }
        if (!this.f55326i) {
            this.f55326i = defaultSharedPreferences.edit().putLong("canSave", 1L).commit();
            if (!this.f55326i) {
                HashMap map = new HashMap();
                map.put("1", "1");
                TrackUtil.onCommitEvent("Preference_can_not_save", map);
            }
        }
        this.f55321d = true;
        if (this.f55318a > 0) {
            m60886l();
            this.f55322e = true;
        }
        if (this.f55319b < 0) {
            return null;
        }
        m60885k();
        this.f55323f = true;
        return null;
    }

    /* renamed from: j */
    public final /* synthetic */ void m60884j(a aVar) {
        if (this.f55318a == 0) {
            aVar.mo29230b();
        } else {
            aVar.mo29229a(m60882h());
        }
    }

    /* renamed from: k */
    public final void m60885k() {
        List list = this.f55324g;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (final a aVar : this.f55324g) {
            this.f55325h.post(new Runnable() { // from class: lr.a
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo29231c();
                }
            });
        }
    }

    /* renamed from: l */
    public final void m60886l() {
        List list = this.f55324g;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (final a aVar : this.f55324g) {
            this.f55325h.post(new Runnable() { // from class: lr.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55315a.m60884j(aVar);
                }
            });
        }
    }

    /* renamed from: m */
    public void m60887m(a aVar) {
        try {
            if (!this.f55324g.contains(aVar)) {
                this.f55324g.add(aVar);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (this.f55322e) {
            aVar.mo29229a(m60882h());
        }
        if (this.f55323f) {
            aVar.mo29231c();
        }
    }

    @Override // p789yp.InterfaceC23253b
    /* renamed from: V */
    public void mo29842V(InterfaceC23252a interfaceC23252a) {
    }
}
