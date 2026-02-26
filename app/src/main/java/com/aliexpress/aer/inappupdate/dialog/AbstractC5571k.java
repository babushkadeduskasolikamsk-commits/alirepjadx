package com.aliexpress.aer.inappupdate.dialog;

import com.aliexpress.aer.install.source.service.InstallSource;
import com.google.android.play.core.appupdate.C11124a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.inappupdate.dialog.k */
/* loaded from: classes4.dex */
public abstract class AbstractC5571k {

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.k$c */
    public static final class c extends AbstractC5571k {

        /* renamed from: a */
        public final C11124a f19021a;

        /* renamed from: b */
        public final int f19022b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C11124a updateInfo, int i11) {
            super(null);
            Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
            this.f19021a = updateInfo;
            this.f19022b = i11;
        }

        /* renamed from: c */
        public final int m22406c() {
            return this.f19022b;
        }

        /* renamed from: d */
        public final C11124a m22407d() {
            return this.f19021a;
        }
    }

    public /* synthetic */ AbstractC5571k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC5571k() {
    }

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.k$a */
    public static final class a extends AbstractC5571k implements InterfaceC5570j {

        /* renamed from: a */
        public final String f19017a;

        /* renamed from: b */
        public final String f19018b;

        public /* synthetic */ a(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "https://appgallery.cloud.huawei.com/marketshare/app/C104361259" : str, (i11 & 2) != 0 ? InstallSource.HUAWEI.getPackageName() : str2);
        }

        @Override // com.aliexpress.aer.inappupdate.dialog.InterfaceC5570j
        /* renamed from: a */
        public String mo22404a() {
            return this.f19018b;
        }

        @Override // com.aliexpress.aer.inappupdate.dialog.InterfaceC5570j
        /* renamed from: b */
        public String mo22405b() {
            return this.f19017a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String link, String storePackageName) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(storePackageName, "storePackageName");
            this.f19017a = link;
            this.f19018b = storePackageName;
        }
    }

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.k$b */
    public static final class b extends AbstractC5571k implements InterfaceC5570j {

        /* renamed from: a */
        public final String f19019a;

        /* renamed from: b */
        public final String f19020b;

        public /* synthetic */ b(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "mimarket://details?id=ru.aliexpress.buyer&back=true" : str, (i11 & 2) != 0 ? InstallSource.XIAOMI.getPackageName() : str2);
        }

        @Override // com.aliexpress.aer.inappupdate.dialog.InterfaceC5570j
        /* renamed from: a */
        public String mo22404a() {
            return this.f19020b;
        }

        @Override // com.aliexpress.aer.inappupdate.dialog.InterfaceC5570j
        /* renamed from: b */
        public String mo22405b() {
            return this.f19019a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String link, String storePackageName) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(storePackageName, "storePackageName");
            this.f19019a = link;
            this.f19020b = storePackageName;
        }
    }

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.k$d */
    public static final class d extends AbstractC5571k implements InterfaceC5570j {

        /* renamed from: a */
        public final String f19023a;

        /* renamed from: b */
        public final String f19024b;

        public /* synthetic */ d(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "https://play.google.com/store/apps/details?id=ru.aliexpress.buyer" : str, (i11 & 2) != 0 ? InstallSource.OTHER.getPackageName() : str2);
        }

        @Override // com.aliexpress.aer.inappupdate.dialog.InterfaceC5570j
        /* renamed from: a */
        public String mo22404a() {
            return this.f19024b;
        }

        @Override // com.aliexpress.aer.inappupdate.dialog.InterfaceC5570j
        /* renamed from: b */
        public String mo22405b() {
            return this.f19023a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String link, String storePackageName) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(storePackageName, "storePackageName");
            this.f19023a = link;
            this.f19024b = storePackageName;
        }
    }
}
