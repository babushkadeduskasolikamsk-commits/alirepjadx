package yg0;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import dg0.C14047l;
import hh0.AbstractC15131a;
import java.io.File;
import java.io.IOException;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.verify.core.utils.json.JsonParseException;
import vg0.AbstractC22499a;

/* renamed from: yg0.h */
/* loaded from: classes6.dex */
public abstract class AbstractC23219h {

    /* renamed from: a */
    public static C14047l f69197a;

    /* renamed from: a */
    public static synchronized C14047l m73562a(Context context) {
        try {
            C14047l c14047l = f69197a;
            if (c14047l != null) {
                return c14047l;
            }
            try {
                if (new File(AbstractC21229m.m68285o(context), "SMS_TEMPLATES").exists()) {
                    AbstractC15131a.m52861j("SmsTemplatesStorage", "start file read");
                    long jNanoTime = System.nanoTime();
                    String strM68274d = AbstractC21229m.m68274d(new File(AbstractC21229m.m68285o(context), "SMS_TEMPLATES"));
                    if (!TextUtils.isEmpty(strM68274d)) {
                        f69197a = (C14047l) AbstractC22499a.m71794a(strM68274d, C14047l.class);
                        AbstractC15131a.m52863l("SmsTemplatesStorage", "file read competed (%d ms)", Long.valueOf((System.nanoTime() - jNanoTime) / 1000000));
                    }
                }
            } catch (IOException e11) {
                e = e11;
                Log.e("SmsTemplatesStorage", "Failed to read sms info file", e);
            } catch (JsonParseException e12) {
                e = e12;
                Log.e("SmsTemplatesStorage", "Failed to read sms info file", e);
            } catch (Throwable th2) {
                AbstractC21222f.m68250c("SmsTemplatesStorage", "Failed to read sms info file", th2);
            }
            return f69197a;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: b */
    public static synchronized void m73563b(Context context, C14047l c14047l) {
        File file;
        try {
            try {
                f69197a = c14047l;
                file = new File(AbstractC21229m.m68285o(context), "SMS_TEMPLATES");
            } catch (IOException e11) {
                e = e11;
                Log.e("SmsTemplatesStorage", "Failed to write sms info file", e);
            } catch (JsonParseException e12) {
                e = e12;
                Log.e("SmsTemplatesStorage", "Failed to write sms info file", e);
            } catch (Throwable th2) {
                AbstractC21222f.m68250c("SmsTemplatesStorage", "Failed to write sms info file", th2);
            }
            if (c14047l != null) {
                AbstractC15131a.m52861j("SmsTemplatesStorage", "start file write");
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC21229m.m68282l(file, AbstractC22499a.m71810q(c14047l));
                AbstractC15131a.m52863l("SmsTemplatesStorage", "file write competed (%d ms)", Long.valueOf((System.nanoTime() - jCurrentTimeMillis) / 1000000));
                return;
            }
            if (file.exists()) {
                boolean zDelete = file.delete();
                if (!zDelete) {
                    File file2 = new File(AbstractC21229m.m68285o(context), "SMS_TEMPLATES_TMP");
                    boolean zRenameTo = file.renameTo(file2);
                    zDelete = zRenameTo ? file2.delete() : zRenameTo;
                }
                AbstractC15131a.m52853b("SmsTemplatesStorage", "sms info delete result " + zDelete);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
