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
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.appcompat.widget.Toolbar;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.painter.widget.ThumbnailImageView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.lang.reflect.InvocationTargetException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kr.AbstractC18763c;
import kr.AbstractC18764d;
import la.AbstractC18903a;
import p436nq.C19496c;
import p563rq.AbstractC20858c;
import p563rq.AbstractC20859d;
import p563rq.AbstractC20861f;
import p607sp.AbstractC21585b;
import p641u9.AbstractC22057a;
import p754xq.AbstractC23029c;
import su.AbstractC21602a;

/* renamed from: nq.j */
/* loaded from: classes4.dex */
public class C19503j extends AbstractC23029c implements C19496c.a, AbstractC21602a.b {

    /* renamed from: N0 */
    public int f57284N0;

    /* renamed from: O0 */
    public int f57285O0;

    /* renamed from: P0 */
    public h f57286P0;

    /* renamed from: Q0 */
    public GridView f57287Q0;

    /* renamed from: S0 */
    public C19496c f57289S0;

    /* renamed from: T0 */
    public InterfaceC19498e f57290T0;

    /* renamed from: U0 */
    public ThumbnailImageView f57291U0;

    /* renamed from: V0 */
    public ThumbnailImageView f57292V0;

    /* renamed from: W0 */
    public ThumbnailImageView f57293W0;

    /* renamed from: X0 */
    public ThumbnailImageView f57294X0;

    /* renamed from: Y0 */
    public ThumbnailImageView f57295Y0;

    /* renamed from: Z0 */
    public Button f57296Z0;

    /* renamed from: a1 */
    public Button f57297a1;

    /* renamed from: b1 */
    public Button f57298b1;

    /* renamed from: c1 */
    public Button f57299c1;

    /* renamed from: d1 */
    public Button f57300d1;

    /* renamed from: e1 */
    public ImageView f57301e1;

    /* renamed from: f1 */
    public ImageView f57302f1;

    /* renamed from: g1 */
    public ImageView f57303g1;

    /* renamed from: h1 */
    public ImageView f57304h1;

    /* renamed from: i1 */
    public ImageView f57305i1;

    /* renamed from: j1 */
    public LinearLayout f57306j1;

    /* renamed from: n1 */
    public RelativeLayout f57310n1;

    /* renamed from: p1 */
    public long f57312p1;

    /* renamed from: q1 */
    public Toolbar f57313q1;

    /* renamed from: J0 */
    public int f57280J0 = 3;

    /* renamed from: K0 */
    public int f57281K0 = 4;

    /* renamed from: L0 */
    public int f57282L0 = 3;

    /* renamed from: M0 */
    public int f57283M0 = 6;

    /* renamed from: R0 */
    public ArrayList f57288R0 = new ArrayList();

    /* renamed from: k1 */
    public int f57307k1 = -1;

    /* renamed from: l1 */
    public int f57308l1 = 0;

    /* renamed from: m1 */
    public boolean f57309m1 = false;

    /* renamed from: o1 */
    public C19497d f57311o1 = null;

    /* renamed from: r1 */
    public boolean f57314r1 = false;

    /* renamed from: s1 */
    public View.OnClickListener f57315s1 = new a();

    /* renamed from: nq.j$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            if (id2 == AbstractC19500g.f57220D) {
                if (C19503j.this.f57288R0 != null && C19503j.this.f57288R0.size() > 0 && C19503j.this.f57311o1 != null && AbstractC18763c.m60378b(C19503j.this.f57311o1.f57215k) > C19503j.this.f57312p1) {
                    C19503j.this.m62495E5(MessageFormat.format(C19503j.this.m9539N2(AbstractC19502i.f57279l), Long.valueOf(AbstractC18763c.m60377a(C19503j.this.f57312p1))));
                    return;
                } else {
                    if (C19503j.this.f57290T0 != null) {
                        C19503j.this.f57290T0.mo29599q0(C19503j.this.f57307k1, C19503j.this.f57288R0);
                        C19503j.this.m62492A5("done");
                        return;
                    }
                    return;
                }
            }
            if (id2 == AbstractC19500g.f57235b) {
                C19503j.this.m62493B5(0);
                return;
            }
            if (id2 == AbstractC19500g.f57236c) {
                C19503j.this.m62493B5(1);
                return;
            }
            if (id2 == AbstractC19500g.f57237d) {
                C19503j.this.m62493B5(2);
            } else if (id2 == AbstractC19500g.f57238e) {
                C19503j.this.m62493B5(3);
            } else if (id2 == AbstractC19500g.f57239f) {
                C19503j.this.m62493B5(4);
            }
        }
    }

    /* renamed from: nq.j$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (C19503j.this.f57290T0 != null) {
                C19503j.this.f57290T0.mo29595P0();
            }
        }
    }

    /* renamed from: nq.j$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C19503j.this.m62519s5();
        }
    }

    /* renamed from: nq.j$e */
    public class e implements AdapterView.OnItemClickListener {
        public e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            C19503j.this.f57314r1 = true;
            C19497d c19497d = (C19497d) C19503j.this.f57286P0.getItem(i11);
            String str = c19497d.f57358h;
            if (c19497d.f57214j) {
                if (C19503j.this.m62522w5(str) < C19503j.this.f57308l1) {
                    return;
                }
                if (C19503j.this.f57288R0.contains(str)) {
                    C19503j.this.f57288R0.remove(str);
                }
                C19503j.this.f57311o1 = null;
            } else if (C19503j.this.f57288R0.size() < 5) {
                C19503j.this.f57311o1 = c19497d;
                if (C19503j.this.f57309m1) {
                    C19503j.this.f57288R0.clear();
                    C19503j.this.f57288R0.add(str);
                } else if (!C19503j.this.f57288R0.contains(str)) {
                    C19503j.this.f57288R0.add(str);
                }
            } else {
                C19503j c19503j = C19503j.this;
                c19503j.m62495E5(c19503j.m9539N2(AbstractC19502i.f57278k));
            }
            C19503j.this.m62512q5();
        }
    }

    /* renamed from: nq.j$f */
    public class f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f57321a;

        /* renamed from: b */
        public final /* synthetic */ boolean f57322b;

        public f(Context context, boolean z11) {
            this.f57321a = context;
            this.f57322b = z11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractC8182a.m30821D(this.f57321a);
            dialogInterface.dismiss();
            if (this.f57322b) {
                Context context = this.f57321a;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    ((Activity) this.f57321a).overridePendingTransition(0, 0);
                }
            }
        }
    }

    /* renamed from: nq.j$g */
    public class g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f57324a;

        /* renamed from: b */
        public final /* synthetic */ Context f57325b;

        public g(boolean z11, Context context) {
            this.f57324a = z11;
            this.f57325b = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            if (this.f57324a) {
                Context context = this.f57325b;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    ((Activity) this.f57325b).overridePendingTransition(0, 0);
                }
            }
        }
    }

    /* renamed from: nq.j$h */
    public final class h extends AbstractC22057a {

        /* renamed from: nq.j$h$a */
        public class a {

            /* renamed from: a */
            public ThumbnailImageView f57328a;

            /* renamed from: b */
            public ImageView f57329b;

            /* renamed from: c */
            public TextView f57330c;

            public a() {
            }
        }

        public h(Context context) {
            super(context);
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            View view2;
            a aVar;
            if (view == null) {
                aVar = new a();
                view2 = (ViewGroup) this.f65543b.inflate(AbstractC19501h.f57263d, (ViewGroup) null);
                aVar.f57328a = (ThumbnailImageView) view2.findViewById(AbstractC19500g.f57229M);
                aVar.f57329b = (ImageView) view2.findViewById(AbstractC19500g.f57255v);
                aVar.f57330c = (TextView) view2.findViewById(AbstractC19500g.f57233Q);
                ViewGroup.LayoutParams layoutParams = aVar.f57328a.getLayoutParams();
                layoutParams.width = C19503j.this.f57285O0 == 0 ? layoutParams.width : C19503j.this.f57285O0;
                layoutParams.height = C19503j.this.f57285O0 == 0 ? layoutParams.height : C19503j.this.f57285O0;
                view2.setTag(aVar);
            } else {
                view2 = view;
                aVar = (a) view.getTag();
            }
            C19497d c19497d = (C19497d) this.f65542a.get(i11);
            String str = c19497d.f57358h;
            aVar.f57328a.m17342q(true);
            aVar.f57328a.m17335j(str);
            if (C19503j.this.f57288R0 == null || !C19503j.this.f57288R0.contains(str)) {
                aVar.f57329b.setSelected(false);
                c19497d.f57214j = false;
            } else {
                aVar.f57329b.setSelected(true);
                c19497d.f57214j = true;
            }
            aVar.f57330c.setText(AbstractC18763c.m60382f(c19497d.f57215k));
            return view2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m62492A5(String str) {
        try {
            TrackUtil.onUserClick(getPage(), str, new HashMap());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B5 */
    public void m62493B5(int i11) {
        this.f57314r1 = true;
        if (this.f57288R0.size() > i11 && i11 >= this.f57308l1) {
            this.f57288R0.remove(i11);
            m62512q5();
            m62492A5("RemovePhoto");
        }
    }

    /* renamed from: D5 */
    private void m62494D5(Context context, boolean z11) {
        try {
            new DialogInterfaceC0516c.a(context).m1533s(AbstractC19502i.f57277j).m1523i(AbstractC20861f.f61781s).m1518d(false).m1525k(AbstractC20861f.f61779q, new g(z11, context)).m1530p(AbstractC20861f.f61777o, new f(context, z11)).m1536v();
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f68358w0, e11, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m62495E5(String str) {
        AbstractC18903a.m60768e(str, -1);
    }

    /* renamed from: F5 */
    private void m62496F5(Button button, ImageView imageView, boolean z11, int i11) {
        if (button == null || imageView == null) {
            return;
        }
        if (i11 >= this.f57308l1) {
            button.setBackgroundResource(AbstractC20858c.f61743k);
            button.setVisibility(z11 ? 8 : 0);
            imageView.setVisibility(8);
        } else {
            button.setBackgroundResource(AbstractC20858c.f61744l);
            imageView.setVisibility(z11 ? 8 : 0);
            button.setVisibility(8);
        }
        this.f57286P0.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m62512q5() {
        int size = this.f57288R0.size();
        int i11 = 0;
        while (i11 < 5) {
            String str = i11 < size ? (String) this.f57288R0.get(i11) : null;
            if (i11 == 0) {
                m62516z5(this.f57291U0, str, i11);
                m62496F5(this.f57296Z0, this.f57301e1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 1) {
                m62516z5(this.f57292V0, str, i11);
                m62496F5(this.f57297a1, this.f57302f1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 2) {
                m62516z5(this.f57293W0, str, i11);
                m62496F5(this.f57298b1, this.f57303g1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 3) {
                m62516z5(this.f57294X0, str, i11);
                m62496F5(this.f57299c1, this.f57304h1, AbstractC18764d.m60389f(str), i11);
            } else if (i11 == 4) {
                m62516z5(this.f57295Y0, str, i11);
                m62496F5(this.f57300d1, this.f57305i1, AbstractC18764d.m60389f(str), i11);
            }
            i11++;
        }
    }

    /* renamed from: v5 */
    private String m62513v5() {
        return Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_VIDEO" : "android.permission.WRITE_EXTERNAL_STORAGE";
    }

    /* renamed from: x5 */
    private void m62514x5() {
        h hVar = new h(m9576d2());
        this.f57286P0 = hVar;
        this.f57287Q0.setAdapter((ListAdapter) hVar);
        this.f57287Q0.setOnItemClickListener(new e());
        this.f57296Z0.setOnClickListener(this.f57315s1);
        this.f57297a1.setOnClickListener(this.f57315s1);
        this.f57298b1.setOnClickListener(this.f57315s1);
        this.f57299c1.setOnClickListener(this.f57315s1);
        this.f57300d1.setOnClickListener(this.f57315s1);
        this.f57306j1.setOnClickListener(this.f57315s1);
        m62512q5();
    }

    /* renamed from: y5 */
    private void m62515y5() {
        try {
            if (this.f57289S0 != null) {
                if (m9631w2().mo65146c(0) != null) {
                    m9631w2().mo65149f(0, null, this.f57289S0);
                }
            } else {
                C19496c c19496c = new C19496c(m9576d2());
                this.f57289S0 = c19496c;
                c19496c.m62489e(this);
                m9631w2().mo65147d(0, null, this.f57289S0);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* renamed from: z5 */
    private void m62516z5(ThumbnailImageView thumbnailImageView, String str, int i11) {
        if (thumbnailImageView == null) {
            return;
        }
        if (str == null) {
            thumbnailImageView.setImageResource(AbstractC20858c.f61735c);
            return;
        }
        thumbnailImageView.setMask(i11 < this.f57308l1);
        thumbnailImageView.m17342q(true);
        thumbnailImageView.m17335j(str);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: C3 */
    public boolean mo9509C3(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.mo9509C3(menuItem);
        }
        m62519s5();
        return true;
    }

    /* renamed from: C5 */
    public void m62517C5(int i11, List list, int i12) {
        this.f57307k1 = i11;
        if (list != null) {
            this.f57288R0.clear();
            this.f57288R0.addAll(list);
            this.f57308l1 = i12;
        }
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        super.mo9515E3();
        m62520t5();
    }

    @Override // p754xq.AbstractC23029c, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: L */
    public void mo17657L(int i11, List list) {
        if (i11 == 123 && !AbstractC21602a.m69290j(this, m62513v5())) {
            m62494D5(m9576d2(), true);
        }
    }

    @Override // p754xq.AbstractC23029c
    /* renamed from: S4 */
    public String mo29645S4() {
        return "AlbumVideoFragment";
    }

    @Override // p436nq.C19496c.a
    /* renamed from: V1 */
    public void mo62490V1(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.f57286P0.m70316c(false);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C19497d c19497d = (C19497d) it.next();
            if (!AbstractC8194m.m30883d(c19497d.f57358h) && c19497d.f57215k > 0) {
                ArrayList arrayList2 = this.f57288R0;
                if (arrayList2 != null && arrayList2.contains(c19497d.f57358h)) {
                    c19497d.f57214j = true;
                }
                this.f57286P0.m70314a(c19497d);
            }
        }
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "select_video";
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "10821240";
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        if (this.f57309m1) {
            this.f57313q1.setTitle(AbstractC19502i.f57271d);
        } else {
            this.f57313q1.setTitle("       ");
        }
        this.f57290T0 = (InterfaceC19498e) m9576d2();
        m62514x5();
        m62521u5();
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        m9507B4(true);
        if (AbstractC21585b.c.m69238b() == 0) {
            this.f57282L0 = this.f57280J0;
        } else {
            this.f57282L0 = this.f57281K0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        m9576d2().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        this.f57284N0 = i11;
        this.f57285O0 = (i11 - ((this.f57282L0 + 1) * this.f57283M0)) / this.f57280J0;
        if (m9588h2() != null) {
            this.f57309m1 = m9588h2().getBoolean("isChooseOne", false);
            this.f57312p1 = m9588h2().getLong("videoTimeLength", 0L);
        }
    }

    @Override // androidx.fragment.app.Fragment, androidx.core.app.AbstractC1528b.h
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        AbstractC21602a.m69285e(i11, strArr, iArr, this);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: r3 */
    public void mo9618r3(Menu menu, MenuInflater menuInflater) {
        MenuItem menuItemFindItem = menu.findItem(AbstractC20859d.f61751g);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    /* renamed from: r5 */
    public void m62518r5() {
        if (AbstractC21602a.m69284d(m9576d2(), m62513v5())) {
            m62515y5();
        } else {
            AbstractC21602a.m69288h(this, "This app need access to your storage so you can pick a video.", SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, m62513v5());
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.mo9621s3(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(AbstractC19501h.f57267h, (ViewGroup) null);
        this.f57287Q0 = (GridView) viewInflate.findViewById(AbstractC19500g.f57244k);
        this.f57291U0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57245l);
        this.f57292V0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57246m);
        this.f57293W0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57247n);
        this.f57294X0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57248o);
        this.f57295Y0 = (ThumbnailImageView) viewInflate.findViewById(AbstractC19500g.f57249p);
        this.f57296Z0 = (Button) viewInflate.findViewById(AbstractC19500g.f57235b);
        this.f57297a1 = (Button) viewInflate.findViewById(AbstractC19500g.f57236c);
        this.f57298b1 = (Button) viewInflate.findViewById(AbstractC19500g.f57237d);
        this.f57299c1 = (Button) viewInflate.findViewById(AbstractC19500g.f57238e);
        this.f57300d1 = (Button) viewInflate.findViewById(AbstractC19500g.f57239f);
        this.f57301e1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57256w);
        this.f57302f1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57257x);
        this.f57303g1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57258y);
        this.f57304h1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57259z);
        this.f57305i1 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57217A);
        this.f57306j1 = (LinearLayout) viewInflate.findViewById(AbstractC19500g.f57220D);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(AbstractC19500g.f57223G);
        this.f57310n1 = relativeLayout;
        if (this.f57309m1) {
            relativeLayout.setVisibility(8);
        }
        this.f57296Z0.setVisibility(8);
        this.f57297a1.setVisibility(8);
        this.f57298b1.setVisibility(8);
        this.f57299c1.setVisibility(8);
        this.f57300d1.setVisibility(8);
        this.f57301e1.setVisibility(8);
        this.f57302f1.setVisibility(8);
        this.f57303g1.setVisibility(8);
        this.f57304h1.setVisibility(8);
        this.f57305i1.setVisibility(8);
        this.f57291U0.setRoundCorner(true);
        this.f57292V0.setRoundCorner(true);
        this.f57293W0.setRoundCorner(true);
        this.f57294X0.setRoundCorner(true);
        this.f57295Y0.setRoundCorner(true);
        Toolbar toolbar = (Toolbar) viewInflate.findViewById(AbstractC20859d.f61753i);
        this.f57313q1 = toolbar;
        toolbar.setNavigationIcon(AbstractC20858c.f61737e);
        this.f57313q1.setNavigationOnClickListener(new d());
        return viewInflate;
    }

    /* renamed from: s5 */
    public void m62519s5() {
        if (this.f57314r1) {
            new DialogInterfaceC0516c.a(m9576d2()).m1523i(AbstractC19502i.f57269b).m1530p(AbstractC19502i.f57270c, new c()).m1525k(AbstractC19502i.f57268a, new b()).m1515a().show();
            return;
        }
        InterfaceC19498e interfaceC19498e = this.f57290T0;
        if (interfaceC19498e != null) {
            interfaceC19498e.mo29595P0();
        }
    }

    /* renamed from: u5 */
    public void m62521u5() {
        m62518r5();
        m62512q5();
        h hVar = this.f57286P0;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    /* renamed from: w5 */
    public int m62522w5(String str) {
        ArrayList arrayList = this.f57288R0;
        if (arrayList != null && arrayList.size() != 0 && !AbstractC18764d.m60389f(str)) {
            for (int i11 = 0; i11 < this.f57288R0.size(); i11++) {
                if (str.equals((String) this.f57288R0.get(i11))) {
                    return i11;
                }
            }
        }
        return 5;
    }

    /* renamed from: t5 */
    public void m62520t5() {
    }

    /* renamed from: nq.j$b */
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
