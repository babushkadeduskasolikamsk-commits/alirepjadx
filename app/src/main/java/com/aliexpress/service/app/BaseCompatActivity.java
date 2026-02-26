package com.aliexpress.service.app;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import lu.AbstractC18984a;
import p268hf.C15113a;
import p268hf.InterfaceC15115c;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* loaded from: classes.dex */
public class BaseCompatActivity extends CoreActivity {
    @Override // android.content.ContextWrapper, android.content.Context
    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i11) throws Exception {
        try {
            return super.bindService(intent, serviceConnection, i11);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
            return false;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public int checkPermission(String str, int i11, int i12) throws Exception {
        try {
            return super.checkPermission(str, i11, i12);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
            return 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) throws Exception {
        try {
            return super.dispatchKeyEvent(keyEvent);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
            return false;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw th2;
            }
            th2.printStackTrace();
            return false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C15113a.m52822b(this, InterfaceC15115c.c.f44744a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            super.onDestroy();
            C15113a.m52822b(this, InterfaceC15115c.e.f44748a);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws Exception {
        try {
            super.onPause();
            C15113a.m52822b(this, InterfaceC15115c.i.f44756a);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        try {
            super.onRestoreInstanceState(bundle);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        try {
            super.onResume();
            C15113a.m52822b(this, InterfaceC15115c.j.f44758a);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        C15113a.m52822b(this, InterfaceC15115c.k.f44760a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws Exception {
        try {
            super.onStop();
            C15113a.m52822b(this, InterfaceC15115c.l.f44762a);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) throws Exception {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter);
        } catch (Exception e11) {
            RegisterReceiverExceptionTracker.m30715a(e11);
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendBroadcast(Intent intent) throws Exception {
        try {
            super.sendBroadcast(intent);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendOrderedBroadcast(Intent intent, String str) throws Exception {
        try {
            super.sendOrderedBroadcast(intent, str);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i11) {
        super.startActivityForResult(intent, i11);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startForegroundService(Intent intent) throws Exception {
        try {
            return super.startForegroundService(intent);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startService(Intent intent) throws Exception {
        try {
            return super.startService(intent);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean stopService(Intent intent) throws Exception {
        try {
            return super.stopService(intent);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
            return false;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unbindService(ServiceConnection serviceConnection) throws Exception {
        try {
            super.unbindService(serviceConnection);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        try {
            super.unregisterReceiver(broadcastReceiver);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        super.startActivity(intent, bundle);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) throws Exception {
        try {
            super.onRestoreInstanceState(bundle, persistableBundle);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                e11.printStackTrace();
                return;
            }
            throw e11;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendBroadcast(Intent intent, String str) throws Exception {
        try {
            super.sendBroadcast(intent, str);
        } catch (Exception e11) {
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                e11.printStackTrace();
                return;
            }
            throw e11;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i11) throws Exception {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, i11);
        } catch (Exception e11) {
            RegisterReceiverExceptionTracker.m30715a(e11);
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                e11.printStackTrace();
                return null;
            }
            throw e11;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) throws Exception {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
        } catch (Exception e11) {
            RegisterReceiverExceptionTracker.m30715a(e11);
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                e11.printStackTrace();
                return null;
            }
            throw e11;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i11) throws Exception {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler, i11);
        } catch (Exception e11) {
            RegisterReceiverExceptionTracker.m30715a(e11);
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                e11.printStackTrace();
                return null;
            }
            throw e11;
        }
    }
}
