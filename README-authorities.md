### 自定义下载provider

#### 1、在自己项目下的AndroidMenifest.xml中复写广告的provider，并添加tools:node="remove"进行移除。

注意：可复制以下代码添加到自己的项目中进行移除
```
<provider
    android:name="com.ranfeng.adranfengsdk.provider.AdFileProvider"
    android:authorities="${applicationId}.ranfeng.fileprovider"
    android:exported="false"
    android:grantUriPermissions="true"
    tools:node="remove">
</provider>
```

#### 2、拿到自己配置的authorities路径。

注意：下面是模拟自己项目配置的provider
```
...
<provider
    android:name="xxx.xxx.xxx.FileProvider"
    android:authorities="xxx.xxx.xxx.fileprovider"
    android:exported="false"
    android:grantUriPermissions="true">
    <!--元数据-->
    <meta-data
        android:name="android.support.FILE_PROVIDER_PATHS"
        android:resource="@xml/xxx_paths" />
</provider>
...
```

#### 3、传给广告sdk。

```java
ADRanFengSDK.setAuthoritiesPath("xxx.xxx.xxx.fileprovider");
```