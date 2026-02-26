package gg0;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import ru.mail.libverify.p588t.InterfaceC21267y;
import xf0.InterfaceC22983a;

/* renamed from: gg0.e */
/* loaded from: classes6.dex */
public final class C14842e {

    /* renamed from: j */
    public static final int f43874j = (int) TimeUnit.DAYS.toMinutes(1);

    /* renamed from: a */
    public final InterfaceC21267y f43875a;

    /* renamed from: b */
    public final String f43876b;

    /* renamed from: c */
    public final ArrayList f43877c;

    /* renamed from: d */
    public final AbstractC14840c f43878d;

    /* renamed from: e */
    public final int f43879e;

    /* renamed from: f */
    public final InterfaceC14844g f43880f;

    /* renamed from: g */
    public final String f43881g;

    /* renamed from: h */
    public final InterfaceC22983a f43882h;

    /* renamed from: i */
    public final ExecutorService f43883i;

    /* renamed from: gg0.e$a */
    public static final class a {

        /* renamed from: a */
        public String f43884a;

        /* renamed from: b */
        public InterfaceC21267y f43885b;

        /* renamed from: c */
        public ArrayList f43886c = new ArrayList(4);

        /* renamed from: d */
        public AbstractC14840c f43887d = new b();

        /* renamed from: e */
        public int f43888e = C14842e.f43874j;

        /* renamed from: f */
        public InterfaceC14844g f43889f;

        /* renamed from: g */
        public String f43890g;

        /* renamed from: h */
        public InterfaceC22983a f43891h;

        /* renamed from: i */
        public ExecutorService f43892i;

        /* renamed from: j */
        public final a m52060j() {
            this.f43884a = "3ecdaee4-89a8-4295-af14-0416aa595298";
            return this;
        }

        /* renamed from: k */
        public final a m52061k(String str) {
            this.f43890g = str;
            return this;
        }

        /* renamed from: l */
        public final a m52062l(ArrayList arrayList) {
            this.f43886c = arrayList;
            return this;
        }

        /* renamed from: m */
        public final a m52063m(ExecutorService executorService) {
            this.f43892i = executorService;
            return this;
        }

        /* renamed from: n */
        public final a m52064n(InterfaceC21267y interfaceC21267y) {
            this.f43885b = interfaceC21267y;
            return this;
        }

        /* renamed from: o */
        public final a m52065o(InterfaceC22983a interfaceC22983a) {
            this.f43891h = interfaceC22983a;
            return this;
        }

        /* renamed from: p */
        public final C14842e m52066p() {
            if (TextUtils.isEmpty(this.f43884a)) {
                throw new IllegalArgumentException("appId is required");
            }
            if (this.f43889f == null) {
                throw new IllegalArgumentException("environment is required");
            }
            if (this.f43891h != null) {
                return new C14842e(this);
            }
            throw new IllegalArgumentException("timeProvider is required");
        }

        /* renamed from: q */
        public final a m52067q() {
            this.f43889f = InterfaceC14844g.f43893a;
            return this;
        }

        /* renamed from: r */
        public final a m52068r() {
            this.f43888e = 1;
            return this;
        }
    }

    /* renamed from: gg0.e$b */
    public static class b extends AbstractC14840c {
        public b() {
        }
    }

    public C14842e(a aVar) {
        this.f43876b = aVar.f43884a;
        this.f43877c = aVar.f43886c;
        this.f43878d = aVar.f43887d;
        this.f43879e = aVar.f43888e;
        this.f43880f = aVar.f43889f;
        this.f43881g = aVar.f43890g;
        this.f43882h = aVar.f43891h;
        this.f43875a = aVar.f43885b;
        this.f43883i = aVar.f43892i;
    }
}
