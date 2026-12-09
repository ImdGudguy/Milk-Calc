MILK CALCULATOR - Offline Android app
=====================================

A complete, ready-to-build Android project. It wraps the offline Milk
Calculator web app in a native WebView. Everything runs on the device:

  - No INTERNET permission. The app never goes online.
  - All data (days, prices, payments, settings) stored locally on the phone.
  - Daily reminder uses a native alarm + notification (works when the app
    is closed and re-arms after a reboot).

=================================================================
BUILD THE APK WITHOUT INSTALLING ANYTHING  (recommended)
=================================================================
This builds the .apk in the cloud using GitHub's free servers. You only
need a web browser and a free GitHub account.

  1. Go to github.com and sign in (create a free account if needed).
  2. Click the "+" (top right) -> "New repository".
       - Name it e.g. "milk-calculator", keep it Private, click Create.
  3. On the new repo page, click "uploading an existing file".
       - Unzip this project on your computer first (right-click -> Extract).
       - Drag ALL the contents of the "android" folder into the upload box.
         (Include the hidden ".github" folder - it holds the build recipe.)
       - Click "Commit changes".
  4. The build starts automatically. Click the "Actions" tab.
       - Open the running job named "Build APK" and wait ~3-5 minutes
         until it shows a green check.
  5. Scroll to the bottom of that job page to "Artifacts" and download
     "MilkCalculator-apk". Unzip it to get app-debug.apk.
  6. Send app-debug.apk to your phone (email / Drive / WhatsApp to yourself)
     and open it. Allow "install unknown apps" when asked. Done.

Tip: if the ".github" folder is hard to upload by drag-and-drop, use
"Add file -> Create new file", type:  .github/workflows/build.yml
and paste the contents of that file, then commit.

=================================================================
ALTERNATIVE - Android Studio (if you ever have it)
=================================================================
  Open the "android" folder in Android Studio -> let it sync ->
  Build -> Build APK(s). Output: app/build/outputs/apk/debug/app-debug.apk

=================================================================
INSTALL ON YOUR PHONE
=================================================================
  Open app-debug.apk on the phone, allow install from this source,
  and the Milk Calculator icon appears in your app drawer.

The app content is a single file: app/src/main/assets/index.html
Replace it anytime with an updated version and rebuild.
