$drawables = @(
    "logo_default", "bengkalis", "dumai", "indragiri_hilir", "indragiri_hulu",
    "kampar", "kepulauan_meranti", "kuantan_singingi", "pelalawan", "pekanbaru",
    "rokan_hilir", "rokan_hulu", "siak"
)

$content = @"
<vector xmlns:android=`"http://schemas.android.com/apk/res/android`"
    android:width=`"100dp`"
    android:height=`"100dp`"
    android:viewportWidth=`"100.0`"
    android:viewportHeight=`"100.0`">
    <path
        android:fillColor=`"#FF000000`"
        android:pathData=`"M50,10 A40,40 0 1,0 50,90 A40,40 0 1,0 50,10 Z`"/>
</vector>
"@

$brokenImageContent = @"
<vector xmlns:android=`"http://schemas.android.com/apk/res/android`"
    android:width=`"24dp`"
    android:height=`"24dp`"
    android:viewportWidth=`"24.0`"
    android:viewportHeight=`"24.0`">
    <path
        android:fillColor=`"#FF000000`"
        android:pathData=`"M21,5v6.59l-3,-3.01 -4,4.01 -4,-4 -4,4 -3,-3.01V5c0,-1.1 0.9,-2 2,-2h14c1.1,0 2,0.9 2,2zM18,11.42l3,3.01V19c0,1.1 -0.9,2 -2,2H5c-1.1,0 -2,-0.9 -2,-2v-6.58l3,2.99 4,-4 4,4 4,-3.99z`"/>
</vector>
"@

$dir = "app\src\main\res\drawable"

foreach ($name in $drawables) {
    Set-Content -Path "$dir\$name.xml" -Value $content
}

Set-Content -Path "$dir\ic_baseline_broken_image_24.xml" -Value $brokenImageContent
