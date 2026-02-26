package com.aliexpress.aer.debug.mixerAbTests;

import android.content.DialogInterface;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.view.AbstractC2180w;
import com.aliexpress.aer.debug.mixerAbTests.C5352u;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;

/* loaded from: classes4.dex */
public final class MixerABTestsActivity$initAbTestsList$listener$1 implements C5352u.c {

    /* renamed from: a */
    public final /* synthetic */ MixerABTestsActivity f18389a;

    public MixerABTestsActivity$initAbTestsList$listener$1(MixerABTestsActivity mixerABTestsActivity) {
        this.f18389a = mixerABTestsActivity;
    }

    /* renamed from: h */
    public static final void m21651h(MixerABTestsActivity mixerABTestsActivity, MixerAbTest mixerAbTest, DialogInterface dialogInterface, int i11) {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(mixerABTestsActivity), null, null, new MixerABTestsActivity$initAbTestsList$listener$1$deleteAbTest$1$1(mixerABTestsActivity, mixerAbTest, null), 3, null);
        dialogInterface.dismiss();
    }

    /* renamed from: i */
    public static final void m21652i(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.C5352u.c
    /* renamed from: a */
    public void mo21653a(MixerAbTest abTest) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        this.f18389a.m21645O2(abTest);
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.C5352u.c
    /* renamed from: b */
    public void mo21654b(MixerAbTest abTest, boolean z11) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f18389a), null, null, new C5317x49706968(this.f18389a, abTest, z11, null), 3, null);
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.C5352u.c
    /* renamed from: c */
    public void mo21655c(MixerAbTest abTest) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        this.f18389a.m21647U2(abTest);
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.C5352u.c
    /* renamed from: d */
    public void mo21656d(final MixerAbTest abTest) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        DialogInterfaceC0516c.a aVarM1534t = new DialogInterfaceC0516c.a(this.f18389a).m1518d(false).m1534t("Remove item " + abTest.getAlias() + WVUtils.URL_DATA_CHAR);
        final MixerABTestsActivity mixerABTestsActivity = this.f18389a;
        aVarM1534t.m1531q("DELETE", new DialogInterface.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MixerABTestsActivity$initAbTestsList$listener$1.m21651h(mixerABTestsActivity, abTest, dialogInterface, i11);
            }
        }).m1526l("Cancel", new DialogInterface.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MixerABTestsActivity$initAbTestsList$listener$1.m21652i(dialogInterface, i11);
            }
        }).m1515a().show();
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.C5352u.c
    /* renamed from: e */
    public void mo21657e(MixerAbTest abTest) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        this.f18389a.m21646Q2(abTest);
    }
}
