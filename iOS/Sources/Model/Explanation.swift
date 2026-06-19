import Foundation

/// The teaching content shown on the "Explanation" screen for an example.
///
/// Kept as plain data so it can live alongside the example metadata and be
/// rendered by a single reusable view.
struct Explanation: Hashable {
    /// Why the inaccessible version fails, in plain language.
    let problems: [String]

    /// What the accessible version does differently.
    let fixes: [String]

    /// A focused SwiftUI snippet showing the accessible approach.
    let code: String
}
