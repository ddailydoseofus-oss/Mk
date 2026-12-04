package android.content.pm;
public class PackageManager{public static final int PERMISSION_GRANTED=0;public PackageInfo getPackageInfo(String name,int flags){return new PackageInfo();}public static class PackageInfo{public String versionName="";}}
