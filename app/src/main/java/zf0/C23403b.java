package zf0;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import gf0.AbstractC14830d;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.notifications.AbstractC21214o;

/* renamed from: zf0.b */
/* loaded from: classes6.dex */
public final class C23403b extends AbstractC23402a {

    /* renamed from: f */
    public final VerificationApi.InterfaceC21039k f69734f;

    /* renamed from: g */
    public final int f69735g;

    /* renamed from: h */
    public final ArrayList f69736h;

    /* renamed from: zf0.b$a */
    public class a implements VerificationApi.InterfaceC21041m {

        /* renamed from: zf0.b$a$a, reason: collision with other inner class name */
        public class RunnableC23873a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ List f69738a;

            public RunnableC23873a(List list) {
                this.f69738a = list;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C23403b.this.m74075e();
                if (this.f69738a.isEmpty()) {
                    return;
                }
                C23403b.this.f69736h.addAll(this.f69738a);
                C23403b.this.notifyDataSetChanged();
            }
        }

        /* renamed from: zf0.b$a$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C23403b.this.m74076f();
            }
        }

        public a() {
        }

        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21041m
        /* renamed from: a */
        public final void mo67413a(List list) {
            C23403b.this.f69730a.post(new RunnableC23873a(list));
        }

        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21041m
        public final void onError() {
            C23403b.this.f69730a.post(new b());
        }
    }

    /* renamed from: zf0.b$b */
    public class b implements VerificationApi.InterfaceC21039k {

        /* renamed from: zf0.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C23403b c23403b = C23403b.this;
                c23403b.f69736h.clear();
                c23403b.notifyDataSetChanged();
            }
        }

        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21039k
        /* renamed from: a */
        public final void mo67412a(VerificationApi.InterfaceC21040l interfaceC21040l) {
            C23403b.this.f69730a.post(new a());
        }

        public b() {
        }
    }

    public C23403b(Context context, VerificationApi verificationApi, int i11) {
        super(context, verificationApi);
        this.f69734f = new b();
        this.f69736h = new ArrayList();
        this.f69735g = i11;
    }

    @Override // zf0.AbstractC23402a
    /* renamed from: a */
    public final void mo74071a() {
        this.f69732c.mo67384c(this.f69734f);
        this.f69736h.clear();
        notifyDataSetChanged();
        if (this.f69736h.isEmpty()) {
            m74077g();
        }
    }

    @Override // zf0.AbstractC23402a
    /* renamed from: c */
    public final void mo74073c() {
        this.f69732c.mo67396o(this.f69734f);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        if (this.f69736h.isEmpty()) {
            m74077g();
        }
        return this.f69736h.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i11) {
        return this.f69736h.get(i11);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i11) {
        return ((VerificationApi.InterfaceC21040l) this.f69736h.get(i11)).getId();
    }

    @Override // android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        VerificationApi.InterfaceC21040l interfaceC21040l = (VerificationApi.InterfaceC21040l) this.f69736h.get(i11);
        if (view == null) {
            view = LayoutInflater.from(this.f69731b).inflate(this.f69735g, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(AbstractC14830d.f43819g);
        TextView textView2 = (TextView) view.findViewById(AbstractC14830d.f43816d);
        TextView textView3 = (TextView) view.findViewById(AbstractC14830d.f43817e);
        ((ImageView) view.findViewById(AbstractC14830d.f43815c)).setColorFilter(AbstractC21214o.m68222a(interfaceC21040l.getFrom()));
        textView.setText(interfaceC21040l.getFrom());
        if (!TextUtils.isEmpty(interfaceC21040l.mo15972g())) {
            textView2.setText(interfaceC21040l.mo15972g());
            textView3.setText(m74074d().format(new Date(interfaceC21040l.mo15973h())));
        }
        if (interfaceC21040l.mo15971f()) {
            textView.setTypeface(null, 1);
            textView2.setTypeface(null, 1);
            return view;
        }
        textView.setTypeface(null, 0);
        textView2.setTypeface(null, 0);
        return view;
    }

    @Override // zf0.AbstractC23402a
    /* renamed from: h */
    public final void mo74078h() {
        this.f69732c.mo67392k(new a());
    }
}
