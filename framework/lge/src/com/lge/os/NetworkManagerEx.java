package com.lge.os;

import android.content.Context;
import android.os.IBinder;
import android.os.INetworkManagementService;
import android.os.ServiceManager;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class NetworkManagerEx {
    private static NetworkManagerEx sInstance = null;
    final INetworkManagementService mService;

    public static NetworkManagerEx getDefault() {
        if (sInstance == null) {
            sInstance = new NetworkManagerEx();
        }
        return sInstance;
    }

    private NetworkManagerEx() {
        IBinder service = ServiceManager.getService(Context.NETWORKMANAGEMENT_SERVICE);
        this.mService = INetworkManagementService.Stub.asInterface(service);
    }
}
