package a00;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import b00.AbstractC3172k1;
import b00.InterfaceC3166j;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zabs;
import d00.AbstractC13910m;
import d00.AbstractC13933v;
import d00.AbstractDialogInterfaceOnClickListenerC13939y;
import n00.AbstractC19276j;
import n00.AbstractC19281o;
import p00.AbstractC19999b;
import p728x0.AbstractC22856b;
import p798yz.AbstractC23280b;
import p798yz.AbstractC23281c;
import y00.AbstractC23092e;

/* renamed from: a00.d */
/* loaded from: classes.dex */
public class C0013d extends C0015e {

    /* renamed from: c */
    public String f16c;

    /* renamed from: e */
    public static final Object f14e = new Object();

    /* renamed from: f */
    public static final C0013d f15f = new C0013d();

    /* renamed from: d */
    public static final int f13d = C0015e.f20a;

    /* renamed from: p */
    public static C0013d m8p() {
        return f15f;
    }

    @Override // a00.C0015e
    /* renamed from: d */
    public Intent mo9d(Context context, int i11, String str) {
        return super.mo9d(context, i11, str);
    }

    @Override // a00.C0015e
    /* renamed from: e */
    public PendingIntent mo10e(Context context, int i11, int i12) {
        return super.mo10e(context, i11, i12);
    }

    @Override // a00.C0015e
    /* renamed from: g */
    public final String mo11g(int i11) {
        return super.mo11g(i11);
    }

    @Override // a00.C0015e
    /* renamed from: i */
    public int mo12i(Context context) {
        return super.mo12i(context);
    }

    @Override // a00.C0015e
    /* renamed from: j */
    public int mo13j(Context context, int i11) {
        return super.mo13j(context, i11);
    }

    @Override // a00.C0015e
    /* renamed from: m */
    public final boolean mo14m(int i11) {
        return super.mo14m(i11);
    }

    /* renamed from: n */
    public Dialog m15n(Activity activity, int i11, int i12, DialogInterface.OnCancelListener onCancelListener) {
        return m19s(activity, i11, AbstractDialogInterfaceOnClickListenerC13939y.m49380b(activity, mo9d(activity, i11, "d"), i12), onCancelListener, null);
    }

    /* renamed from: o */
    public PendingIntent m16o(Context context, ConnectionResult connectionResult) {
        return connectionResult.m33985d0() ? connectionResult.m33988t() : mo10e(context, connectionResult.m33986i(), 0);
    }

    /* renamed from: q */
    public boolean m17q(Activity activity, int i11, int i12, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM15n = m15n(activity, i11, i12, onCancelListener);
        if (dialogM15n == null) {
            return false;
        }
        m25y(activity, dialogM15n, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* renamed from: r */
    public void m18r(Context context, int i11) throws Resources.NotFoundException {
        m21u(context, i11, null, m35f(context, i11, 0, "n"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public final Dialog m19s(Context context, int i11, AbstractDialogInterfaceOnClickListenerC13939y abstractDialogInterfaceOnClickListenerC13939y, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i11 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(AbstractC13933v.m49370c(context, i11));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strM49372e = AbstractC13933v.m49372e(context, i11);
        if (strM49372e != null) {
            if (abstractDialogInterfaceOnClickListenerC13939y == null) {
                abstractDialogInterfaceOnClickListenerC13939y = onClickListener;
            }
            builder.setPositiveButton(strM49372e, abstractDialogInterfaceOnClickListenerC13939y);
        }
        String strM49368a = AbstractC13933v.m49368a(context, i11);
        if (strM49368a != null) {
            builder.setTitle(strM49368a);
        }
        String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i11));
        new IllegalArgumentException();
        return builder.create();
    }

    /* renamed from: t */
    public final boolean m20t(Activity activity, InterfaceC3166j interfaceC3166j, int i11, int i12, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM19s = m19s(activity, i11, AbstractDialogInterfaceOnClickListenerC13939y.m49381c(interfaceC3166j, mo9d(activity, i11, "d"), 2), onCancelListener, null);
        if (dialogM19s == null) {
            return false;
        }
        m25y(activity, dialogM19s, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* renamed from: u */
    public final void m21u(Context context, int i11, String str, PendingIntent pendingIntent) throws Resources.NotFoundException {
        int i12;
        String str2;
        String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i11), null);
        new IllegalArgumentException();
        if (i11 == 18) {
            m26z(context);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strM49369b = AbstractC13933v.m49369b(context, i11);
        String strM49371d = AbstractC13933v.m49371d(context, i11);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) AbstractC13910m.m49335l(context.getSystemService("notification"));
        NotificationCompat.C1519d c1519dM6635B = new NotificationCompat.C1519d(context).m6657s(true).m6645g(true).m6651m(strM49369b).m6635B(new NotificationCompat.C1517b().m6627h(strM49371d));
        boolean zM61921c = AbstractC19276j.m61921c(context);
        int i13 = R.drawable.stat_sys_warning;
        if (zM61921c) {
            AbstractC13910m.m49339p(AbstractC19281o.m61933b());
            int i14 = context.getApplicationInfo().icon;
            if (i14 != 0) {
                i13 = i14;
            }
            c1519dM6635B.m6664z(i13).m6660v(2);
            if (AbstractC19276j.m61922d(context)) {
                c1519dM6635B.m6640a(AbstractC23280b.f69286a, resources.getString(AbstractC23281c.f69305o), pendingIntent);
            } else {
                c1519dM6635B.m6649k(pendingIntent);
            }
        } else {
            c1519dM6635B.m6664z(R.drawable.stat_sys_warning).m6636C(resources.getString(AbstractC23281c.f69298h)).m6639F(System.currentTimeMillis()).m6649k(pendingIntent).m6650l(strM49371d);
        }
        if (AbstractC19281o.m61936e()) {
            AbstractC13910m.m49339p(AbstractC19281o.m61936e());
            synchronized (f14e) {
                str2 = this.f16c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(AbstractC23281c.f69297g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(AbstractC22856b.m72496a("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            c1519dM6635B.m6647i(str2);
        }
        Notification notificationM6642c = c1519dM6635B.m6642c();
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            AbstractC0019g.f28b.set(false);
            i12 = 10436;
        } else {
            i12 = 39789;
        }
        notificationManager.notify(i12, notificationM6642c);
    }

    /* renamed from: v */
    public final boolean m22v(Context context, ConnectionResult connectionResult, int i11) throws Resources.NotFoundException {
        PendingIntent pendingIntentM16o;
        if (AbstractC19999b.m64260a(context) || (pendingIntentM16o = m16o(context, connectionResult)) == null) {
            return false;
        }
        m21u(context, connectionResult.m33986i(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.m34004a(context, pendingIntentM16o, i11, true), AbstractC23092e.f68470a | 134217728));
        return true;
    }

    /* renamed from: w */
    public final Dialog m23w(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(AbstractC13933v.m49370c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        m25y(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    /* renamed from: x */
    public final zabs m24x(Context context, AbstractC3172k1 abstractC3172k1) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabs zabsVar = new zabs(abstractC3172k1);
        ContextCompat.m6911o(context, zabsVar, intentFilter, 2);
        zabsVar.m34089a(context);
        if (m37l(context, "com.google.android.gms")) {
            return zabsVar;
        }
        abstractC3172k1.mo14742a();
        zabsVar.m34090b();
        return null;
    }

    /* renamed from: y */
    public final void m25y(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                C0024j.m73e5(dialog, onCancelListener).mo75d5(((FragmentActivity) activity).m9661l1(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        DialogFragmentC0011c.m7a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    /* renamed from: z */
    public final void m26z(Context context) {
        new HandlerC0025k(this, context).sendEmptyMessageDelayed(1, 120000L);
    }
}
