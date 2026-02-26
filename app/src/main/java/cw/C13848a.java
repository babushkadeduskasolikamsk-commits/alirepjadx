package cw;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import aw.InterfaceC3103a;
import bw.C3456a;
import bw.C3457b;
import bw.C3458c;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.authorize.p114ui.AwemeWebAuthorizeActivity;
import com.bytedance.sdk.open.aweme.authorize.p114ui.TikTokWebAuthorizeActivity;
import java.util.HashMap;
import java.util.Map;
import p169dw.C14090c;
import p169dw.C14091d;
import p722wv.InterfaceC22837a;
import p722wv.InterfaceC22838b;
import p759xv.C23041a;
import p794yv.C23263a;
import p829zv.InterfaceC23449b;

/* renamed from: cw.a */
/* loaded from: classes4.dex */
public class C13848a implements InterfaceC22838b {

    /* renamed from: a */
    public Context f41186a;

    /* renamed from: b */
    public final InterfaceC23449b[] f41187b;

    /* renamed from: c */
    public final InterfaceC23449b[] f41188c;

    /* renamed from: d */
    public Map f41189d;

    /* renamed from: e */
    public C14091d f41190e;

    /* renamed from: f */
    public C23041a f41191f;

    /* renamed from: g */
    public int f41192g;

    public C13848a(Context context, C23041a c23041a, C14091d c14091d, int i11) {
        HashMap map = new HashMap(2);
        this.f41189d = map;
        this.f41186a = context;
        this.f41190e = c14091d;
        this.f41191f = c23041a;
        map.put(1, new C23263a());
        this.f41189d.put(2, new C14090c());
        this.f41187b = new InterfaceC23449b[]{new C3457b(context), new C3458c(context)};
        this.f41188c = new InterfaceC23449b[]{new C3457b(context), new C3458c(context)};
        this.f41192g = i11;
    }

    @Override // p722wv.InterfaceC22838b
    /* renamed from: a */
    public boolean mo49133a(Intent intent, InterfaceC22837a interfaceC22837a) {
        if (interfaceC22837a == null) {
            return false;
        }
        if (intent == null) {
            interfaceC22837a.mo18886a0(intent);
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            interfaceC22837a.mo18886a0(intent);
            return false;
        }
        int i11 = extras.getInt("_bytedance_params_type");
        if (i11 == 0) {
            i11 = extras.getInt("_aweme_open_sdk_params_type");
        }
        return (i11 == 1 || i11 == 2) ? ((InterfaceC3103a) this.f41189d.get(1)).mo14460a(i11, extras, interfaceC22837a) : (i11 == 3 || i11 == 4) ? ((InterfaceC3103a) this.f41189d.get(2)).mo14460a(i11, extras, interfaceC22837a) : ((InterfaceC3103a) this.f41189d.get(1)).mo14460a(i11, extras, interfaceC22837a);
    }

    @Override // p722wv.InterfaceC22838b
    /* renamed from: b */
    public boolean mo49134b(Authorization.Request request) {
        InterfaceC23449b interfaceC23449bM49135c;
        int i11 = this.f41192g;
        if (i11 == 1) {
            interfaceC23449bM49135c = new C3456a(this.f41186a);
            if (!interfaceC23449bM49135c.mo74197b()) {
                interfaceC23449bM49135c = null;
            }
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException("We only support AWEME And TIKTOK for authorization.");
            }
            interfaceC23449bM49135c = m49135c(0);
        }
        if (interfaceC23449bM49135c == null || !this.f41191f.m72962a(request, interfaceC23449bM49135c.getPackageName(), interfaceC23449bM49135c.mo74196a(), "tiktokapi.TikTokEntryActivity")) {
            return m49136d(request);
        }
        return true;
    }

    /* renamed from: c */
    public final InterfaceC23449b m49135c(int i11) {
        int i12 = 0;
        if (i11 == 0) {
            InterfaceC23449b[] interfaceC23449bArr = this.f41187b;
            int length = interfaceC23449bArr.length;
            while (i12 < length) {
                InterfaceC23449b interfaceC23449b = interfaceC23449bArr[i12];
                if (interfaceC23449b.mo74197b()) {
                    return interfaceC23449b;
                }
                i12++;
            }
            return null;
        }
        if (i11 != 1) {
            return null;
        }
        InterfaceC23449b[] interfaceC23449bArr2 = this.f41188c;
        int length2 = interfaceC23449bArr2.length;
        while (i12 < length2) {
            InterfaceC23449b interfaceC23449b2 = interfaceC23449bArr2[i12];
            if (interfaceC23449b2.mo74198c()) {
                return interfaceC23449b2;
            }
            i12++;
        }
        return null;
    }

    /* renamed from: d */
    public final boolean m49136d(Authorization.Request request) {
        int i11 = this.f41192g;
        if (i11 == 2) {
            return this.f41191f.m72963b(TikTokWebAuthorizeActivity.class, request);
        }
        if (i11 == 1) {
            return this.f41191f.m72963b(AwemeWebAuthorizeActivity.class, request);
        }
        throw new IllegalArgumentException("We only support AWEME And TIKTOK for authorization.");
    }
}
