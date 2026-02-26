package com.aliexpress.service.app;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import lu.AbstractC18984a;
import ru.aliexpress.buyer.core.app.CoreApplication;

/* loaded from: classes.dex */
public class BaseCompatApplication extends CoreApplication {
    @Override // android.content.ContextWrapper, android.content.Context
    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i11) {
        try {
            return super.bindService(intent, serviceConnection, i11);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return false;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public int checkPermission(String str, int i11, int i12) {
        try {
            return super.checkPermission(str, i11, i12);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return 0;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return super.getApplicationContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        try {
            return super.getSystemService(str);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return null;
            }
            throw th2;
        }
    }

    @Override // ru.aliexpress.buyer.core.app.CoreApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter);
        } catch (Throwable th2) {
            RegisterReceiverExceptionTracker.m30715a(th2);
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return null;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendBroadcast(Intent intent) {
        try {
            super.sendBroadcast(intent);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendOrderedBroadcast(Intent intent, String str) {
        try {
            super.sendOrderedBroadcast(intent, str);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startForegroundService(Intent intent) {
        try {
            return super.startForegroundService(intent);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return null;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startService(Intent intent) {
        try {
            return super.startService(intent);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return null;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean stopService(Intent intent) {
        try {
            return super.stopService(intent);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return false;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unbindService(ServiceConnection serviceConnection) {
        try {
            super.unbindService(serviceConnection);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        try {
            super.unregisterReceiver(broadcastReceiver);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        super.startActivity(intent, bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendBroadcast(Intent intent, String str) {
        try {
            super.sendBroadcast(intent, str);
        } catch (Throwable th2) {
            if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i11) {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, i11);
        } catch (Throwable th2) {
            RegisterReceiverExceptionTracker.m30715a(th2);
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return null;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
        } catch (Throwable th2) {
            RegisterReceiverExceptionTracker.m30715a(th2);
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return null;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i11) {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler, i11);
        } catch (Throwable th2) {
            RegisterReceiverExceptionTracker.m30715a(th2);
            if (AbstractC18984a.m60892a() == AbstractC18984a.f55331a) {
                return null;
            }
            throw th2;
        }
    }
}
