import SwiftUI

/// Entry point for the accessibility workshop app.
///
/// The app presents a list of common UI components. Each one can be opened in
/// three ways: an **accessible** implementation, an **inaccessible** one, and a
/// plain-language **explanation** of the difference and how to fix it in SwiftUI.
///
/// Turn on VoiceOver (Settings ▸ Accessibility ▸ VoiceOver, or triple-click the
/// side button) and compare the two versions of each component.
@main
struct AccessibilityWorkshopApp: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
