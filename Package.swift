// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "LezhiyiIdentityPlugin",
    platforms: [.iOS(.v15)],
    products: [
        .library(
            name: "LezhiyiIdentityPlugin",
            targets: ["DeviceIdentityPluginPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor-swift-pm.git", from: "8.0.0")
    ],
    targets: [
        .target(
            name: "DeviceIdentityPluginPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-swift-pm"),
                .product(name: "Cordova", package: "capacitor-swift-pm")
            ],
            path: "ios/Sources/DeviceIdentityPluginPlugin"),
        .testTarget(
            name: "DeviceIdentityPluginPluginTests",
            dependencies: ["DeviceIdentityPluginPlugin"],
            path: "ios/Tests/DeviceIdentityPluginPluginTests")
    ]
)