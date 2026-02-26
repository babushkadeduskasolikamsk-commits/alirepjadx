package ru.mail.libverify.notifications;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.appcompat.app.ActionBar;
import gf0.AbstractC14834h;
import p378l0.AbstractC18815a;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.p574i.AbstractActivityC21143a;

/* renamed from: ru.mail.libverify.notifications.o */
/* loaded from: classes6.dex */
public abstract class AbstractC21214o {

    /* renamed from: a */
    public static final int[] f63010a = {Color.parseColor("#F44336"), Color.parseColor("#E91E63"), Color.parseColor("#9C27B0"), Color.parseColor("#673AB7"), Color.parseColor("#3F51B5"), Color.parseColor("#2196F3"), Color.parseColor("#03A9F4"), Color.parseColor("#03A9F4"), Color.parseColor("#00BCD4"), Color.parseColor("#009688"), Color.parseColor("#4CAF50"), Color.parseColor("#8BC34A"), Color.parseColor("#CDDC39"), Color.parseColor("#43A047"), Color.parseColor("#5C6BC0"), Color.parseColor("#00695C"), Color.parseColor("#C2185B"), Color.parseColor("#795548"), Color.parseColor("#9E9E9E"), Color.parseColor("#607D8B")};

    /* renamed from: ru.mail.libverify.notifications.o$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f63011a;

        /* renamed from: b */
        public final /* synthetic */ String f63012b;

        public a(Context context, String str) {
            this.f63011a = context;
            this.f63012b = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i11) {
            AbstractC21064g.m67480e(this.f63011a).mo67383b(this.f63012b, null);
        }
    }

    /* renamed from: ru.mail.libverify.notifications.o$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f63013a;

        /* renamed from: b */
        public final /* synthetic */ String f63014b;

        /* renamed from: c */
        public final /* synthetic */ long f63015c;

        public b(Context context, String str, long j11) {
            this.f63013a = context;
            this.f63014b = str;
            this.f63015c = j11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i11) {
            AbstractC21064g.m67480e(this.f63013a).mo67388g(this.f63014b, null, this.f63015c);
        }
    }

    /* renamed from: a */
    public static int m68222a(String str) {
        char cCharAt = str.charAt(0);
        int[] iArr = f63010a;
        return iArr[cCharAt % iArr.length];
    }

    /* renamed from: b */
    public static AlertDialog m68223b(Context context, String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(String.format(context.getResources().getString(AbstractC14834h.f43861v), str));
        builder.setPositiveButton(context.getString(AbstractC14834h.f43859t), new a(context, str));
        builder.setNegativeButton(context.getString(AbstractC14834h.f43856q), (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterfaceOnShowListenerC21216q(alertDialogCreate, context));
        return alertDialogCreate;
    }

    /* renamed from: c */
    public static AlertDialog m68224c(Context context, String str, long j11) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(String.format(context.getResources().getString(AbstractC14834h.f43862w), str));
        builder.setPositiveButton(context.getString(AbstractC14834h.f43859t), new b(context, str, j11));
        builder.setNegativeButton(context.getString(AbstractC14834h.f43856q), (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterfaceOnShowListenerC21216q(alertDialogCreate, context));
        return alertDialogCreate;
    }

    /* renamed from: d */
    public static AlertDialog m68225d(SmsDialogsActivity smsDialogsActivity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(smsDialogsActivity);
        builder.setTitle(smsDialogsActivity.getResources().getString(AbstractC14834h.f43860u));
        builder.setPositiveButton(smsDialogsActivity.getString(AbstractC14834h.f43859t), new DialogInterfaceOnClickListenerC21215p(smsDialogsActivity));
        builder.setNegativeButton(smsDialogsActivity.getString(AbstractC14834h.f43856q), (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterfaceOnShowListenerC21216q(alertDialogCreate, smsDialogsActivity));
        return alertDialogCreate;
    }

    /* renamed from: e */
    public static void m68226e(RelativeLayout relativeLayout, Drawable drawable) {
        relativeLayout.setBackground(drawable);
    }

    /* renamed from: f */
    public static void m68227f(AbstractActivityC21143a abstractActivityC21143a, int i11, String str, boolean z11, boolean z12) {
        int iM68222a;
        abstractActivityC21143a.setTitle(str);
        if (z11) {
            iM68222a = m68222a(str);
        } else {
            TypedValue typedValue = new TypedValue();
            abstractActivityC21143a.getTheme().resolveAttribute(AbstractC18815a.f54481v, typedValue, true);
            iM68222a = typedValue.data;
        }
        ActionBar actionBarM1334T1 = abstractActivityC21143a.m1334T1();
        C21204e c21204e = actionBarM1334T1 == null ? null : new C21204e(actionBarM1334T1);
        if (c21204e != null) {
            c21204e.m68208b(new ColorDrawable(iM68222a));
            if (z12) {
                c21204e.m68207a();
            }
        }
        Window window = abstractActivityC21143a.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(iM68222a);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(abstractActivityC21143a.getResources(), i11);
        abstractActivityC21143a.setTaskDescription(new ActivityManager.TaskDescription(str, bitmapDecodeResource, iM68222a));
        bitmapDecodeResource.recycle();
    }
}
