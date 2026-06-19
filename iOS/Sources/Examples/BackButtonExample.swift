import SwiftUI

// MARK: - Accessible

/// A custom back button that is properly labelled *and* wires up the escape
/// action, so the VoiceOver two-finger "scrub" gesture (and Switch Control's
/// back) dismisses the screen — just like the system back button.
struct BackButtonAccessible: View {
    @Environment(\.dismiss) private var dismiss

    var body: some View {
        VStack(spacing: 24) {
            Text("This screen replaces the system back button with a custom one.")
                .foregroundStyle(.secondary)

            Text("With VoiceOver, do the two-finger “scrub” (draw a Z) to go back — the escape action handles it.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
        .frame(maxHeight: .infinity)
        .navigationBarBackButtonHidden()
        .toolbar {
            ToolbarItem(placement: .topBarLeading) {
                Button("Back", systemImage: "chevron.backward") {
                    dismiss()
                }
            }
        }
        // The key line: gives VoiceOver / Switch Control a real way out.
        .accessibilityAction(.escape) { dismiss() }
    }
}

// MARK: - Inaccessible

/// A custom back button that is an unlabelled icon with no escape action, so the
/// scrub gesture does nothing and VoiceOver only ever says "button".
struct BackButtonInaccessible: View {
    @Environment(\.dismiss) private var dismiss

    var body: some View {
        VStack(spacing: 24) {
            Text("This screen replaces the system back button with a custom one.")
                .foregroundStyle(.secondary)

            Text("With VoiceOver, try the two-finger “scrub” gesture — nothing happens, because there's no escape action.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
        .frame(maxHeight: .infinity)
        .navigationBarBackButtonHidden()
        .toolbar {
            ToolbarItem(placement: .topBarLeading) {
                // ⚠️ Icon-only (announced as just "button"), and there's no
                //    .accessibilityAction(.escape), so the standard VoiceOver
                //    back gesture has nothing to trigger.
                Button {
                    dismiss()
                } label: {
                    Image(systemName: "chevron.backward")
                }
            }
        }
    }
}
