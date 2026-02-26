package ib0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import dc0.AbstractC14009a;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import nb0.C19421d;

/* renamed from: ib0.b */
/* loaded from: classes3.dex */
public class C15351b implements InterfaceC15350a {

    /* renamed from: d */
    public final Context f45416d;

    /* renamed from: a */
    public final AtomicBoolean f45413a = new AtomicBoolean(false);

    /* renamed from: b */
    public final IntentFilter f45414b = new IntentFilter("mtopsdk.extra.antiattack.result.notify.action");

    /* renamed from: c */
    public final Handler f45415c = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public final Runnable f45417e = new a();

    /* renamed from: f */
    public final BroadcastReceiver f45418f = new b();

    /* renamed from: ib0.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C15351b.this.f45413a.set(false);
            RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).failAllRequest(Mtop.instance("INNER", C15351b.this.f45416d), "", "ANDROID_SYS_API_41X_ANTI_ATTACK", "哎哟喂,被挤爆啦,请稍后重试(419)!");
        }
    }

    /* renamed from: ib0.b$b */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                try {
                    try {
                        String stringExtra = intent.getStringExtra("Result");
                        TBSdkLog.m61550h("mtopsdk.AntiAttackHandlerImpl", "[onReceive]AntiAttack result: " + stringExtra);
                        if ("success".equals(stringExtra)) {
                            RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).retryAllRequest(Mtop.instance("INNER", C15351b.this.f45416d), "");
                        } else {
                            RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).failAllRequest(Mtop.instance("INNER", C15351b.this.f45416d), "", "ANDROID_SYS_API_41X_ANTI_ATTACK", "哎哟喂,被挤爆啦,请稍后重试(419)!");
                        }
                        C15351b.this.f45415c.removeCallbacks(C15351b.this.f45417e);
                        C15351b.this.f45413a.set(false);
                        C15351b c15351b = C15351b.this;
                        c15351b.f45416d.unregisterReceiver(c15351b.f45418f);
                    } catch (Exception unused) {
                        TBSdkLog.m61546d("mtopsdk.AntiAttackHandlerImpl", "[onReceive]AntiAttack exception");
                        RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).failAllRequest(Mtop.instance("INNER", C15351b.this.f45416d), "", "ANDROID_SYS_API_41X_ANTI_ATTACK", "哎哟喂,被挤爆啦,请稍后重试(419)!");
                        C15351b.this.f45415c.removeCallbacks(C15351b.this.f45417e);
                        C15351b.this.f45413a.set(false);
                        C15351b c15351b2 = C15351b.this;
                        c15351b2.f45416d.unregisterReceiver(c15351b2.f45418f);
                    }
                } catch (Throwable th2) {
                    C15351b.this.f45415c.removeCallbacks(C15351b.this.f45417e);
                    C15351b.this.f45413a.set(false);
                    try {
                        C15351b c15351b3 = C15351b.this;
                        c15351b3.f45416d.unregisterReceiver(c15351b3.f45418f);
                    } catch (Exception unused2) {
                        TBSdkLog.m61546d("mtopsdk.AntiAttackHandlerImpl", "waiting antiattack exception");
                    }
                    throw th2;
                }
            } catch (Exception unused3) {
                TBSdkLog.m61546d("mtopsdk.AntiAttackHandlerImpl", "waiting antiattack exception");
            }
        }
    }

    public C15351b(Context context) {
        this.f45416d = context;
    }

    @Override // ib0.InterfaceC15350a
    /* renamed from: a */
    public void mo53399a(String str, String str2) {
        String string = new StringBuilder(str).toString();
        boolean zM49581g = AbstractC14009a.m49581g();
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.AntiAttackHandlerImpl", "[handle]execute new 419 Strategy,location=" + string + ", isBackground=" + zM49581g);
        }
        if (!this.f45413a.compareAndSet(false, true)) {
            TBSdkLog.m61550h("mtopsdk.AntiAttackHandlerImpl", "isHandling");
            return;
        }
        try {
            long jM62260k = C19421d.m62241o().m62260k();
            this.f45415c.postDelayed(this.f45417e, jM62260k > 0 ? jM62260k * 1000 : 20000L);
            Intent intent = new Intent();
            intent.setAction("mtopsdk.mtop.antiattack.checkcode.validate.activity_action");
            intent.setPackage(this.f45416d.getPackageName());
            intent.setFlags(268435456);
            intent.putExtra("Location", string);
            this.f45416d.startActivity(intent);
            this.f45416d.registerReceiver(this.f45418f, this.f45414b);
        } catch (Exception e11) {
            this.f45413a.set(false);
            this.f45415c.removeCallbacks(this.f45417e);
            RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).failAllRequest(Mtop.instance("INNER", this.f45416d), "", "ANDROID_SYS_API_41X_ANTI_ATTACK", "哎哟喂,被挤爆啦,请稍后重试(419)!");
            TBSdkLog.m61562t("mtopsdk.AntiAttackHandlerImpl", "[handle] execute new 419 Strategy error.", e11);
        }
    }
}
