package com.ranfeng.adranfengsdkdemo.utils;

import android.util.Log;

import com.ranfeng.adranfengsdk.ad.bean.MaterialInfo;

/**
 * @author maipian
 * @description 描述
 * @date 2026/1/15
 */
public class MaterialInfUtil {
    public static void print(MaterialInfo materialInfo) {
        Log.d("Material", "------------MaterialInfUtil------------");
        Log.d("Material", "creativeId : " + materialInfo.getCreativeId());
        Log.d("Material", "adId : " + materialInfo.getAdId());
        Log.d("Material", "requestId : " + materialInfo.getRequestId());
        Log.d("Material", "trade : " + materialInfo.getTrade());
        Log.d("Material", "brand : " + materialInfo.getBrand());
        Log.d("Material", "title : " + materialInfo.getTitle());
        Log.d("Material", "desc : " + materialInfo.getDesc());
        if (materialInfo.getVideo() != null) {
            Log.d("Material", "videoUrl : " + materialInfo.getVideo().getUrl());
        }
        Log.d("Material", "landingPageUrl : " + materialInfo.getLandingPageUrl());
        Log.d("Material", "deeplinkUrl : " + materialInfo.getDeepLinkUrl());
        Log.d("Material", "downloadUrl : " + materialInfo.getDownloadUrl());
        if (materialInfo.getAppInfo() != null) {
            Log.d("Material", "appInfo name : " + materialInfo.getAppInfo().getName());
        }
        if (materialInfo.getImage() != null) {
            Log.d("Material", "image url : " + materialInfo.getImage().getUrl());
            Log.d("Material", "image width : " + materialInfo.getImage().getWidth());
            Log.d("Material", "image height : " + materialInfo.getImage().getHeight());
        }
    }
}
