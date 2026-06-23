# Add project specific ProGuard rules here.
# Keep Compose runtime metadata.
-keepclassmembers class * {
    @androidx.compose.runtime.Composable <methods>;
}
