package p832zz;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.C1390g0;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.zzd;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.Constants;
import i10.AbstractC15274l;
import i10.C15270j;
import i10.InterfaceC15256c;
import i10.InterfaceC15260e;
import i10.InterfaceC15268i;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p315j$.util.Objects;
import z00.AbstractC23289a;

/* renamed from: zz.a */
/* loaded from: classes.dex */
public class C23459a {

    /* renamed from: h */
    public static int f69899h;

    /* renamed from: i */
    public static PendingIntent f69900i;

    /* renamed from: j */
    public static final Executor f69901j = new Executor() { // from class: zz.c0
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* renamed from: k */
    public static final Pattern f69902k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b */
    public final Context f69904b;

    /* renamed from: c */
    public final C23460a0 f69905c;

    /* renamed from: d */
    public final ScheduledExecutorService f69906d;

    /* renamed from: f */
    public Messenger f69908f;

    /* renamed from: g */
    public zzd f69909g;

    /* renamed from: a */
    public final C1390g0 f69903a = new C1390g0();

    /* renamed from: e */
    public final Messenger f69907e = new Messenger(new HandlerC23469g(this, Looper.getMainLooper()));

    public C23459a(Context context) {
        this.f69904b = context;
        this.f69905c = new C23460a0(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f69906d = scheduledThreadPoolExecutor;
    }

    /* renamed from: e */
    public static /* synthetic */ Task m74229e(Bundle bundle) {
        return m74233m(bundle) ? AbstractC15274l.m53186e(null) : AbstractC15274l.m53186e(bundle);
    }

    /* renamed from: g */
    public static /* bridge */ /* synthetic */ void m74230g(C23459a c23459a, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new C23471i());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zzd) {
                        c23459a.f69909g = (zzd) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        c23459a.f69908f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        "Unexpected response action: ".concat(String.valueOf(action));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = f69902k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            "Unexpected response string: ".concat(stringExtra);
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        c23459a.m74241l(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras()));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    "Received InstanceID error ".concat(stringExtra2);
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (c23459a.f69903a) {
                        for (int i11 = 0; i11 < c23459a.f69903a.size(); i11++) {
                            try {
                                c23459a.m74241l((String) c23459a.f69903a.m5518f(i11), intent2.getExtras());
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    "Unexpected structured response ".concat(stringExtra2);
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                    strSubstring = strSubstring.substring(1);
                }
                c23459a.m74241l(str, intent2.putExtra("error", strSubstring).getExtras());
            }
        }
    }

    /* renamed from: j */
    public static synchronized String m74231j() {
        int i11;
        i11 = f69899h;
        f69899h = i11 + 1;
        return Integer.toString(i11);
    }

    /* renamed from: k */
    public static synchronized void m74232k(Context context, Intent intent) {
        try {
            if (f69900i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f69900i = PendingIntent.getBroadcast(context, 0, intent2, AbstractC23289a.f69333a);
            }
            intent.putExtra("app", f69900i);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: m */
    public static boolean m74233m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    /* renamed from: a */
    public Task m74234a() {
        return this.f69905c.m74242a() >= 241100000 ? C23488z.m74257b(this.f69904b).m74260d(5, Bundle.EMPTY).mo37725i(f69901j, new InterfaceC15256c() { // from class: zz.d
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                Intent intent = (Intent) ((Bundle) task.mo37729m()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
            }
        }) : AbstractC15274l.m53185d(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    /* renamed from: b */
    public Task m74235b(CloudMessage cloudMessage) {
        if (this.f69905c.m74242a() < 233700000) {
            return AbstractC15274l.m53185d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString(Constants.MessagePayloadKeys.MSGID, cloudMessage.getMessageId());
        Integer numM33976k = cloudMessage.m33976k();
        if (numM33976k != null) {
            bundle.putInt(Constants.MessagePayloadKeys.PRODUCT_ID, numM33976k.intValue());
        }
        return C23488z.m74257b(this.f69904b).m74259c(3, bundle);
    }

    /* renamed from: c */
    public Task m74236c(final Bundle bundle) {
        return this.f69905c.m74242a() < 12000000 ? this.f69905c.m74243b() != 0 ? m74240i(bundle).mo37727k(f69901j, new InterfaceC15256c() { // from class: zz.d0
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                return this.f69917a.m74238f(bundle, task);
            }
        }) : AbstractC15274l.m53185d(new IOException("MISSING_INSTANCEID_SERVICE")) : C23488z.m74257b(this.f69904b).m74260d(1, bundle).mo37725i(f69901j, new InterfaceC15256c() { // from class: zz.c
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) throws IOException {
                if (task.mo37733q()) {
                    return (Bundle) task.mo37729m();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    "Error making request: ".concat(String.valueOf(task.mo37728l()));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.mo37728l());
            }
        });
    }

    /* renamed from: d */
    public Task m74237d(boolean z11) {
        if (this.f69905c.m74242a() < 241100000) {
            return AbstractC15274l.m53185d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z11);
        return C23488z.m74257b(this.f69904b).m74259c(4, bundle);
    }

    /* renamed from: f */
    public final /* synthetic */ Task m74238f(Bundle bundle, Task task) {
        return (task.mo37733q() && m74233m((Bundle) task.mo37729m())) ? m74240i(bundle).mo37735s(f69901j, new InterfaceC15268i() { // from class: zz.b0
            @Override // i10.InterfaceC15268i
            public final Task then(Object obj) {
                return C23459a.m74229e((Bundle) obj);
            }
        }) : task;
    }

    /* renamed from: h */
    public final /* synthetic */ void m74239h(String str, ScheduledFuture scheduledFuture, Task task) {
        synchronized (this.f69903a) {
            this.f69903a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    /* renamed from: i */
    public final Task m74240i(Bundle bundle) throws RemoteException {
        final String strM74231j = m74231j();
        final C15270j c15270j = new C15270j();
        synchronized (this.f69903a) {
            this.f69903a.put(strM74231j, c15270j);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f69905c.m74243b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        m74232k(this.f69904b, intent);
        intent.putExtra("kid", "|ID|" + strM74231j + "|");
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.f69907e);
        if (this.f69908f != null || this.f69909g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f69908f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f69909g.m33983b(messageObtain);
                }
            } catch (RemoteException unused) {
                Log.isLoggable("Rpc", 3);
            }
        } else if (this.f69905c.m74243b() == 2) {
            this.f69904b.sendBroadcast(intent);
        } else {
            this.f69904b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f69906d.schedule(new Runnable() { // from class: zz.e
            @Override // java.lang.Runnable
            public final void run() {
                c15270j.m53170d(new IOException("TIMEOUT"));
            }
        }, 30L, TimeUnit.SECONDS);
        c15270j.m53167a().mo37720d(f69901j, new InterfaceC15260e() { // from class: zz.f
            @Override // i10.InterfaceC15260e
            public final void onComplete(Task task) {
                this.f69920a.m74239h(strM74231j, scheduledFutureSchedule, task);
            }
        });
        return c15270j.m53167a();
    }

    /* renamed from: l */
    public final void m74241l(String str, Bundle bundle) {
        synchronized (this.f69903a) {
            try {
                C15270j c15270j = (C15270j) this.f69903a.remove(str);
                if (c15270j == null) {
                    return;
                }
                c15270j.m53169c(bundle);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
