package com.aliexpress.module.suggestion;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.C1707u0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.aliexpress.component.photopicker.C7897a;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.suggestion.AbstractC8093a;
import com.aliexpress.module.suggestion.AbstractC8097b;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.ArrayList;
import java.util.List;
import p436nq.C19494a;
import p436nq.InterfaceC19498e;
import p563rq.AbstractC20861f;
import p564rr.AbstractC20864a;
import p686vt.AbstractC22579f;
import p686vt.AbstractC22580g;
import p686vt.C22582i;
import p686vt.C22584k;
import p686vt.C22586m;
import p686vt.C22587n;
import rd0.AbstractC20765e;

/* loaded from: classes4.dex */
public class SuggestionActivity extends AEBasicActivity implements AbstractC8097b.c, AbstractC8093a.c, InterfaceC19498e {
    @Override // com.aliexpress.module.suggestion.AbstractC8093a.c
    /* renamed from: C */
    public void mo30358C(List list) {
        m30360K2(0, list, list == null ? 0 : list.size());
    }

    @Override // p436nq.InterfaceC19498e
    /* renamed from: F0 */
    public void mo29591F0(int i11, ArrayList arrayList, int i12) {
        AbstractC8190i.m30867e("SuggestionActivity", "onSwitchTakePhoto", new Object[0]);
        ActionBar actionBarM1334T1 = m1334T1();
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1299y(AbstractC20861f.f61788z);
        }
        m9661l1().m9779l1();
        m30360K2(0, arrayList, i12);
    }

    /* renamed from: J2 */
    public final void m30359J2(int i11, List list, int i12) {
        FragmentManager fragmentManagerM9661l1 = m9661l1();
        C19494a c19494a = new C19494a();
        c19494a.m62469A5(i11, list, i12);
        AbstractC20864a.m66740a(fragmentManagerM9661l1, "SgContainnerFragment", c19494a, AbstractC22579f.f67130c, "AlbumFragmentTag", "AlbumFragmentName", false);
    }

    /* renamed from: K2 */
    public final void m30360K2(int i11, List list, int i12) {
        FragmentManager fragmentManagerM9661l1 = m9661l1();
        C7897a c7897a = new C7897a();
        c7897a.m29644R5(i11, list, i12);
        AbstractC20864a.m66740a(fragmentManagerM9661l1, "SgContainnerFragment", c7897a, AbstractC22579f.f67130c, "TakePhotoFragmentTag", "TakePhotoFragmentName", false);
    }

    @Override // p436nq.InterfaceC19498e
    /* renamed from: P0 */
    public void mo29595P0() {
        AbstractC8190i.m30867e("SuggestionActivity", "onBack", new Object[0]);
        ActionBar actionBarM1334T1 = m1334T1();
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1299y(AbstractC20861f.f61788z);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "AppSuggestion";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "AppSuggestion";
    }

    @Override // p436nq.InterfaceC19498e
    /* renamed from: i0 */
    public void mo29597i0(int i11, ArrayList arrayList, int i12) {
        AbstractC8190i.m30867e("SuggestionActivity", "onSwitchChoosePhoto", new Object[0]);
        ActionBar actionBarM1334T1 = m1334T1();
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1299y(AbstractC20861f.f61788z);
        }
        m9661l1().m9779l1();
        m30359J2(0, arrayList, i12);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        ActionBar actionBarM1334T1 = m1334T1();
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1299y(AbstractC20861f.f61788z);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC22580g.f67148a);
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("show_which_suggestion_item", 0);
        String stringExtra = intent.getStringExtra("special_suggestion_hint_text");
        FragmentManager fragmentManagerM9661l1 = m9661l1();
        FragmentManager.m9679d0(true);
        Fragment fragmentM9792q0 = fragmentManagerM9661l1.m9792q0("SgContainnerFragment");
        if (fragmentM9792q0 instanceof C22584k) {
            ((C22584k) fragmentM9792q0).m72940Y4(bundle);
        } else {
            fragmentManagerM9661l1.m9794r().m10025q(AbstractC22579f.f67130c, C22584k.m71967h5(intExtra, stringExtra), "SgContainnerFragment").mo9919h();
        }
        AbstractC20765e.m66493b(findViewById(AbstractC22579f.f67143p), findViewById(AbstractC22579f.f67146s), findViewById(AbstractC22579f.f67130c));
        Window window = getWindow();
        new C1707u0(window, window.getDecorView()).m7710e(false);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // p436nq.InterfaceC19498e
    /* renamed from: q0 */
    public void mo29599q0(int i11, ArrayList arrayList) {
        if (m29846m2()) {
            AbstractC8190i.m30867e("SuggestionActivity", "onSavePhoto", new Object[0]);
            ActionBar actionBarM1334T1 = m1334T1();
            if (actionBarM1334T1 != null) {
                actionBarM1334T1.mo1299y(AbstractC20861f.f61788z);
            }
            FragmentManager fragmentManagerM9661l1 = m9661l1();
            C22582i c22582i = (C22582i) fragmentManagerM9661l1.m9792q0("SgAppBugFragment");
            if (c22582i != null) {
                c22582i.m30368v5(arrayList);
            }
            C22587n c22587n = (C22587n) fragmentManagerM9661l1.m9792q0("SgUserGroupFragment");
            if (c22587n != null) {
                c22587n.m30368v5(arrayList);
            }
            fragmentManagerM9661l1.m9779l1();
        }
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8093a.c
    /* renamed from: w */
    public void mo30361w(List list) {
        m30359J2(0, list, list == null ? 0 : list.size());
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity
    /* renamed from: w2 */
    public String mo29838w2() {
        return getResources().getString(AbstractC20861f.f61788z);
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b.c
    /* renamed from: z */
    public void mo30362z() {
        try {
            FragmentManager fragmentManagerM9661l1 = m9661l1();
            fragmentManagerM9661l1.m9794r().m10025q(AbstractC22579f.f67130c, C22586m.m71978c5(), "SgContainnerFragment").mo9919h();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SuggestionActivity", e11, new Object[0]);
        }
    }
}
