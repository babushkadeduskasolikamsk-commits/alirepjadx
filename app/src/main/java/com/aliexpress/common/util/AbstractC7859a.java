package com.aliexpress.common.util;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.DialogInterfaceC0516c;
import com.aliexpress.service.utils.AbstractC8183b;
import java.util.Arrays;
import su.AbstractC21602a;

/* renamed from: com.aliexpress.common.util.a */
/* loaded from: classes4.dex */
public abstract class AbstractC7859a extends AbstractC21602a {

    /* renamed from: com.aliexpress.common.util.a$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f23981a;

        /* renamed from: b */
        public final /* synthetic */ boolean f23982b;

        /* renamed from: c */
        public final /* synthetic */ Activity f23983c;

        /* renamed from: d */
        public final /* synthetic */ int f23984d;

        /* renamed from: e */
        public final /* synthetic */ Object f23985e;

        /* renamed from: f */
        public final /* synthetic */ String[] f23986f;

        public a(boolean z11, boolean z12, Activity activity, int i11, Object obj, String[] strArr) {
            this.f23981a = z11;
            this.f23982b = z12;
            this.f23983c = activity;
            this.f23984d = i11;
            this.f23985e = obj;
            this.f23986f = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (this.f23981a || this.f23982b) {
                AbstractC21602a.m69282b(this.f23985e, this.f23986f, this.f23984d);
                return;
            }
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", AbstractC8183b.m30849b(this.f23983c), null));
            this.f23983c.startActivityForResult(intent, this.f23984d);
        }
    }

    /* renamed from: com.aliexpress.common.util.a$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AbstractC21602a.b f23987a;

        /* renamed from: b */
        public final /* synthetic */ int f23988b;

        /* renamed from: c */
        public final /* synthetic */ String[] f23989c;

        public b(AbstractC21602a.b bVar, int i11, String[] strArr) {
            this.f23987a = bVar;
            this.f23988b = i11;
            this.f23989c = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f23987a.mo17657L(this.f23988b, Arrays.asList(this.f23989c));
        }
    }

    /* renamed from: l */
    public static void m29428l(Object obj, boolean z11, boolean z12, String str, int i11, int i12, int i13, String... strArr) {
        AbstractC21602a.m69281a(obj);
        AbstractC21602a.b bVar = (AbstractC21602a.b) obj;
        boolean z13 = false;
        for (String str2 : strArr) {
            z13 = z13 || AbstractC21602a.m69290j(obj, str2);
        }
        Activity activityM69283c = AbstractC21602a.m69283c(obj);
        if (activityM69283c == null) {
            return;
        }
        DialogInterfaceC0516c.a aVarM1530p = new DialogInterfaceC0516c.a(activityM69283c).m1524j(str).m1518d(!z12).m1530p(i11, new a(z13, z11, activityM69283c, i13, obj, strArr));
        if (!z12) {
            aVarM1530p.m1525k(i12, new b(bVar, i13, strArr));
        }
        aVarM1530p.m1515a().show();
    }

    /* renamed from: m */
    public static void m29429m(Object obj, boolean z11, boolean z12, String str, int i11, String... strArr) {
        m29428l(obj, z11, z12, str, R.string.ok, R.string.cancel, i11, strArr);
    }
}
