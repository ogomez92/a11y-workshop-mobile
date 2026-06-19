import SwiftUI

// MARK: - Accessible

/// A native `Toggle` plus a custom checkbox that correctly reports its state via
/// the toggle trait and an accessibility value.
struct ToggleStateAccessible: View {
    @State private var remember = false
    @State private var newsletter = false

    var body: some View {
        VStack(alignment: .leading, spacing: 28) {
            // Announces its label and on/off value for free.
            Toggle("Remember me", isOn: $remember)

            // Custom checkbox done right.
            Button {
                newsletter.toggle()
            } label: {
                HStack {
                    Image(systemName: newsletter ? "checkmark.circle.fill" : "circle")
                        .foregroundStyle(newsletter ? .green : .secondary)
                    Text("Subscribe to the newsletter")
                }
            }
            .buttonStyle(.plain)
            .accessibilityAddTraits(.isToggle)
            .accessibilityValue(newsletter ? "On" : "Off")
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// A custom checkbox that flips its image but never tells VoiceOver its state.
struct ToggleStateInaccessible: View {
    @State private var remember = false
    @State private var newsletter = false

    var body: some View {
        VStack(alignment: .leading, spacing: 28) {
            // ⚠️ Swaps the image on tap, but there's no toggle trait and no
            //    value — VoiceOver never says "on" or "off".
            HStack {
                Image(systemName: remember ? "checkmark.square.fill" : "square")
                Text("Remember me")
            }
            .font(.title3)
            .onTapGesture { remember.toggle() }

            HStack {
                Image(systemName: newsletter ? "checkmark.circle.fill" : "circle")
                Text("Subscribe to the newsletter")
            }
            .font(.title3)
            .onTapGesture { newsletter.toggle() }
        }
        .padding()
    }
}
