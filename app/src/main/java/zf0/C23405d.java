package zf0;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import gf0.AbstractC14829c;
import gf0.AbstractC14830d;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import p613t2.AbstractC21672a;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.notifications.AbstractC21214o;
import ru.mail.libverify.notifications.SmsMessagesActivity;

/* renamed from: zf0.d */
/* loaded from: classes6.dex */
public final class C23405d extends AbstractC23402a {

    /* renamed from: f */
    public final VerificationApi.InterfaceC21039k f69743f;

    /* renamed from: g */
    public final long f69744g;

    /* renamed from: h */
    public final int f69745h;

    /* renamed from: i */
    public int f69746i;

    /* renamed from: j */
    public final ArrayList f69747j;

    /* renamed from: zf0.d$a */
    public class a implements VerificationApi.InterfaceC21043o {

        /* renamed from: zf0.d$a$a, reason: collision with other inner class name */
        public class RunnableC23874a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ List f69749a;

            public RunnableC23874a(List list) {
                this.f69749a = list;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C23405d.this.m74075e();
                if (this.f69749a.isEmpty()) {
                    return;
                }
                C23405d.this.f69747j.addAll(this.f69749a);
                C23405d.this.notifyDataSetChanged();
            }
        }

        /* renamed from: zf0.d$a$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C23405d.this.m74076f();
            }
        }

        public a() {
        }

        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21043o
        /* renamed from: a */
        public final void mo67414a(List list) {
            C23405d.this.f69730a.post(new RunnableC23874a(list));
        }

        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21043o
        public final void onError() {
            C23405d.this.f69730a.post(new b());
        }
    }

    /* renamed from: zf0.d$b */
    public class b implements VerificationApi.InterfaceC21039k {

        /* renamed from: zf0.d$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C23405d c23405d = C23405d.this;
                c23405d.f69747j.clear();
                c23405d.notifyDataSetChanged();
            }
        }

        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21039k
        /* renamed from: a */
        public final void mo67412a(VerificationApi.InterfaceC21040l interfaceC21040l) {
            if (interfaceC21040l == null || interfaceC21040l.getId() == C23405d.this.f69744g) {
                C23405d.this.f69730a.post(new a());
            }
        }

        public b() {
        }
    }

    public C23405d(SmsMessagesActivity smsMessagesActivity, VerificationApi verificationApi, long j11, int i11) {
        super(smsMessagesActivity, verificationApi);
        this.f69743f = new b();
        this.f69747j = new ArrayList(50);
        this.f69744g = j11;
        this.f69745h = i11;
    }

    @Override // zf0.AbstractC23402a
    /* renamed from: a */
    public final void mo74071a() {
        this.f69732c.mo67384c(this.f69743f);
        if (this.f69747j.isEmpty()) {
            return;
        }
        this.f69746i = this.f69747j.size();
        this.f69747j.clear();
        notifyDataSetChanged();
    }

    @Override // zf0.AbstractC23402a
    /* renamed from: b */
    public final void mo74072b(int i11) {
        this.f69746i = i11;
    }

    @Override // zf0.AbstractC23402a
    /* renamed from: c */
    public final void mo74073c() {
        this.f69732c.mo67396o(this.f69743f);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        if (this.f69747j.isEmpty()) {
            m74077g();
        }
        return this.f69747j.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i11) {
        if (i11 >= this.f69747j.size() / 2) {
            m74077g();
        }
        return this.f69747j.get(i11);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i11) {
        if (i11 >= this.f69747j.size() / 2) {
            m74077g();
        }
        return ((VerificationApi.InterfaceC21042n) this.f69747j.get(i11)).getId();
    }

    @Override // android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        if (i11 >= this.f69747j.size() / 2) {
            m74077g();
        }
        VerificationApi.InterfaceC21042n interfaceC21042n = (VerificationApi.InterfaceC21042n) this.f69747j.get(i11);
        if (view == null) {
            view = LayoutInflater.from(this.f69731b).inflate(this.f69745h, viewGroup, false);
            ((ImageView) view.findViewById(AbstractC14830d.f43815c)).setColorFilter(AbstractC21214o.m68222a(interfaceC21042n.getFrom()));
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(AbstractC14830d.f43821i);
            Drawable drawableM69447r = AbstractC21672a.m69447r(view.getResources().getDrawable(AbstractC14829c.f43812b));
            AbstractC21672a.m69443n(drawableM69447r, AbstractC21214o.m68222a(interfaceC21042n.getFrom()));
            AbstractC21214o.m68226e(relativeLayout, drawableM69447r);
        }
        TextView textView = (TextView) view.findViewById(AbstractC14830d.f43820h);
        TextView textView2 = (TextView) view.findViewById(AbstractC14830d.f43822j);
        textView.setText(interfaceC21042n.getText());
        textView2.setText(m74074d().format(new Date(interfaceC21042n.getTimestamp())));
        return view;
    }

    @Override // zf0.AbstractC23402a
    /* renamed from: h */
    public final void mo74078h() {
        Long lValueOf;
        int i11;
        VerificationApi verificationApi = this.f69732c;
        Long lValueOf2 = Long.valueOf(this.f69744g);
        if (this.f69747j.isEmpty()) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(((VerificationApi.InterfaceC21042n) this.f69747j.get(r1.size() - 1)).getId());
        }
        Long l11 = lValueOf;
        int i12 = 50;
        if (this.f69747j.isEmpty() && (i11 = this.f69746i) != 0 && i11 > 50) {
            i12 = 50 + i11;
        }
        verificationApi.mo67382a(null, lValueOf2, l11, Integer.valueOf(i12), new a());
    }
}
