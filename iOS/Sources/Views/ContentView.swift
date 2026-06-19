import SwiftUI

/// Master list of every component in the workshop.
///
/// Owns the one and only `NavigationStack` and the single
/// `navigationDestination(for:)` that resolves every `Route`.
struct ContentView: View {
    var body: some View {
        NavigationStack {
            List {
                Section {
                    IntroCard()
                }

                Section("Components") {
                    ForEach(AXExample.allCases) { example in
                        NavigationLink(value: Route.menu(example)) {
                            ExampleRow(example: example)
                        }
                    }
                }
            }
            .navigationTitle("Accessibility")
            .navigationDestination(for: Route.self) { route in
                switch route {
                case .menu(let example):
                    ExampleMenuView(example: example)
                case .demo(let example, let variant):
                    DemoScreen(example: example, variant: variant)
                case .explanation(let example):
                    ExplanationView(example: example)
                }
            }
        }
    }
}

/// A single row in the master list.
private struct ExampleRow: View {
    let example: AXExample

    var body: some View {
        Label {
            VStack(alignment: .leading) {
                Text(example.title)
                Text(example.subtitle)
                    .font(.caption)
                    .foregroundStyle(.secondary)
            }
        } icon: {
            Image(systemName: example.systemImage)
        }
    }
}

/// Short orientation card shown at the top of the list.
private struct IntroCard: View {
    var body: some View {
        VStack(alignment: .leading) {
            Text("Accessible vs inaccessible")
                .font(.headline)
                .accessibilityAddTraits(.isHeader)
            Text("Open a component, then compare its accessible and inaccessible versions. Turn on VoiceOver (triple-click the side button) and swipe through each one.")
                .font(.subheadline)
                .foregroundStyle(.secondary)
        }
    }
}

#Preview {
    ContentView()
}
