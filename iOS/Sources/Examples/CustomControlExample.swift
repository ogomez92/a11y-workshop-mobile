import SwiftUI

// MARK: - Accessible

/// A custom-looking pill control built on a real `Button`, so it keeps the
/// button trait, focus, and state.
struct CustomControlAccessible: View {
    @State private var isOn = false

    var body: some View {
        VStack(spacing: 24) {
            Text("Tap the control to toggle the filter.")
                .foregroundStyle(.secondary)

            Button {
                isOn.toggle()
            } label: {
                Text(isOn ? "Filter: ON" : "Filter: OFF")
                    .padding()
                    .background(isOn ? .green : .gray, in: .capsule)
                    .foregroundStyle(.white)
            }
            .accessibilityLabel("Filter")
            .accessibilityValue(isOn ? "On" : "Off")
            .accessibilityHint("Toggles the filter")
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// The same pill, but it's just coloured `Text` with an `onTapGesture`.
struct CustomControlInaccessible: View {
    @State private var isOn = false

    var body: some View {
        VStack(spacing: 24) {
            Text("Tap the control to toggle the filter.")
                .foregroundStyle(.secondary)

            // ⚠️ Looks like a button but is static text to VoiceOver: no button
            //    trait, no value, no hint.
            Text(isOn ? "Filter: ON" : "Filter: OFF")
                .padding()
                .background(isOn ? .green : .gray, in: .capsule)
                .foregroundStyle(.white)
                .onTapGesture { isOn.toggle() }
        }
        .padding()
    }
}
