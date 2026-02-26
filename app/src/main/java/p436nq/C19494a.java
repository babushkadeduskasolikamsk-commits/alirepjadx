package p436nq;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.appcompat.widget.Toolbar;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.painter.widget.ThumbnailImageView;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kr.AbstractC18764d;
import la.AbstractC18903a;
import nu.C19512a;
import nu.C19513b;
import p563rq.AbstractC20858c;
import p563rq.AbstractC20859d;
import p563rq.AbstractC20861f;
import p607sp.AbstractC21585b;
import p641u9.AbstractC22057a;
import p754xq.AbstractC23029c;
import rd0.C20766f;
import su.AbstractC21602a;

/* renamed from: nq.a */
/* loaded from: classes4.dex */
public class C19494a extends AbstractC23029c implements C19512a.a, AbstractC21602a.b {

    /* renamed from: N0 */
    public int f57162N0;

    /* renamed from: O0 */
    public int f57163O0;

    /* renamed from: P0 */
    public i f57164P0;

    /* renamed from: Q0 */
    public GridView f57165Q0;

    /* renamed from: S0 */
    public C19512a f57167S0;

    /* renamed from: T0 */
    public InterfaceC19498e f57168T0;

    /* renamed from: U0 */
    public ThumbnailImageView f57169U0;

    /* renamed from: V0 */
    public ThumbnailImageView f57170V0;

    /* renamed from: W0 */
    public ThumbnailImageView f57171W0;

    /* renamed from: X0 */
    public ThumbnailImageView f57172X0;

    /* renamed from: Y0 */
    public ThumbnailImageView f57173Y0;

    /* renamed from: Z0 */
    public Button f57174Z0;

    /* renamed from: a1 */
    public Button f57175a1;

    /* renamed from: b1 */
    public Button f57176b1;

    /* renamed from: c1 */
    public Button f57177c1;

    /* renamed from: d1 */
    public Button f57178d1;

    /* renamed from: e1 */
    public ImageView f57179e1;

    /* renamed from: f1 */
    public ImageView f57180f1;

    /* renamed from: g1 */
    public ImageView f57181g1;

    /* renamed from: h1 */
    public ImageView f57182h1;

    /* renamed from: i1 */
    public ImageView f57183i1;

    /* renamed from: j1 */
    public LinearLayout f57184j1;

    /* renamed from: k1 */
    public LinearLayout f57185k1;

    /* renamed from: r1 */
    public RelativeLayout f57192r1;

    /* renamed from: s1 */
    public Toolbar f57193s1;

    /* renamed from: J0 */
    public int f57158J0 = 3;

    /* renamed from: K0 */
    public int f57159K0 = 4;

    /* renamed from: L0 */
    public int f57160L0 = 3;

    /* renamed from: M0 */
    public int f57161M0 = 6;

    /* renamed from: R0 */
    public ArrayList f57166R0 = new ArrayList();

    /* renamed from: l1 */
    public int f57186l1 = -1;

    /* renamed from: m1 */
    public int f57187m1 = 0;

    /* renamed from: n1 */
    public boolean f57188n1 = false;

    /* renamed from: o1 */
    public boolean f57189o1 = false;

    /* renamed from: p1 */
    public boolean f57190p1 = false;

    /* renamed from: q1 */
    public boolean f57191q1 = false;

    /* renamed from: t1 */
    public boolean f57194t1 = false;

    /* renamed from: u1 */
    public View.OnClickListener f57195u1 = new a();

    /* renamed from: nq.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            if (id2 == AbstractC19500g.f57220D) {
                if (C19494a.this.f57168T0 != null) {
                    C19494a.this.f57168T0.mo29599q0(C19494a.this.f57186l1, C19494a.this.f57166R0);
                    C19494a.this.m62483y5("done");
                    return;
                }
                return;
            }
            if (id2 == AbstractC19500g.f57221E) {
                if (C19494a.this.f57168T0 != null) {
                    C19494a.this.f57168T0.mo29591F0(C19494a.this.f57186l1, C19494a.this.f57166R0, C19494a.this.f57187m1);
                    C19494a.this.m62483y5("switchtotakephoto");
                    return;
                }
                return;
            }
            if (id2 == AbstractC19500g.f57235b) {
                C19494a.this.m62484z5(0);
                return;
            }
            if (id2 == AbstractC19500g.f57236c) {
                C19494a.this.m62484z5(1);
                return;
            }
            if (id2 == AbstractC19500g.f57237d) {
                C19494a.this.m62484z5(2);
            } else if (id2 == AbstractC19500g.f57238e) {
                C19494a.this.m62484z5(3);
            } else if (id2 == AbstractC19500g.f57239f) {
                C19494a.this.m62484z5(4);
            }
        }
    }

    /* renamed from: nq.a$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (C19494a.this.f57168T0 != null) {
                C19494a.this.f57168T0.mo29595P0();
            }
        }
    }

    /* renamed from: nq.a$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C19494a.this.m62475q5();
        }
    }

    /* renamed from: nq.a$e */
    public class e implements AdapterView.OnItemClickListener {
        public e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            C19494a.this.f57194t1 = true;
            ImageView imageView = (ImageView) view.findViewById(AbstractC19500g.f57255v);
            String str = ((C19513b) C19494a.this.f57164P0.getItem(i11)).f57358h;
            if (((C19513b) C19494a.this.f57164P0.getItem(i11)).f57350k) {
                if (C19494a.this.m62479u5(str) < C19494a.this.f57187m1) {
                    return;
                }
                imageView.setSelected(false);
                ((C19513b) C19494a.this.f57164P0.getItem(i11)).f57350k = false;
                if (C19494a.this.f57166R0.contains(str)) {
                    C19494a.this.f57166R0.remove(str);
                }
            } else if (C19494a.this.f57166R0.size() < 5) {
                imageView.setSelected(true);
                ((C19513b) C19494a.this.f57164P0.getItem(i11)).f57350k = true;
                if (C19494a.this.f57188n1) {
                    C19494a.this.f57166R0.clear();
                    C19494a.this.f57166R0.add(str);
                } else if (!C19494a.this.f57166R0.contains(str)) {
                    C19494a.this.f57166R0.add(str);
                }
            } else {
                C19494a c19494a = C19494a.this;
                c19494a.m62470C5(c19494a.m9539N2(AbstractC19502i.f57278k));
            }
            C19494a.this.m62473o5();
        }
    }

    /* renamed from: nq.a$f */
    public class f implements DialogInterface.OnDismissListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            C19494a.this.m62481w5();
        }
    }

    /* renamed from: nq.a$g */
    public class g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f57202a;

        /* renamed from: b */
        public final /* synthetic */ boolean f57203b;

        public g(Context context, boolean z11) {
            this.f57202a = context;
            this.f57203b = z11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractC8182a.m30821D(this.f57202a);
            dialogInterface.dismiss();
            if (this.f57203b) {
                Context context = this.f57202a;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    ((Activity) this.f57202a).overridePendingTransition(0, 0);
                }
            }
        }
    }

    /* renamed from: nq.a$h */
    public class h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f57204a;

        /* renamed from: b */
        public final /* synthetic */ Context f57205b;

        public h(boolean z11, Context context) {
            this.f57204a = z11;
            this.f57205b = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            if (this.f57204a) {
                Context context = this.f57205b;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    ((Activity) this.f57205b).overridePendingTransition(0, 0);
                }
            }
        }
    }

    /* renamed from: nq.a$i */
    public final class i extends AbstractC22057a {

        /* renamed from: nq.a$i$a */
        public class a {

            /* renamed from: a */
            public ThumbnailImageView f57207a;

            /* renamed from: b */
            public ImageView f57208b;

            public a() {
            }
        }

        public i(Context context) {
            super(context);
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            View view2;
            a aVar;
            if (view == null) {
                aVar = new a();
                view2 = (ViewGroup) this.f65543b.inflate(AbstractC19501h.f57262c, (ViewGroup) null);
                aVar.f57207a = (ThumbnailImageView) view2.findViewById(AbstractC19500g.f57229M);
                aVar.f57208b = (ImageView) view2.findViewById(AbstractC19500g.f57255v);
                ViewGroup.LayoutParams layoutParams = aVar.f57207a.getLayoutParams();
                layoutParams.width = C19494a.this.f57163O0 == 0 ? layoutParams.width : C19494a.this.f57163O0;
                layoutParams.height = C19494a.this.f57163O0 == 0 ? layoutParams.height : C19494a.this.f57163O0;
                view2.setTag(aVar);
            } else {
                view2 = view;
                aVar = (a) view.getTag();
            }
            String str = ((C19513b) this.f65542a.get(i11)).f57358h;
            aVar.f57207a.m17335j(str);
            if (C19494a.this.f57166R0 == null || !C19494a.this.f57166R0.contains(str)) {
                aVar.f57208b.setSelected(false);
                return view2;
            }
            aVar.f57208b.setSelected(true);
            return view2;
        }
    }

    /* renamed from: B5 */
    public static void m62455B5(Context context, boolean z11) {
        try {
            new DialogInterfaceC0516c.a(context).m1533s(AbstractC19502i.f57277j).m1523i(AbstractC20861f.f61782t).m1518d(false).m1525k(AbstractC20861f.f61779q, new h(z11, context)).m1530p(AbstractC20861f.f61777o, new g(context, z11)).m1536v();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* renamed from: A5 */
    public void m62469A5(int i11, List list, int i12) {
        this.f57186l1 = i11;
        if (list != null) {
            this.f57166R0.clear();
            this.f57166R0.addAll(list);
            this.f57187m1 = i12;
        }
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: C3 */
    public boolean mo9509C3(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.mo9509C3(menuItem);
        }
        m62475q5();
        return true;
    }

    /* renamed from: C5 */
    public final void m62470C5(String str) {
        AbstractC18903a.m60768e(str, 0);
    }

    /* renamed from: D5 */
    public final void m62471D5(Button button, ImageView imageView, boolean z11, int i11) {
        if (button == null || imageView == null) {
            return;
        }
        if (i11 >= this.f57187m1) {
            button.setBackgroundResource(AbstractC20858c.f61743k);
            button.setVisibility(z11 ? 8 : 0);
            imageView.setVisibility(8);
        } else {
            button.setBackgroundResource(AbstractC20858c.f61744l);
            imageView.setVisibility(z11 ? 8 : 0);
            button.setVisibility(8);
        }
        this.f57164P0.notifyDataSetChanged();
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        super.mo9515E3();
        m62476r5();
    }

    @Override // p754xq.AbstractC23029c, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: L */
    public void mo17657L(int i11, List list) {
        if (i11 == 123 && !AbstractC21602a.m69290j(this, m62478t5())) {
            m62455B5(m9576d2(), true);
        }
    }

    @Override // p754xq.AbstractC23029c
    /* renamed from: S4 */
    public String mo29645S4() {
        return "AlbumProductFragment";
    }

    @Override // nu.C19512a.a
    /* renamed from: Z0 */
    public void mo62472Z0(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.f57164P0.m70316c(false);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C19513b c19513b = (C19513b) it.next();
            ArrayList arrayList2 = this.f57166R0;
            if (arrayList2 != null && arrayList2.contains(c19513b.f57358h)) {
                c19513b.f57350k = true;
            }
            this.f57164P0.m70314a(c19513b);
        }
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "AlbumPage";
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "10821149";
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        if (this.f57188n1) {
            this.f57193s1.setTitle(AbstractC19502i.f57271d);
        } else {
            this.f57193s1.setTitle("       ");
        }
        this.f57168T0 = (InterfaceC19498e) m9576d2();
        m62480v5();
        m62477s5();
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        C20766f.f61365a.m66502f(this);
        m9507B4(true);
        if (AbstractC21585b.c.m69238b() == 0) {
            this.f57160L0 = this.f57158J0;
        } else {
            this.f57160L0 = this.f57159K0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        m9576d2().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        this.f57162N0 = i11;
        this.f57163O0 = (i11 - ((this.f57160L0 + 1) * this.f57161M0)) / this.f57158J0;
        if (m9588h2() != null) {
            this.f57188n1 = m9588h2().getBoolean("isChooseOne", false);
            this.f57189o1 = m9588h2().getBoolean("isFromProfile", false);
            this.f57190p1 = m9588h2().getBoolean("ONLY_SELECT_PHOTO", false);
        }
    }

    /* renamed from: o5 */
    public final void m62473o5() {
        int size = this.f57166R0.size();
        int i11 = 0;
        while (i11 < 5) {
            String str = i11 < size ? (String) this.f57166R0.get(i11) : null;
            if (i11 == 0) {
                m62482x5(this.f57169U0, str, i11);
                m62471D5(this.f57174Z0, this.f57179e1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 1) {
                m62482x5(this.f57170V0, str, i11);
                m62471D5(this.f57175a1, this.f57180f1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 2) {
                m62482x5(this.f57171W0, str, i11);
                m62471D5(this.f57176b1, this.f57181g1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 3) {
                m62482x5(this.f57172X0, str, i11);
                m62471D5(this.f57177c1, this.f57182h1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 4) {
                m62482x5(this.f57173Y0, str, i11);
                m62471D5(this.f57178d1, this.f57183i1, AbstractC18764d.m60389f(str), i11);
            }
            i11++;
        }
    }

    @Override // androidx.fragment.app.Fragment, androidx.core.app.AbstractC1528b.h
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        AbstractC21602a.m69285e(i11, strArr, iArr, this);
    }

    /* renamed from: p5 */
    public void m62474p5() {
        if (!AbstractC21602a.m69284d(m9576d2(), m62478t5())) {
            AbstractC21602a.m69288h(this, m9539N2(AbstractC19502i.f57274g), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, m62478t5());
            return;
        }
        if (!this.f57189o1) {
            m62481w5();
            return;
        }
        if (!this.f57191q1) {
            try {
                new MaterialDialog.C4417d(m9594j2()).m18509f(AbstractC19502i.f57276i).m18519p(AbstractC20861f.f61779q).m18504a(true).m18512i(new f()).m18523t();
            } catch (Exception e11) {
                AbstractC8190i.m30866d(this.f68358w0, e11, new Object[0]);
            }
        }
        this.f57191q1 = true;
    }

    /* renamed from: q5 */
    public void m62475q5() {
        if (this.f57194t1) {
            new DialogInterfaceC0516c.a(m9576d2()).m1523i(AbstractC19502i.f57269b).m1530p(AbstractC19502i.f57270c, new c()).m1525k(AbstractC19502i.f57268a, new b()).m1515a().show();
            return;
        }
        InterfaceC19498e interfaceC19498e = this.f57168T0;
        if (interfaceC19498e != null) {
            interfaceC19498e.mo29595P0();
        }
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: r3 */
    public void mo9618r3(Menu menu, MenuInflater menuInflater) {
        MenuItem menuItemFindItem = menu.findItem(AbstractC20859d.f61751g);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.mo9621s3(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(AbstractC19501h.f57264e, (ViewGroup) null);
        this.f57165Q0 = (GridView) viewInflate.findViewById(AbstractC19500g.f57244k);
        this.f57169U0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57245l);
        this.f57170V0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57246m);
        this.f57171W0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57247n);
        this.f57172X0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57248o);
        this.f57173Y0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57249p);
        this.f57174Z0 = (Button) viewInflate.findViewById(AbstractC19500g.f57235b);
        this.f57175a1 = (Button) viewInflate.findViewById(AbstractC19500g.f57236c);
        this.f57176b1 = (Button) viewInflate.findViewById(AbstractC19500g.f57237d);
        this.f57177c1 = (Button) viewInflate.findViewById(AbstractC19500g.f57238e);
        this.f57178d1 = (Button) viewInflate.findViewById(AbstractC19500g.f57239f);
        this.f57179e1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57256w);
        this.f57180f1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57257x);
        this.f57181g1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57258y);
        this.f57182h1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57259z);
        this.f57183i1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57217A);
        this.f57184j1 = (LinearLayout) viewInflate.findViewById(AbstractC19500g.f57220D);
        this.f57185k1 = (LinearLayout) viewInflate.findViewById(AbstractC19500g.f57221E);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(AbstractC19500g.f57223G);
        this.f57192r1 = relativeLayout;
        if (this.f57188n1) {
            relativeLayout.setVisibility(8);
        }
        if (this.f57190p1) {
            this.f57185k1.setVisibility(8);
        }
        this.f57174Z0.setVisibility(8);
        this.f57175a1.setVisibility(8);
        this.f57176b1.setVisibility(8);
        this.f57177c1.setVisibility(8);
        this.f57178d1.setVisibility(8);
        this.f57179e1.setVisibility(8);
        this.f57180f1.setVisibility(8);
        this.f57181g1.setVisibility(8);
        this.f57182h1.setVisibility(8);
        this.f57183i1.setVisibility(8);
        this.f57169U0.setRoundCorner(true);
        this.f57170V0.setRoundCorner(true);
        this.f57171W0.setRoundCorner(true);
        this.f57172X0.setRoundCorner(true);
        this.f57173Y0.setRoundCorner(true);
        Toolbar toolbar = (Toolbar) viewInflate.findViewById(AbstractC20859d.f61753i);
        this.f57193s1 = toolbar;
        toolbar.setNavigationIcon(AbstractC20858c.f61737e);
        this.f57193s1.setNavigationOnClickListener(new d());
        return viewInflate;
    }

    /* renamed from: s5 */
    public void m62477s5() {
        m62474p5();
        m62473o5();
        i iVar = this.f57164P0;
        if (iVar != null) {
            iVar.notifyDataSetChanged();
        }
    }

    /* renamed from: t5 */
    public final String m62478t5() {
        return Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.WRITE_EXTERNAL_STORAGE";
    }

    /* renamed from: u5 */
    public int m62479u5(String str) {
        ArrayList arrayList = this.f57166R0;
        if (arrayList != null && arrayList.size() != 0 && !AbstractC18764d.m60389f(str)) {
            for (int i11 = 0; i11 < this.f57166R0.size(); i11++) {
                if (str.equals((String) this.f57166R0.get(i11))) {
                    return i11;
                }
            }
        }
        return 5;
    }

    /* renamed from: v5 */
    public final void m62480v5() {
        i iVar = new i(m9576d2());
        this.f57164P0 = iVar;
        this.f57165Q0.setAdapter((ListAdapter) iVar);
        this.f57165Q0.setOnItemClickListener(new e());
        this.f57174Z0.setOnClickListener(this.f57195u1);
        this.f57175a1.setOnClickListener(this.f57195u1);
        this.f57176b1.setOnClickListener(this.f57195u1);
        this.f57177c1.setOnClickListener(this.f57195u1);
        this.f57178d1.setOnClickListener(this.f57195u1);
        this.f57184j1.setOnClickListener(this.f57195u1);
        this.f57185k1.setOnClickListener(this.f57195u1);
        m62473o5();
    }

    /* renamed from: w5 */
    public final void m62481w5() {
        try {
            if (this.f57167S0 != null) {
                if (m9631w2().mo65146c(0) != null) {
                    m9631w2().mo65149f(0, null, this.f57167S0);
                }
            } else {
                C19512a c19512a = new C19512a(m9576d2());
                this.f57167S0 = c19512a;
                c19512a.m62531e(this);
                m9631w2().mo65147d(0, null, this.f57167S0);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* renamed from: x5 */
    public final void m62482x5(ThumbnailImageView thumbnailImageView, String str, int i11) {
        if (thumbnailImageView == null) {
            return;
        }
        if (str == null) {
            thumbnailImageView.setImageResource(AbstractC20858c.f61735c);
        } else {
            thumbnailImageView.setMask(i11 < this.f57187m1);
            thumbnailImageView.m17335j(str);
        }
    }

    /* renamed from: y5 */
    public final void m62483y5(String str) {
        try {
            TrackUtil.onUserClick(getPage(), str, new HashMap());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* renamed from: z5 */
    public final void m62484z5(int i11) {
        this.f57194t1 = true;
        if (this.f57166R0.size() > i11 && i11 >= this.f57187m1) {
            this.f57166R0.remove(i11);
            m62473o5();
            m62483y5("RemovePhoto");
        }
    }

    /* renamed from: r5 */
    public void m62476r5() {
    }

    /* renamed from: nq.a$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
        }
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: E1 */
    public void mo17646E1(int i11, List list) {
    }
}
