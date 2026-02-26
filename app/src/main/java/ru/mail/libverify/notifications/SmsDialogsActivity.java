package ru.mail.libverify.notifications;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import gf0.AbstractC14829c;
import gf0.AbstractC14830d;
import gf0.AbstractC14832f;
import gf0.AbstractC14834h;
import lf0.AbstractC18921a;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import zf0.C23403b;

/* loaded from: classes6.dex */
public class SmsDialogsActivity extends AbstractActivityC21212m {

    /* renamed from: G */
    public static final /* synthetic */ int f62983G = 0;

    /* renamed from: ru.mail.libverify.notifications.SmsDialogsActivity$a */
    public class C21197a implements AdapterView.OnItemClickListener {
        public C21197a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            VerificationApi.InterfaceC21040l interfaceC21040l = (VerificationApi.InterfaceC21040l) adapterView.getItemAtPosition(i11);
            Intent intent = new Intent(SmsDialogsActivity.this, (Class<?>) SmsMessagesActivity.class);
            int i12 = SmsDialogsActivity.f62983G;
            intent.putExtra("dialog_id", interfaceC21040l.getId());
            intent.putExtra("dialog_name", interfaceC21040l.getFrom());
            SmsDialogsActivity.this.startActivity(intent);
        }
    }

    /* renamed from: ru.mail.libverify.notifications.SmsDialogsActivity$b */
    public class C21198b implements AdapterView.OnItemLongClickListener {
        public C21198b() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public final boolean onItemLongClick(AdapterView adapterView, View view, int i11, long j11) {
            AbstractC21214o.m68223b(SmsDialogsActivity.this, ((VerificationApi.InterfaceC21040l) adapterView.getItemAtPosition(i11)).getFrom()).show();
            return true;
        }
    }

    @Override // ru.mail.libverify.notifications.AbstractActivityC21212m, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC14832f.f43831b);
        ListView listView = (ListView) findViewById(AbstractC14830d.f43813a);
        if (listView == null) {
            finish();
            return;
        }
        listView.setOnItemClickListener(new C21197a());
        listView.setOnItemLongClickListener(new C21198b());
        m68218l2(listView, new C23403b(getBaseContext(), AbstractC21064g.m67480e(this), AbstractC14832f.f43833d));
        AbstractC21214o.m68227f(this, AbstractC14829c.f43811a, getResources().getString(AbstractC14834h.f43864y), false, false);
        AbstractC18921a.m60820c(this, AbstractC21235e.m68295a(EnumC21234a.UI_NOTIFICATION_HISTORY_OPENED, null));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != AbstractC14830d.f43814b) {
            return super.onOptionsItemSelected(menuItem);
        }
        AbstractC21214o.m68225d(this).show();
        return true;
    }
}
