package ru.mail.libverify.notifications;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import gf0.AbstractC14829c;
import gf0.AbstractC14830d;
import gf0.AbstractC14832f;
import gf0.AbstractC14835i;
import lf0.AbstractC18921a;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import zf0.C23405d;

/* loaded from: classes6.dex */
public class SmsMessagesActivity extends AbstractActivityC21212m {

    /* renamed from: G */
    public String f62986G;

    /* renamed from: ru.mail.libverify.notifications.SmsMessagesActivity$a */
    public class C21199a implements AdapterView.OnItemLongClickListener {
        public C21199a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public final boolean onItemLongClick(AdapterView adapterView, View view, int i11, long j11) {
            VerificationApi.InterfaceC21042n interfaceC21042n = (VerificationApi.InterfaceC21042n) adapterView.getItemAtPosition(i11);
            SmsMessagesActivity smsMessagesActivity = SmsMessagesActivity.this;
            AbstractC21214o.m68224c(smsMessagesActivity, smsMessagesActivity.f62986G, interfaceC21042n.getId()).show();
            return true;
        }
    }

    @Override // ru.mail.libverify.notifications.AbstractActivityC21212m, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        long longExtra = intent.getLongExtra("dialog_id", -1L);
        if (longExtra < 0) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("dialog_name");
        this.f62986G = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
            return;
        }
        setTheme(AbstractC14835i.f43866a);
        AbstractC21214o.m68227f(this, AbstractC14829c.f43811a, this.f62986G, true, true);
        setContentView(AbstractC14832f.f43832c);
        ListView listView = (ListView) findViewById(AbstractC14830d.f43818f);
        if (listView == null) {
            finish();
            return;
        }
        C23405d c23405d = new C23405d(this, AbstractC21064g.m67480e(this), longExtra, AbstractC14832f.f43834e);
        listView.setOnItemLongClickListener(new C21199a());
        m68218l2(listView, c23405d);
        AbstractC18921a.m60820c(this, AbstractC21235e.m68295a(EnumC21234a.UI_NOTIFICATION_HISTORY_OPENED, this.f62986G));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != AbstractC14830d.f43814b) {
            return super.onOptionsItemSelected(menuItem);
        }
        AbstractC21214o.m68223b(this, this.f62986G).show();
        return true;
    }
}
