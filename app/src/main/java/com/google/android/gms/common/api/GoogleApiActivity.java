package com.google.android.gms.common.api;

import a00.C0013d;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import b00.C3150f;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepName;
import d00.AbstractC13910m;

@KeepName
/* loaded from: classes5.dex */
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* renamed from: a */
    public int f28129a = 0;

    /* renamed from: a */
    public static Intent m34004a(Context context, PendingIntent pendingIntent, int i11, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", pendingIntent);
        intent.putExtra("failing_client_id", i11);
        intent.putExtra("notify_manager", z11);
        return intent;
    }

    /* renamed from: b */
    public final void m34005b() throws IntentSender.SendIntentException {
        GoogleApiActivity googleApiActivity;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            Log.e("GoogleApiActivity", "Activity started without extras");
            finish();
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
        Integer num = (Integer) extras.get("error_code");
        if (pendingIntent == null && num == null) {
            Log.e("GoogleApiActivity", "Activity started without resolution");
            finish();
            return;
        }
        if (pendingIntent == null) {
            C0013d.m8p().m17q(this, ((Integer) AbstractC13910m.m49335l(num)).intValue(), 2, this);
            this.f28129a = 1;
            return;
        }
        try {
            googleApiActivity = this;
        } catch (ActivityNotFoundException e11) {
            e = e11;
            googleApiActivity = this;
        } catch (IntentSender.SendIntentException e12) {
            e = e12;
        }
        try {
            googleApiActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
            googleApiActivity.f28129a = 1;
        } catch (ActivityNotFoundException e13) {
            e = e13;
            if (extras.getBoolean("notify_manager", true)) {
                C3150f.m14674n(this).m14675A(new ConnectionResult(22, null), getIntent().getIntExtra("failing_client_id", -1));
            } else {
                String string = pendingIntent.toString();
                StringBuilder sb2 = new StringBuilder(string.length() + 36);
                sb2.append("Activity not found while launching ");
                sb2.append(string);
                sb2.append(".");
                String string2 = sb2.toString();
                if (Build.FINGERPRINT.contains("generic")) {
                    string2 = string2.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
                }
                Log.e("GoogleApiActivity", string2, e);
            }
            googleApiActivity.f28129a = 1;
            finish();
        } catch (IntentSender.SendIntentException e14) {
            e = e14;
            Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f28129a = 0;
            setResult(i12, intent);
            if (booleanExtra) {
                C3150f c3150fM14674n = C3150f.m14674n(this);
                if (i12 == -1) {
                    c3150fM14674n.m14696t();
                } else if (i12 == 0) {
                    c3150fM14674n.m14675A(new ConnectionResult(13, null), getIntent().getIntExtra("failing_client_id", -1));
                }
            }
        } else if (i11 == 2) {
            this.f28129a = 0;
            setResult(i12, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f28129a = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws IntentSender.SendIntentException {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f28129a = bundle.getInt("resolution");
        }
        if (this.f28129a != 1) {
            m34005b();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f28129a);
        super.onSaveInstanceState(bundle);
    }
}
