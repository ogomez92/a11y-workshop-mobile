import Foundation

/// Which implementation of an example is being shown.
enum DemoVariant: Hashable {
    case accessible
    case inaccessible

    var title: String {
        switch self {
        case .accessible: "Accessible"
        case .inaccessible: "Inaccessible"
        }
    }
}

/// Value-based navigation routes for the whole app.
///
/// Using a single `Route` type lets us drive every push through one
/// `navigationDestination(for:)` and avoid type-erased views.
enum Route: Hashable {
    case menu(AXExample)
    case demo(AXExample, DemoVariant)
    case explanation(AXExample)
}
