package pt;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import at.AbstractC3086a;
import at.AbstractC3087b;
import bt.AbstractC3450b;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.module.share.service.IShareDispatcher;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import java.lang.ref.SoftReference;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import lt.C18983c;
import p563rq.AbstractC20862g;
import p607sp.AbstractC21585b;
import p754xq.AbstractC23028b;
import z50.AbstractC23336a;

/* renamed from: pt.c */
/* loaded from: classes4.dex */
public class C20286c extends AbstractC23028b {

    /* renamed from: W0 */
    public static final String f59699W0 = "c";

    /* renamed from: O0 */
    public PackageManager f59700O0;

    /* renamed from: Q0 */
    public ArrayList f59702Q0;

    /* renamed from: R0 */
    public d f59703R0;

    /* renamed from: S0 */
    public int f59704S0;

    /* renamed from: T0 */
    public SoftReference f59705T0;

    /* renamed from: U0 */
    public String f59706U0;

    /* renamed from: P0 */
    public int f59701P0 = -1;

    /* renamed from: V0 */
    public boolean f59707V0 = false;

    /* renamed from: pt.c$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            try {
                c cVar = (c) C20286c.this.f59702Q0.get(i11);
                if (TextUtils.isEmpty(C20286c.this.f59706U0)) {
                    C20286c.this.m64943t5(cVar.f59712c.toString());
                } else {
                    C20286c.this.m64943t5(cVar.f59712c.toString() + "_" + C20286c.this.f59706U0);
                }
                C20286c.this.m64944u5(cVar);
                if ("QRImage".equals(cVar.f59712c)) {
                    Nav.m30740h(C20286c.this.m9576d2()).m30750D(AbstractC3450b.m15341d(((c) C20286c.this.f59702Q0.get(i11)).f59710a.getStringExtra(IShareDispatcher.FB_CONTENT_URL)));
                    C20286c.this.m64939p5();
                    return;
                }
                if (!TextUtils.isEmpty(cVar.f59712c) && (cVar.f59712c.equals("Messenger") || cVar.f59712c.equals("Viber") || cVar.f59712c.equals("facebook"))) {
                    cVar.f59710a.removeExtra("android.intent.extra.STREAM");
                    cVar.f59710a.setType(MimeType.TEXT);
                }
                C20286c.this.f59707V0 = true;
                C18983c.m60889c().m60890a(C20286c.this.m9576d2(), cVar.f59710a);
                C20286c.this.m9576d2().setResult(-1);
                C20286c.this.mo9956Q4();
                C20286c.this.m64939p5();
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    /* renamed from: pt.c$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C20286c.this.mo9956Q4();
                C20286c.this.m64939p5();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: pt.c$c */
    public class c {

        /* renamed from: a */
        public Intent f59710a;

        /* renamed from: b */
        public ResolveInfo f59711b;

        /* renamed from: c */
        public CharSequence f59712c;

        /* renamed from: d */
        public Drawable f59713d;

        public c() {
        }
    }

    /* renamed from: pt.c$d */
    public class d extends BaseAdapter {
        /* renamed from: a */
        public final void m64945a(View view, int i11) {
            f fVar = (f) view.getTag();
            if (fVar != null) {
                c cVar = (c) C20286c.this.f59702Q0.get(i11);
                fVar.f59719b.setText(cVar.f59712c);
                if (cVar.f59713d == null) {
                    cVar.f59713d = C20286c.this.m64941r5(cVar.f59711b);
                    C20286c.this.f59703R0.notifyDataSetChanged();
                }
                fVar.f59718a.setImageDrawable(cVar.f59713d);
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C20286c.this.f59702Q0.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            return C20286c.this.f59702Q0.get(i11);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC3087b.f11260f, viewGroup, false);
                view.setTag(C20286c.this.new f(view));
            }
            m64945a(view, i11);
            return view;
        }

        public d() {
        }
    }

    /* renamed from: pt.c$e */
    public class e implements Comparator {

        /* renamed from: a */
        public final Collator f59716a;

        public e(Context context) {
            this.f59716a = Collator.getInstance(context.getResources().getConfiguration().locale);
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return this.f59716a.compare(cVar.f59712c.toString(), cVar2.f59712c.toString());
        }
    }

    /* renamed from: pt.c$f */
    public class f {

        /* renamed from: a */
        public ImageView f59718a;

        /* renamed from: b */
        public TextView f59719b;

        public f(View view) {
            this.f59718a = (ImageView) view.findViewById(AbstractC3086a.f11241e);
            this.f59719b = (TextView) view.findViewById(AbstractC3086a.f11251o);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle bundle) {
        Dialog dialog = new Dialog(m9576d2(), AbstractC20862g.f61789a);
        dialog.requestWindowFeature(1);
        dialog.setContentView(new FrameLayout(m9576d2()));
        return dialog;
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        if (TextUtils.isEmpty(this.f59706U0)) {
            return "PageShare";
        }
        return "PageShare_" + this.f59706U0;
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "10821108";
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        Window window = m9958S4().getWindow();
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.55f;
        int i11 = this.f59704S0;
        if (i11 != -1) {
            attributes.width = i11;
        }
        attributes.windowAnimations = AbstractC20862g.f61791c;
        window.setAttributes(attributes);
        m64942s5();
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        m9507B4(false);
        this.f59702Q0 = new ArrayList();
        this.f59700O0 = m9576d2().getPackageManager();
        this.f59701P0 = ((ActivityManager) m9576d2().getSystemService("activity")).getLauncherLargeIconDensity();
        this.f59704S0 = AbstractC21585b.c.m69242f() ? Math.min(AbstractC21585b.c.m69240d(), AbstractC21585b.c.m69237a()) : -1;
        this.f59705T0 = new SoftReference(m9576d2());
    }

    /* renamed from: o5 */
    public final void m64938o5(Intent intent) {
        if (Pattern.compile("text/.*").matcher(intent.getType()).matches()) {
            c cVar = new c();
            cVar.f59712c = "Copy";
            cVar.f59713d = ContextCompat.m6903g(m9576d2(), AbstractC23336a.f69464h);
            Intent intent2 = new Intent(intent);
            intent2.setClassName(IShareDispatcher.PKNAME_COPY_TO_CLIPBOARD, IShareDispatcher.PKNAME_COPY_TO_CLIPBOARD);
            cVar.f59710a = intent2;
            this.f59702Q0.add(0, cVar);
        }
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        m64939p5();
    }

    /* renamed from: p5 */
    public final void m64939p5() {
        Activity activity = (Activity) this.f59705T0.get();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (this.f59707V0) {
            activity.setResult(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
        } else {
            activity.setResult(-20000);
        }
        activity.finish();
    }

    /* renamed from: q5 */
    public Drawable m64940q5(Resources resources, int i11, ResolveInfo resolveInfo) {
        try {
            int i12 = this.f59701P0;
            return i12 != -1 ? resources.getDrawableForDensity(i11, i12) : resolveInfo.loadIcon(this.f59700O0);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: r5 */
    public Drawable m64941r5(ResolveInfo resolveInfo) {
        String str;
        Drawable drawableM64940q5;
        try {
            str = resolveInfo.resolvePackageName;
        } catch (PackageManager.NameNotFoundException e11) {
            AbstractC8190i.m30866d(f59699W0, e11, new Object[0]);
        }
        if (str != null && resolveInfo.icon != 0 && (drawableM64940q5 = m64940q5(this.f59700O0.getResourcesForApplication(str), resolveInfo.icon, resolveInfo)) != null) {
            return drawableM64940q5;
        }
        int iconResource = resolveInfo.getIconResource();
        if (iconResource != 0) {
            Drawable drawableM64940q52 = m64940q5(this.f59700O0.getResourcesForApplication(resolveInfo.activityInfo.packageName), iconResource, resolveInfo);
            if (drawableM64940q52 != null) {
                return drawableM64940q52;
            }
        }
        return resolveInfo.loadIcon(this.f59700O0);
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(AbstractC3087b.f11258d, (ViewGroup) null);
        GridView gridView = (GridView) viewInflate.findViewById(AbstractC3086a.f11240d);
        d dVar = new d();
        this.f59703R0 = dVar;
        gridView.setAdapter((ListAdapter) dVar);
        gridView.setOnItemClickListener(new a());
        viewInflate.findViewById(AbstractC3086a.f11242f).setOnClickListener(new b());
        return viewInflate;
    }

    /* renamed from: s5 */
    public final void m64942s5() {
        Intent intent = (Intent) m9588h2().getParcelable("SHARE_INTENT");
        if (intent == null) {
            m9576d2().finish();
            return;
        }
        this.f59706U0 = intent.getStringExtra("from");
        PackageManager packageManager = m9576d2().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
            m9576d2().finish();
            return;
        }
        ResolveInfo resolveInfo = listQueryIntentActivities.get(0);
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ResolveInfo next = it.next();
            if (resolveInfo.priority == next.priority && resolveInfo.isDefault == next.isDefault) {
                CharSequence charSequenceLoadLabel = next.loadLabel(packageManager);
                if (charSequenceLoadLabel == null) {
                    charSequenceLoadLabel = next.activityInfo.packageName;
                }
                c cVar = new c();
                cVar.f59712c = charSequenceLoadLabel;
                cVar.f59711b = next;
                Intent intent2 = new Intent(intent);
                ActivityInfo activityInfo = next.activityInfo;
                intent2.setClassName(activityInfo.packageName, activityInfo.name);
                cVar.f59710a = intent2;
                this.f59702Q0.add(cVar);
            } else {
                listQueryIntentActivities.remove(next);
            }
        }
        c cVar2 = new c();
        cVar2.f59712c = "QRImage";
        cVar2.f59713d = ContextCompat.m6903g(m9576d2(), AbstractC23336a.f69471o);
        cVar2.f59710a = new Intent(intent);
        this.f59702Q0.add(cVar2);
        if (this.f59702Q0.size() != 0) {
            Collections.sort(this.f59702Q0, new e(m9576d2()));
        }
        m64938o5(intent);
    }

    /* renamed from: t5 */
    public final void m64943t5(String str) {
        try {
            HashMap map = new HashMap();
            map.put("appName", str);
            TrackUtil.onCommitEvent("ShareToAppDetail", map);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(f59699W0, e11, new Object[0]);
        }
    }

    /* renamed from: u5 */
    public final void m64944u5(c cVar) {
        String stringExtra = cVar.f59710a.getStringExtra(IShareDispatcher.FB_CONTENT_URL);
        String string = cVar.f59712c.toString();
        try {
            if ("com.vkontakte.android".equals(cVar.f59711b.activityInfo.packageName)) {
                string = "VK";
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        AbstractC8190i.m30867e(f59699W0, "updateShareTargetType shortUrl: " + stringExtra + ", shareTargetType: " + string, new Object[0]);
    }
}
