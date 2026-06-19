import SwiftUI

// MARK: - Accessible

/// A submit button that is genuinely `.disabled` until the form is valid, so
/// VoiceOver announces it as "dimmed" and skips it as an action.
struct DisabledStateAccessible: View {
    @State private var accepted = false

    var body: some View {
        VStack(alignment: .leading, spacing: 20) {
            Toggle("I accept the terms", isOn: $accepted)

            Button("Submit") { }
                .buttonStyle(.borderedProminent)
                .disabled(!accepted)

            // Spelling out *why* it's unavailable helps everyone, not just
            // screen-reader users.
            if !accepted {
                Text("Accept the terms to continue.")
                    .font(.footnote)
                    .foregroundStyle(.secondary)
            }
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// A button that only *looks* disabled — dimmed with `.opacity` — but is still
/// focusable and tappable, so it tells VoiceOver nothing.
struct DisabledStateInaccessible: View {
    @State private var accepted = false

    var body: some View {
        VStack(alignment: .leading, spacing: 20) {
            Toggle("I accept the terms", isOn: $accepted)

            // ⚠️ Greyed out with opacity only: still reachable and "tappable" by
            //    VoiceOver and Switch Control, with no "dimmed" state and no cue
            //    that it does nothing until the terms are accepted.
            Button("Submit") { }
                .buttonStyle(.borderedProminent)
                .opacity(accepted ? 1 : 0.4)
        }
        .padding()
    }
}
