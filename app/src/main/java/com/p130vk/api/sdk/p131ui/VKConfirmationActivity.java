package com.p130vk.api.sdk.p131ui;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.p130vk.api.sdk.AbstractC13306c;
import com.p130vk.api.sdk.VKScheduler;
import com.p130vk.api.sdk.p131ui.VKConfirmationActivity;
import com.p130vk.api.sdk.utils.C13373j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003¨\u0006\f"}, m57991d2 = {"Lcom/vk/api/sdk/ui/VKConfirmationActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "finish", "a", "core_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class VKConfirmationActivity extends Activity {

    /* renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static boolean f39780b;

    /* renamed from: com.vk.api.sdk.ui.VKConfirmationActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: e */
        public static final void m47717e(Context context, String message) {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(message, "$message");
            Intent intentPutExtra = new Intent(context, (Class<?>) VKConfirmationActivity.class).addFlags(268435456).putExtra("key_message", message);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(context, VKConfir…tra(KEY_MESSAGE, message)");
            context.startActivity(intentPutExtra);
        }

        /* renamed from: b */
        public final boolean m47718b() {
            return VKConfirmationActivity.f39780b;
        }

        /* renamed from: c */
        public final void m47719c(boolean z11) {
            VKConfirmationActivity.f39780b = z11;
        }

        /* renamed from: d */
        public final void m47720d(final Context context, final String message) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(message, "message");
            VKScheduler.m47510e(new Runnable() { // from class: g60.j
                @Override // java.lang.Runnable
                public final void run() {
                    VKConfirmationActivity.Companion.m47717e(context, message);
                }
            }, 0L, 2, null);
        }

        public Companion() {
        }
    }

    /* renamed from: f */
    public static final void m47713f(VKConfirmationActivity this$0, DialogInterface dialogInterface, int i11) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        f39780b = true;
        this$0.finish();
    }

    /* renamed from: g */
    public static final void m47714g(VKConfirmationActivity this$0, DialogInterface dialogInterface, int i11) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        f39780b = false;
        this$0.finish();
    }

    /* renamed from: h */
    public static final void m47715h(VKConfirmationActivity this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        f39780b = false;
        this$0.finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C13373j.f39822a.m47794b();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(0, 0);
        setContentView(new FrameLayout(this));
        new AlertDialog.Builder(this, 5).setTitle(AbstractC13306c.f39639b).setMessage(getIntent().getStringExtra("key_message")).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: g60.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                VKConfirmationActivity.m47713f(this.f43663a, dialogInterface, i11);
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: g60.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                VKConfirmationActivity.m47714g(this.f43664a, dialogInterface, i11);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: g60.i
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                VKConfirmationActivity.m47715h(this.f43665a, dialogInterface);
            }
        }).show();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C13373j.f39822a.m47794b();
    }
}
