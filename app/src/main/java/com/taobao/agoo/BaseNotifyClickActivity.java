package com.taobao.agoo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.MsgDO;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;

/* loaded from: classes5.dex */
public class BaseNotifyClickActivity extends Activity {
    private static final String TAG = "accs.BaseNotifyClickActivity";
    private static final String TAOBAO_PACKAGE_NAME = "com.taobao.taobao";
    private static Set<INotifyListener> notifyListeners;
    private AgooFactory agooFactory;
    private String msgSource;
    private NotifManager notifyManager;

    public interface INotifyListener {
        String getMsgSource();

        String parseMsgFromIntent(Intent intent);
    }

    public static void addNotifyListener(INotifyListener iNotifyListener) {
        if (notifyListeners == null) {
            notifyListeners = new HashSet();
        }
        notifyListeners.add(iNotifyListener);
    }

    private void buildMessage(final Intent intent) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.agoo.BaseNotifyClickActivity.1
            @Override // java.lang.Runnable
            public void run() {
                Intent intent2 = null;
                try {
                    Intent intent3 = intent;
                    if (intent3 != null) {
                        String msgByThirdPush = BaseNotifyClickActivity.this.parseMsgByThirdPush(intent3);
                        if (TextUtils.isEmpty(msgByThirdPush) || TextUtils.isEmpty(BaseNotifyClickActivity.this.msgSource)) {
                            ALog.m46595e(BaseNotifyClickActivity.TAG, "parseMsgFromNotifyListener null!!", "source", BaseNotifyClickActivity.this.msgSource);
                        } else {
                            if (BaseNotifyClickActivity.this.notifyManager == null) {
                                BaseNotifyClickActivity.this.notifyManager = new NotifManager();
                            }
                            if (BaseNotifyClickActivity.this.agooFactory == null) {
                                BaseNotifyClickActivity.this.agooFactory = new AgooFactory();
                                BaseNotifyClickActivity.this.agooFactory.init(BaseNotifyClickActivity.this.getApplicationContext(), BaseNotifyClickActivity.this.notifyManager, null);
                            }
                            Bundle bundleMsgReceiverPreHandler = BaseNotifyClickActivity.this.agooFactory.msgReceiverPreHandler(msgByThirdPush.getBytes(Constants.ENCODING), BaseNotifyClickActivity.this.msgSource, null, false);
                            String string = bundleMsgReceiverPreHandler.getString(AgooConstants.MESSAGE_BODY);
                            ALog.m46596i(BaseNotifyClickActivity.TAG, "begin parse EncryptedMsg", new Object[0]);
                            AgooFactory unused = BaseNotifyClickActivity.this.agooFactory;
                            String encryptedMsg = AgooFactory.parseEncryptedMsg(string);
                            if (TextUtils.isEmpty(encryptedMsg)) {
                                ALog.m46595e(BaseNotifyClickActivity.TAG, "parse EncryptedMsg fail, empty", new Object[0]);
                            } else {
                                bundleMsgReceiverPreHandler.putString(AgooConstants.MESSAGE_BODY, encryptedMsg);
                            }
                            Intent intent4 = new Intent();
                            try {
                                intent4.putExtras(bundleMsgReceiverPreHandler);
                                BaseNotifyClickActivity.this.agooFactory.saveMsg(msgByThirdPush.getBytes(Constants.ENCODING), "2");
                                BaseNotifyClickActivity.this.reportClickNotifyMsg(intent4);
                                intent2 = intent4;
                            } catch (Throwable th2) {
                                intent2 = intent4;
                                th = th2;
                                try {
                                    ALog.m46594e(BaseNotifyClickActivity.TAG, "buildMessage", th, new Object[0]);
                                    try {
                                        BaseNotifyClickActivity.this.onMessage(intent2);
                                        return;
                                    } catch (Throwable th3) {
                                        ALog.m46594e(BaseNotifyClickActivity.TAG, "onMessage", th3, new Object[0]);
                                        return;
                                    }
                                } catch (Throwable th4) {
                                    try {
                                        BaseNotifyClickActivity.this.onMessage(intent2);
                                    } catch (Throwable th5) {
                                        ALog.m46594e(BaseNotifyClickActivity.TAG, "onMessage", th5, new Object[0]);
                                    }
                                    throw th4;
                                }
                            }
                        }
                    }
                    try {
                        BaseNotifyClickActivity.this.onMessage(intent2);
                    } catch (Throwable th6) {
                        ALog.m46594e(BaseNotifyClickActivity.TAG, "onMessage", th6, new Object[0]);
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String parseMsgByThirdPush(Intent intent) {
        String msgFromIntent;
        Set<INotifyListener> set = notifyListeners;
        if (set != null && set.size() > 0) {
            Iterator<INotifyListener> it = notifyListeners.iterator();
            msgFromIntent = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                INotifyListener next = it.next();
                String msgFromIntent2 = next.parseMsgFromIntent(intent);
                if (!TextUtils.isEmpty(msgFromIntent2)) {
                    this.msgSource = next.getMsgSource();
                    msgFromIntent = msgFromIntent2;
                    break;
                }
                msgFromIntent = msgFromIntent2;
            }
        } else {
            ALog.m46595e(TAG, "no impl, try use default impl to parse intent!", new Object[0]);
            INotifyListener defaultHuaweiMsgParseImpl = new DefaultHuaweiMsgParseImpl();
            msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultXiaomiMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultOppoMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultMeizuMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                AppMonitorAdapter.commitCount("accs", "error", "parse 3push error", 0.0d);
            } else {
                this.msgSource = defaultHuaweiMsgParseImpl.getMsgSource();
                AppMonitorAdapter.commitCount("accs", "error", "parse 3push default " + this.msgSource, 0.0d);
            }
        }
        ALog.m46596i(TAG, "parseMsgByThirdPush", IWaStat.KEY_VERIFY_RESULT, msgFromIntent, "msgSource", this.msgSource);
        return msgFromIntent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportClickNotifyMsg(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("id");
            String stringExtra2 = intent.getStringExtra(AgooConstants.MESSAGE_SOURCE);
            String stringExtra3 = intent.getStringExtra(AgooConstants.MESSAGE_REPORT);
            String stringExtra4 = intent.getStringExtra(AgooConstants.MESSAGE_EXT);
            MsgDO msgDO = new MsgDO();
            msgDO.msgIds = stringExtra;
            msgDO.extData = stringExtra4;
            msgDO.messageSource = stringExtra2;
            msgDO.reportStr = stringExtra3;
            msgDO.msgStatus = "8";
            ALog.m46596i(TAG, "reportClickNotifyMsg messageId:" + stringExtra + " source:" + stringExtra2 + " reportStr:" + stringExtra3 + " status:" + msgDO.msgStatus, new Object[0]);
            this.notifyManager.report(msgDO, null);
        } catch (Exception e11) {
            ALog.m46595e(TAG, "reportClickNotifyMsg exception: " + e11, new Object[0]);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ALog.m46596i(TAG, "onCreate", new Object[0]);
        buildMessage(getIntent());
    }

    public void onMessage(Intent intent) {
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ALog.m46596i(TAG, "onNewIntent", new Object[0]);
        buildMessage(intent);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }
}
