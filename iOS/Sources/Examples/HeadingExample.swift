import SwiftUI

// MARK: - Accessible

/// Section titles marked as headers so they show up in the Headings rotor.
struct HeadingAccessible: View {
    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 16) {
                Text("Getting started")
                    .font(.title2).bold()
                    .accessibilityAddTraits(.isHeader)
                Text("Install the SDK and create your first project. This paragraph stands in for a longer block of body text.")

                Text("Advanced topics")
                    .font(.title2).bold()
                    .accessibilityAddTraits(.isHeader)
                Text("Custom rendering, performance, and testing. Another block of body text goes here.")

                Text("Troubleshooting")
                    .font(.title2).bold()
                    .accessibilityAddTraits(.isHeader)
                Text("Common issues and how to resolve them.")
            }
            .padding()
        }
    }
}

// MARK: - Inaccessible

/// The same titles styled big and bold but with no header trait, so the rotor
/// has nothing to navigate.
struct HeadingInaccessible: View {
    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 16) {
                // ⚠️ Looks like a heading, but it's just bold text. The Headings
                //    rotor can't find it, so users must swipe through everything.
                Text("Getting started")
                    .font(.title2).bold()
                Text("Install the SDK and create your first project. This paragraph stands in for a longer block of body text.")

                Text("Advanced topics")
                    .font(.title2).bold()
                Text("Custom rendering, performance, and testing. Another block of body text goes here.")

                Text("Troubleshooting")
                    .font(.title2).bold()
                Text("Common issues and how to resolve them.")
            }
            .padding()
        }
    }
}
