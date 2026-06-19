import SwiftUI

/// The three-option menu shown after tapping a component:
/// accessible version, inaccessible version, and the explanation.
struct ExampleMenuView: View {
    let example: AXExample

    var body: some View {
        List {
            Section {
                NavigationLink(value: Route.demo(example, .accessible)) {
                    Label("Accessible version", systemImage: "checkmark.circle.fill")
                        .foregroundStyle(.green)
                }
                NavigationLink(value: Route.demo(example, .inaccessible)) {
                    Label("Inaccessible version", systemImage: "xmark.circle.fill")
                        .foregroundStyle(.red)
                }
                NavigationLink(value: Route.explanation(example)) {
                    Label("Why & how to fix it", systemImage: "text.book.closed.fill")
                        .foregroundStyle(.blue)
                }
            }

            Section {
                Text("Tip: turn on VoiceOver and swipe through both versions to feel the difference.")
                    .font(.footnote)
                    .foregroundStyle(.secondary)
            }
        }
        .navigationTitle(example.title)
        .navigationBarTitleDisplayMode(.inline)
    }
}
