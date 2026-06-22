import SwiftUI

/// The shipping options offered by the radio-group example.
private enum ShippingMethod: String, CaseIterable, Identifiable {
    case standard, express, pickup
    var id: String { rawValue }
    var label: String {
        switch self {
        case .standard: "Standard (3–5 days)"
        case .express: "Express (1–2 days)"
        case .pickup: "Pickup in store"
        }
    }
}

// MARK: - Accessible

/// A real single-choice `Picker`, which exposes each option's selected state and
/// the group relationship to assistive technology ("selected, 1 of 3").
struct RadioGroupAccessible: View {
    @State private var method: ShippingMethod = .standard

    var body: some View {
        Form {
            Section("Shipping method") {
                Picker("Shipping method", selection: $method) {
                    ForEach(ShippingMethod.allCases) { method in
                        Text(method.label).tag(method)
                    }
                }
                .pickerStyle(.inline)
                .labelsHidden()
            }
        }
    }
}

// MARK: - Inaccessible

/// Hand-drawn radio circles: tappable, but with no role, no selected state, and
/// no group, so VoiceOver can't say "radio button, selected, 1 of 3".
struct RadioGroupInaccessible: View {
    @State private var method: ShippingMethod = .standard

    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            Text("Shipping method")
                .font(.headline)
            // ⚠️ Circles drawn with SF Symbols plus an onTapGesture. There's no
            //    button or selected trait and no "1 of 3" — the current choice is
            //    conveyed by the filled circle alone, which VoiceOver never reads.
            ForEach(ShippingMethod.allCases) { option in
                HStack {
                    Image(systemName: option == method ? "largecircle.fill.circle" : "circle")
                        .foregroundStyle(option == method ? AnyShapeStyle(.tint) : AnyShapeStyle(.secondary))
                    Text(option.label)
                    Spacer()
                }
                .contentShape(.rect)
                .onTapGesture { method = option }
            }
        }
        .padding()
    }
}
