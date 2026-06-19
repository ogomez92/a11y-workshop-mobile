import SwiftUI

/// Hosts a single demo (accessible or inaccessible) for an example.
///
/// A small banner reminds the audience which version they're looking at, then
/// the concrete demo view is produced by `AccessibleDemo` / `InaccessibleDemo`.
struct DemoScreen: View {
    let example: AXExample
    let variant: DemoVariant

    var body: some View {
        VStack(spacing: 0) {
            VariantBanner(variant: variant)
            Divider()
            switch variant {
            case .accessible:
                AccessibleDemo(example: example)
            case .inaccessible:
                InaccessibleDemo(example: example)
            }
        }
        .navigationTitle("\(variant.title): \(example.title)")
        .navigationBarTitleDisplayMode(.inline)
    }
}

/// Coloured strip describing the variant on screen.
private struct VariantBanner: View {
    let variant: DemoVariant

    var body: some View {
        Label {
            Text(variant == .accessible
                 ? "Accessible — try it with VoiceOver"
                 : "Inaccessible — note what VoiceOver misses")
        } icon: {
            Image(systemName: variant == .accessible
                  ? "checkmark.circle.fill"
                  : "exclamationmark.triangle.fill")
        }
        .font(.subheadline)
        .foregroundStyle(.white)
        .frame(maxWidth: .infinity, alignment: .leading)
        .padding()
        .background(variant == .accessible ? .green : .red)
    }
}
