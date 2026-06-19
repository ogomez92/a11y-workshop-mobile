import SwiftUI

/// The sections shown by the tabs example.
private enum Pane: String, CaseIterable, Identifiable {
    case overview, specs, reviews
    var id: String { rawValue }
    var title: String {
        switch self {
        case .overview: "Overview"
        case .specs: "Specs"
        case .reviews: "Reviews"
        }
    }
    var body: String {
        switch self {
        case .overview: "A quick summary of the product and what's in the box."
        case .specs: "Dimensions, weight, battery life, and connectivity."
        case .reviews: "What other customers thought after buying it."
        }
    }
}

// MARK: - Accessible

/// A custom segmented control whose selected segment carries the `.isSelected`
/// trait, so VoiceOver announces which tab is active. (A `Picker(.segmented)`
/// gets this for free.)
struct TabsAccessible: View {
    @State private var pane: Pane = .overview

    var body: some View {
        VStack(alignment: .leading, spacing: 20) {
            HStack(spacing: 8) {
                ForEach(Pane.allCases) { option in
                    Button {
                        pane = option
                    } label: {
                        Text(option.title)
                            .frame(maxWidth: .infinity)
                            .padding(.vertical, 8)
                            .background(
                                option == pane ? Color.accentColor.opacity(0.2) : Color.clear,
                                in: .rect(cornerRadius: 8)
                            )
                    }
                    .buttonStyle(.plain)
                    .accessibilityAddTraits(option == pane ? [.isSelected] : [])
                }
            }

            Text(pane.body)
            Spacer()
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// A "tab bar" of coloured text labels. The active tab is signalled by colour
/// only, with no tab role and no selected state.
struct TabsInaccessible: View {
    @State private var pane: Pane = .overview

    var body: some View {
        VStack(alignment: .leading, spacing: 20) {
            // ⚠️ The selected tab differs only in colour — invisible to
            //    colour-blind users and to VoiceOver, which reads three plain
            //    bits of text with no role, selected state, or "2 of 3" position.
            HStack(spacing: 16) {
                ForEach(Pane.allCases) { option in
                    Text(option.title)
                        .foregroundStyle(option == pane ? .blue : .secondary)
                        .onTapGesture { pane = option }
                }
            }

            Text(pane.body)
            Spacer()
        }
        .padding()
    }
}
