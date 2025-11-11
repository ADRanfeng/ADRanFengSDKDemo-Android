package com.ranfeng.adranfengsdkdemo.utils;

import com.ranfeng.adranfengsdk.InnoAdsSDK;

/**
 * @author maipian
 * @description 描述
 * @date 8/20/24
 */
public class MyDisplayUtil {
    /**
     * dp转像素
     */
    public static int dp2px(int dp) {
        return (int) (InnoAdsSDK.getInstance().getInitiallyDensity() * dp);
    }
}
