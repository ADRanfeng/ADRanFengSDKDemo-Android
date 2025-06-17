package com.ranfeng.adranfengsdkdemo.utils;

import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;

import com.ranfeng.adranfengsdk.InnoAdsSDK;


public class ToastUtil {
    public static void toast(String message) {
        if (InnoAdsSDK.getInstance().getContext() != null && !TextUtils.isEmpty(message)) {
            try {
                if (Build.VERSION.SDK_INT == Build.VERSION_CODES.N_MR1) {
                    SafeToastUtil.showToast(InnoAdsSDK.getInstance().getContext(), message, Toast.LENGTH_SHORT);
                } else {
                    Toast.makeText(InnoAdsSDK.getInstance().getContext(), message, Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
