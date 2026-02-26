package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18824j;

/* loaded from: classes3.dex */
public class AlertController {

    /* renamed from: A */
    public NestedScrollView f1261A;

    /* renamed from: C */
    public Drawable f1263C;

    /* renamed from: D */
    public ImageView f1264D;

    /* renamed from: E */
    public TextView f1265E;

    /* renamed from: F */
    public TextView f1266F;

    /* renamed from: G */
    public View f1267G;

    /* renamed from: H */
    public ListAdapter f1268H;

    /* renamed from: J */
    public int f1270J;

    /* renamed from: K */
    public int f1271K;

    /* renamed from: L */
    public int f1272L;

    /* renamed from: M */
    public int f1273M;

    /* renamed from: N */
    public int f1274N;

    /* renamed from: O */
    public int f1275O;

    /* renamed from: P */
    public boolean f1276P;

    /* renamed from: R */
    public Handler f1278R;

    /* renamed from: a */
    public final Context f1280a;

    /* renamed from: b */
    public final DialogC0526m f1281b;

    /* renamed from: c */
    public final Window f1282c;

    /* renamed from: d */
    public final int f1283d;

    /* renamed from: e */
    public CharSequence f1284e;

    /* renamed from: f */
    public CharSequence f1285f;

    /* renamed from: g */
    public ListView f1286g;

    /* renamed from: h */
    public View f1287h;

    /* renamed from: i */
    public int f1288i;

    /* renamed from: j */
    public int f1289j;

    /* renamed from: k */
    public int f1290k;

    /* renamed from: l */
    public int f1291l;

    /* renamed from: m */
    public int f1292m;

    /* renamed from: o */
    public Button f1294o;

    /* renamed from: p */
    public CharSequence f1295p;

    /* renamed from: q */
    public Message f1296q;

    /* renamed from: r */
    public Drawable f1297r;

    /* renamed from: s */
    public Button f1298s;

    /* renamed from: t */
    public CharSequence f1299t;

    /* renamed from: u */
    public Message f1300u;

    /* renamed from: v */
    public Drawable f1301v;

    /* renamed from: w */
    public Button f1302w;

    /* renamed from: x */
    public CharSequence f1303x;

    /* renamed from: y */
    public Message f1304y;

    /* renamed from: z */
    public Drawable f1305z;

    /* renamed from: n */
    public boolean f1293n = false;

    /* renamed from: B */
    public int f1262B = 0;

    /* renamed from: I */
    public int f1269I = -1;

    /* renamed from: Q */
    public int f1277Q = 0;

    /* renamed from: S */
    public final View.OnClickListener f1279S = new ViewOnClickListenerC0480a();

    public static class RecycleListView extends ListView {

        /* renamed from: a */
        public final int f1306a;

        /* renamed from: b */
        public final int f1307b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54841m2);
            this.f1307b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC18824j.f54846n2, -1);
            this.f1306a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC18824j.f54851o2, -1);
        }

        /* renamed from: a */
        public void m1328a(boolean z11, boolean z12) {
            if (z12 && z11) {
                return;
            }
            setPadding(getPaddingLeft(), z11 ? getPaddingTop() : this.f1306a, getPaddingRight(), z12 ? getPaddingBottom() : this.f1307b);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$a */
    public class ViewOnClickListenerC0480a implements View.OnClickListener {
        public ViewOnClickListenerC0480a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message messageObtain = (view != alertController.f1294o || (message3 = alertController.f1296q) == null) ? (view != alertController.f1298s || (message2 = alertController.f1300u) == null) ? (view != alertController.f1302w || (message = alertController.f1304y) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f1278R.obtainMessage(1, alertController2.f1281b).sendToTarget();
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$b */
    public class C0481b implements NestedScrollView.InterfaceC1716c {

        /* renamed from: a */
        public final /* synthetic */ View f1309a;

        /* renamed from: b */
        public final /* synthetic */ View f1310b;

        public C0481b(View view, View view2) {
            this.f1309a = view;
            this.f1310b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC1716c
        /* renamed from: a */
        public void mo1329a(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
            AlertController.m1303g(nestedScrollView, this.f1309a, this.f1310b);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$c */
    public class RunnableC0482c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f1312a;

        /* renamed from: b */
        public final /* synthetic */ View f1313b;

        public RunnableC0482c(View view, View view2) {
            this.f1312a = view;
            this.f1313b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m1303g(AlertController.this.f1261A, this.f1312a, this.f1313b);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$d */
    public class C0483d implements AbsListView.OnScrollListener {

        /* renamed from: a */
        public final /* synthetic */ View f1315a;

        /* renamed from: b */
        public final /* synthetic */ View f1316b;

        public C0483d(View view, View view2) {
            this.f1315a = view;
            this.f1316b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            AlertController.m1303g(absListView, this.f1315a, this.f1316b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$e */
    public class RunnableC0484e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f1318a;

        /* renamed from: b */
        public final /* synthetic */ View f1319b;

        public RunnableC0484e(View view, View view2) {
            this.f1318a = view;
            this.f1319b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m1303g(AlertController.this.f1286g, this.f1318a, this.f1319b);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$f */
    public static class C0485f {

        /* renamed from: A */
        public int f1321A;

        /* renamed from: B */
        public int f1322B;

        /* renamed from: C */
        public int f1323C;

        /* renamed from: D */
        public int f1324D;

        /* renamed from: F */
        public boolean[] f1326F;

        /* renamed from: G */
        public boolean f1327G;

        /* renamed from: H */
        public boolean f1328H;

        /* renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f1330J;

        /* renamed from: K */
        public Cursor f1331K;

        /* renamed from: L */
        public String f1332L;

        /* renamed from: M */
        public String f1333M;

        /* renamed from: N */
        public AdapterView.OnItemSelectedListener f1334N;

        /* renamed from: a */
        public final Context f1336a;

        /* renamed from: b */
        public final LayoutInflater f1337b;

        /* renamed from: d */
        public Drawable f1339d;

        /* renamed from: f */
        public CharSequence f1341f;

        /* renamed from: g */
        public View f1342g;

        /* renamed from: h */
        public CharSequence f1343h;

        /* renamed from: i */
        public CharSequence f1344i;

        /* renamed from: j */
        public Drawable f1345j;

        /* renamed from: k */
        public DialogInterface.OnClickListener f1346k;

        /* renamed from: l */
        public CharSequence f1347l;

        /* renamed from: m */
        public Drawable f1348m;

        /* renamed from: n */
        public DialogInterface.OnClickListener f1349n;

        /* renamed from: o */
        public CharSequence f1350o;

        /* renamed from: p */
        public Drawable f1351p;

        /* renamed from: q */
        public DialogInterface.OnClickListener f1352q;

        /* renamed from: s */
        public DialogInterface.OnCancelListener f1354s;

        /* renamed from: t */
        public DialogInterface.OnDismissListener f1355t;

        /* renamed from: u */
        public DialogInterface.OnKeyListener f1356u;

        /* renamed from: v */
        public CharSequence[] f1357v;

        /* renamed from: w */
        public ListAdapter f1358w;

        /* renamed from: x */
        public DialogInterface.OnClickListener f1359x;

        /* renamed from: y */
        public int f1360y;

        /* renamed from: z */
        public View f1361z;

        /* renamed from: c */
        public int f1338c = 0;

        /* renamed from: e */
        public int f1340e = 0;

        /* renamed from: E */
        public boolean f1325E = false;

        /* renamed from: I */
        public int f1329I = -1;

        /* renamed from: O */
        public boolean f1335O = true;

        /* renamed from: r */
        public boolean f1353r = true;

        /* renamed from: androidx.appcompat.app.AlertController$f$a */
        public class a extends ArrayAdapter {

            /* renamed from: a */
            public final /* synthetic */ RecycleListView f1362a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, int i11, int i12, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i11, i12, charSequenceArr);
                this.f1362a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i11, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i11, view, viewGroup);
                boolean[] zArr = C0485f.this.f1326F;
                if (zArr != null && zArr[i11]) {
                    this.f1362a.setItemChecked(i11, true);
                }
                return view2;
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$b */
        public class b extends CursorAdapter {

            /* renamed from: a */
            public final int f1364a;

            /* renamed from: b */
            public final int f1365b;

            /* renamed from: c */
            public final /* synthetic */ RecycleListView f1366c;

            /* renamed from: d */
            public final /* synthetic */ AlertController f1367d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, Cursor cursor, boolean z11, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z11);
                this.f1366c = recycleListView;
                this.f1367d = alertController;
                Cursor cursor2 = getCursor();
                this.f1364a = cursor2.getColumnIndexOrThrow(C0485f.this.f1332L);
                this.f1365b = cursor2.getColumnIndexOrThrow(C0485f.this.f1333M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f1364a));
                this.f1366c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f1365b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return C0485f.this.f1337b.inflate(this.f1367d.f1273M, viewGroup, false);
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$c */
        public class c implements AdapterView.OnItemClickListener {

            /* renamed from: a */
            public final /* synthetic */ AlertController f1369a;

            public c(AlertController alertController) {
                this.f1369a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                C0485f.this.f1359x.onClick(this.f1369a.f1281b, i11);
                if (C0485f.this.f1328H) {
                    return;
                }
                this.f1369a.f1281b.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$d */
        public class d implements AdapterView.OnItemClickListener {

            /* renamed from: a */
            public final /* synthetic */ RecycleListView f1371a;

            /* renamed from: b */
            public final /* synthetic */ AlertController f1372b;

            public d(RecycleListView recycleListView, AlertController alertController) {
                this.f1371a = recycleListView;
                this.f1372b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                boolean[] zArr = C0485f.this.f1326F;
                if (zArr != null) {
                    zArr[i11] = this.f1371a.isItemChecked(i11);
                }
                C0485f.this.f1330J.onClick(this.f1372b.f1281b, i11, this.f1371a.isItemChecked(i11));
            }
        }

        public C0485f(Context context) {
            this.f1336a = context;
            this.f1337b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* renamed from: a */
        public void m1330a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f1342g;
            if (view != null) {
                alertController.m1314m(view);
            } else {
                CharSequence charSequence = this.f1341f;
                if (charSequence != null) {
                    alertController.m1319r(charSequence);
                }
                Drawable drawable = this.f1339d;
                if (drawable != null) {
                    alertController.m1316o(drawable);
                }
                int i11 = this.f1338c;
                if (i11 != 0) {
                    alertController.m1315n(i11);
                }
                int i12 = this.f1340e;
                if (i12 != 0) {
                    alertController.m1315n(alertController.m1306d(i12));
                }
            }
            CharSequence charSequence2 = this.f1343h;
            if (charSequence2 != null) {
                alertController.m1317p(charSequence2);
            }
            CharSequence charSequence3 = this.f1344i;
            if (charSequence3 == null && this.f1345j == null) {
                alertController2 = alertController;
            } else {
                alertController.m1313l(-1, charSequence3, this.f1346k, null, this.f1345j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f1347l;
            if (charSequence4 != null || this.f1348m != null) {
                alertController2.m1313l(-2, charSequence4, this.f1349n, null, this.f1348m);
            }
            CharSequence charSequence5 = this.f1350o;
            if (charSequence5 != null || this.f1351p != null) {
                alertController2.m1313l(-3, charSequence5, this.f1352q, null, this.f1351p);
            }
            if (this.f1357v != null || this.f1331K != null || this.f1358w != null) {
                m1331b(alertController2);
            }
            View view2 = this.f1361z;
            if (view2 != null) {
                if (this.f1325E) {
                    alertController2.m1322u(view2, this.f1321A, this.f1322B, this.f1323C, this.f1324D);
                    return;
                } else {
                    alertController2.m1321t(view2);
                    return;
                }
            }
            int i13 = this.f1360y;
            if (i13 != 0) {
                alertController2.m1320s(i13);
            }
        }

        /* renamed from: b */
        public final void m1331b(AlertController alertController) {
            C0485f c0485f;
            AlertController alertController2;
            ListAdapter c0487h;
            RecycleListView recycleListView = (RecycleListView) this.f1337b.inflate(alertController.f1272L, (ViewGroup) null);
            if (!this.f1327G) {
                c0485f = this;
                alertController2 = alertController;
                int i11 = c0485f.f1328H ? alertController2.f1274N : alertController2.f1275O;
                if (c0485f.f1331K != null) {
                    c0487h = new SimpleCursorAdapter(c0485f.f1336a, i11, c0485f.f1331K, new String[]{c0485f.f1332L}, new int[]{R.id.text1});
                } else {
                    c0487h = c0485f.f1358w;
                    if (c0487h == null) {
                        c0487h = new C0487h(c0485f.f1336a, i11, R.id.text1, c0485f.f1357v);
                    }
                }
            } else if (this.f1331K == null) {
                c0485f = this;
                c0487h = c0485f.new a(this.f1336a, alertController.f1273M, R.id.text1, this.f1357v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                c0485f = this;
                alertController2 = alertController;
                c0487h = c0485f.new b(c0485f.f1336a, c0485f.f1331K, false, recycleListView, alertController2);
            }
            alertController2.f1268H = c0487h;
            alertController2.f1269I = c0485f.f1329I;
            if (c0485f.f1359x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (c0485f.f1330J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = c0485f.f1334N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (c0485f.f1328H) {
                recycleListView.setChoiceMode(1);
            } else if (c0485f.f1327G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f1286g = recycleListView;
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$g */
    public static final class HandlerC0486g extends Handler {

        /* renamed from: a */
        public WeakReference f1374a;

        public HandlerC0486g(DialogInterface dialogInterface) {
            this.f1374a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == -3 || i11 == -2 || i11 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f1374a.get(), message.what);
            } else {
                if (i11 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$h */
    public static class C0487h extends ArrayAdapter {
        public C0487h(Context context, int i11, int i12, CharSequence[] charSequenceArr) {
            super(context, i11, i12, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, DialogC0526m dialogC0526m, Window window) {
        this.f1280a = context;
        this.f1281b = dialogC0526m;
        this.f1282c = window;
        this.f1278R = new HandlerC0486g(dialogC0526m);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC18824j.f54679H, AbstractC18815a.f54470k, 0);
        this.f1270J = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54684I, 0);
        this.f1271K = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54694K, 0);
        this.f1272L = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54704M, 0);
        this.f1273M = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54709N, 0);
        this.f1274N = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54719P, 0);
        this.f1275O = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54699L, 0);
        this.f1276P = typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54714O, true);
        this.f1283d = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC18824j.f54689J, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogC0526m.m1546j(1);
    }

    /* renamed from: A */
    public static boolean m1301A(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC18815a.f54469j, typedValue, true);
        return typedValue.data != 0;
    }

    /* renamed from: a */
    public static boolean m1302a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m1302a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static void m1303g(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    /* renamed from: b */
    public final void m1304b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public Button m1305c(int i11) {
        if (i11 == -3) {
            return this.f1302w;
        }
        if (i11 == -2) {
            return this.f1298s;
        }
        if (i11 != -1) {
            return null;
        }
        return this.f1294o;
    }

    /* renamed from: d */
    public int m1306d(int i11) {
        TypedValue typedValue = new TypedValue();
        this.f1280a.getTheme().resolveAttribute(i11, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: e */
    public ListView m1307e() {
        return this.f1286g;
    }

    /* renamed from: f */
    public void m1308f() {
        this.f1281b.setContentView(m1312k());
        m1327z();
    }

    /* renamed from: h */
    public boolean m1309h(int i11, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1261A;
        return nestedScrollView != null && nestedScrollView.m7772s(keyEvent);
    }

    /* renamed from: i */
    public boolean m1310i(int i11, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1261A;
        return nestedScrollView != null && nestedScrollView.m7772s(keyEvent);
    }

    /* renamed from: j */
    public final ViewGroup m1311j(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: k */
    public final int m1312k() {
        int i11 = this.f1271K;
        return i11 == 0 ? this.f1270J : this.f1277Q == 1 ? i11 : this.f1270J;
    }

    /* renamed from: l */
    public void m1313l(int i11, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f1278R.obtainMessage(i11, onClickListener);
        }
        if (i11 == -3) {
            this.f1303x = charSequence;
            this.f1304y = message;
            this.f1305z = drawable;
        } else if (i11 == -2) {
            this.f1299t = charSequence;
            this.f1300u = message;
            this.f1301v = drawable;
        } else {
            if (i11 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f1295p = charSequence;
            this.f1296q = message;
            this.f1297r = drawable;
        }
    }

    /* renamed from: m */
    public void m1314m(View view) {
        this.f1267G = view;
    }

    /* renamed from: n */
    public void m1315n(int i11) {
        this.f1263C = null;
        this.f1262B = i11;
        ImageView imageView = this.f1264D;
        if (imageView != null) {
            if (i11 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f1264D.setImageResource(this.f1262B);
            }
        }
    }

    /* renamed from: o */
    public void m1316o(Drawable drawable) {
        this.f1263C = drawable;
        this.f1262B = 0;
        ImageView imageView = this.f1264D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f1264D.setImageDrawable(drawable);
            }
        }
    }

    /* renamed from: p */
    public void m1317p(CharSequence charSequence) {
        this.f1285f = charSequence;
        TextView textView = this.f1266F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: q */
    public final void m1318q(ViewGroup viewGroup, View view, int i11, int i12) {
        View viewFindViewById = this.f1282c.findViewById(AbstractC18820f.f54554B);
        View viewFindViewById2 = this.f1282c.findViewById(AbstractC18820f.f54553A);
        if (Build.VERSION.SDK_INT >= 23) {
            ViewCompat.m7240W0(view, i11, i12);
            if (viewFindViewById != null) {
                viewGroup.removeView(viewFindViewById);
            }
            if (viewFindViewById2 != null) {
                viewGroup.removeView(viewFindViewById2);
                return;
            }
            return;
        }
        if (viewFindViewById != null && (i11 & 1) == 0) {
            viewGroup.removeView(viewFindViewById);
            viewFindViewById = null;
        }
        if (viewFindViewById2 != null && (i11 & 2) == 0) {
            viewGroup.removeView(viewFindViewById2);
            viewFindViewById2 = null;
        }
        if (viewFindViewById == null && viewFindViewById2 == null) {
            return;
        }
        if (this.f1285f != null) {
            this.f1261A.setOnScrollChangeListener(new C0481b(viewFindViewById, viewFindViewById2));
            this.f1261A.post(new RunnableC0482c(viewFindViewById, viewFindViewById2));
            return;
        }
        ListView listView = this.f1286g;
        if (listView != null) {
            listView.setOnScrollListener(new C0483d(viewFindViewById, viewFindViewById2));
            this.f1286g.post(new RunnableC0484e(viewFindViewById, viewFindViewById2));
            return;
        }
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    /* renamed from: r */
    public void m1319r(CharSequence charSequence) {
        this.f1284e = charSequence;
        TextView textView = this.f1265E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: s */
    public void m1320s(int i11) {
        this.f1287h = null;
        this.f1288i = i11;
        this.f1293n = false;
    }

    /* renamed from: t */
    public void m1321t(View view) {
        this.f1287h = view;
        this.f1288i = 0;
        this.f1293n = false;
    }

    /* renamed from: u */
    public void m1322u(View view, int i11, int i12, int i13, int i14) {
        this.f1287h = view;
        this.f1288i = 0;
        this.f1293n = true;
        this.f1289j = i11;
        this.f1290k = i12;
        this.f1291l = i13;
        this.f1292m = i14;
    }

    /* renamed from: v */
    public final void m1323v(ViewGroup viewGroup) {
        int i11;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f1294o = button;
        button.setOnClickListener(this.f1279S);
        if (TextUtils.isEmpty(this.f1295p) && this.f1297r == null) {
            this.f1294o.setVisibility(8);
            i11 = 0;
        } else {
            this.f1294o.setText(this.f1295p);
            Drawable drawable = this.f1297r;
            if (drawable != null) {
                int i12 = this.f1283d;
                drawable.setBounds(0, 0, i12, i12);
                this.f1294o.setCompoundDrawables(this.f1297r, null, null, null);
            }
            this.f1294o.setVisibility(0);
            i11 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f1298s = button2;
        button2.setOnClickListener(this.f1279S);
        if (TextUtils.isEmpty(this.f1299t) && this.f1301v == null) {
            this.f1298s.setVisibility(8);
        } else {
            this.f1298s.setText(this.f1299t);
            Drawable drawable2 = this.f1301v;
            if (drawable2 != null) {
                int i13 = this.f1283d;
                drawable2.setBounds(0, 0, i13, i13);
                this.f1298s.setCompoundDrawables(this.f1301v, null, null, null);
            }
            this.f1298s.setVisibility(0);
            i11 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f1302w = button3;
        button3.setOnClickListener(this.f1279S);
        if (TextUtils.isEmpty(this.f1303x) && this.f1305z == null) {
            this.f1302w.setVisibility(8);
        } else {
            this.f1302w.setText(this.f1303x);
            Drawable drawable3 = this.f1305z;
            if (drawable3 != null) {
                int i14 = this.f1283d;
                drawable3.setBounds(0, 0, i14, i14);
                this.f1302w.setCompoundDrawables(this.f1305z, null, null, null);
            }
            this.f1302w.setVisibility(0);
            i11 |= 4;
        }
        if (m1301A(this.f1280a)) {
            if (i11 == 1) {
                m1304b(this.f1294o);
            } else if (i11 == 2) {
                m1304b(this.f1298s);
            } else if (i11 == 4) {
                m1304b(this.f1302w);
            }
        }
        if (i11 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* renamed from: w */
    public final void m1324w(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f1282c.findViewById(AbstractC18820f.f54555C);
        this.f1261A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f1261A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f1266F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f1285f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f1261A.removeView(this.f1266F);
        if (this.f1286g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f1261A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f1261A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f1286g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* renamed from: x */
    public final void m1325x(ViewGroup viewGroup) {
        View viewInflate = this.f1287h;
        if (viewInflate == null) {
            viewInflate = this.f1288i != 0 ? LayoutInflater.from(this.f1280a).inflate(this.f1288i, viewGroup, false) : null;
        }
        boolean z11 = viewInflate != null;
        if (!z11 || !m1302a(viewInflate)) {
            this.f1282c.setFlags(131072, 131072);
        }
        if (!z11) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f1282c.findViewById(AbstractC18820f.f54589o);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f1293n) {
            frameLayout.setPadding(this.f1289j, this.f1290k, this.f1291l, this.f1292m);
        }
        if (this.f1286g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.C0594a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* renamed from: y */
    public final void m1326y(ViewGroup viewGroup) {
        if (this.f1267G != null) {
            viewGroup.addView(this.f1267G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f1282c.findViewById(AbstractC18820f.f54573U).setVisibility(8);
            return;
        }
        this.f1264D = (ImageView) this.f1282c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f1284e) || !this.f1276P) {
            this.f1282c.findViewById(AbstractC18820f.f54573U).setVisibility(8);
            this.f1264D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f1282c.findViewById(AbstractC18820f.f54585k);
        this.f1265E = textView;
        textView.setText(this.f1284e);
        int i11 = this.f1262B;
        if (i11 != 0) {
            this.f1264D.setImageResource(i11);
            return;
        }
        Drawable drawable = this.f1263C;
        if (drawable != null) {
            this.f1264D.setImageDrawable(drawable);
        } else {
            this.f1265E.setPadding(this.f1264D.getPaddingLeft(), this.f1264D.getPaddingTop(), this.f1264D.getPaddingRight(), this.f1264D.getPaddingBottom());
            this.f1264D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public final void m1327z() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f1282c.findViewById(AbstractC18820f.f54600z);
        View viewFindViewById4 = viewFindViewById3.findViewById(AbstractC18820f.f54574V);
        View viewFindViewById5 = viewFindViewById3.findViewById(AbstractC18820f.f54588n);
        View viewFindViewById6 = viewFindViewById3.findViewById(AbstractC18820f.f54586l);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(AbstractC18820f.f54590p);
        m1325x(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(AbstractC18820f.f54574V);
        View viewFindViewById8 = viewGroup.findViewById(AbstractC18820f.f54588n);
        View viewFindViewById9 = viewGroup.findViewById(AbstractC18820f.f54586l);
        ViewGroup viewGroupM1311j = m1311j(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM1311j2 = m1311j(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupM1311j3 = m1311j(viewFindViewById9, viewFindViewById6);
        m1324w(viewGroupM1311j2);
        m1323v(viewGroupM1311j3);
        m1326y(viewGroupM1311j);
        boolean z11 = viewGroup.getVisibility() != 8;
        boolean z12 = (viewGroupM1311j == null || viewGroupM1311j.getVisibility() == 8) ? 0 : 1;
        boolean z13 = (viewGroupM1311j3 == null || viewGroupM1311j3.getVisibility() == 8) ? false : true;
        if (!z13 && viewGroupM1311j2 != null && (viewFindViewById2 = viewGroupM1311j2.findViewById(AbstractC18820f.f54569Q)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z12 != 0) {
            NestedScrollView nestedScrollView = this.f1261A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f1285f == null && this.f1286g == null) ? null : viewGroupM1311j.findViewById(AbstractC18820f.f54572T);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupM1311j2 != null && (viewFindViewById = viewGroupM1311j2.findViewById(AbstractC18820f.f54570R)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f1286g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m1328a(z12, z13);
        }
        if (!z11) {
            View view = this.f1286g;
            if (view == null) {
                view = this.f1261A;
            }
            if (view != null) {
                m1318q(viewGroupM1311j2, view, z12 | (z13 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f1286g;
        if (listView2 == null || (listAdapter = this.f1268H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i11 = this.f1269I;
        if (i11 > -1) {
            listView2.setItemChecked(i11, true);
            listView2.setSelection(i11);
        }
    }
}
