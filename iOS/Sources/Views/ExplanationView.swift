import SwiftUI

/// Renders the plain-language explanation for an example: why the inaccessible
/// version fails, what the accessible version does, and a SwiftUI snippet.
struct ExplanationView: View {
    let example: AXExample

    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 28) {
                WhoAffectsView(audiences: example.affects)

                ExplanationSection(
                    title: "Why the inaccessible version fails",
                    systemImage: "xmark.octagon.fill",
                    tint: .red,
                    items: example.explanation.problems
                )

                ExplanationSection(
                    title: "What the accessible version does",
                    systemImage: "checkmark.seal.fill",
                    tint: .green,
                    items: example.explanation.fixes
                )

                VStack(alignment: .leading, spacing: 8) {
                    Label("How to do it in SwiftUI", systemImage: "swift")
                        .font(.headline)
                        .accessibilityAddTraits(.isHeader)
                    CodeBlockView(code: example.explanation.code)
                }
            }
            .padding()
        }
        .navigationTitle("Explanation")
        .navigationBarTitleDisplayMode(.inline)
    }
}

/// Shows the user groups a barrier affects, as wrapping chips, to underline
/// that VoiceOver is rarely the only concern.
private struct WhoAffectsView: View {
    let audiences: [Audience]

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            Label("Who this affects", systemImage: "person.3.fill")
                .font(.headline)
                .accessibilityAddTraits(.isHeader)

            FlowLayout {
                ForEach(audiences) { audience in
                    AudienceChip(audience: audience)
                }
            }
        }
    }
}

/// A single capsule chip naming an affected audience.
private struct AudienceChip: View {
    let audience: Audience

    var body: some View {
        Label(audience.label, systemImage: audience.systemImage)
            .font(.subheadline)
            .padding(.horizontal, 12)
            .padding(.vertical, 6)
            .background(.tint.opacity(0.15), in: .capsule)
    }
}

/// A titled list of bullet points used for the problems / fixes sections.
private struct ExplanationSection: View {
    let title: String
    let systemImage: String
    let tint: Color
    let items: [String]

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            Label(title, systemImage: systemImage)
                .font(.headline)
                .foregroundStyle(tint)
                .accessibilityAddTraits(.isHeader)

            ForEach(items.enumerated(), id: \.offset) { _, item in
                HStack(alignment: .firstTextBaseline) {
                    Image(systemName: "circle.fill")
                        .font(.system(size: 5))
                        .foregroundStyle(tint)
                        .accessibilityHidden(true)
                    Text(item)
                }
            }
        }
    }
}
