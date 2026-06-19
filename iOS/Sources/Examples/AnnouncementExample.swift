import SwiftUI

// MARK: - Accessible

/// On a failed submit, VoiceOver speaks the error via a high-priority SwiftUI
/// announcement — no focus juggling required.
struct AnnouncementAccessible: View {
    @State private var email = ""
    @State private var error: String?

    var body: some View {
        VStack(alignment: .leading, spacing: 20) {
            TextField("Email", text: $email)
                .textFieldStyle(.roundedBorder)
                .accessibilityLabel("Email address")

            Button("Submit") {
                if email.isEmpty {
                    error = "Email is required"
                    announce("Email is required")
                } else {
                    error = nil
                }
            }

            if let error {
                Label(error, systemImage: "exclamationmark.triangle.fill")
                    .foregroundStyle(.red)
            }

            Text("Tap Submit with an empty field and listen.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }

    /// Posts a VoiceOver announcement at high priority so it isn't dropped when
    /// the view updates around it.
    private func announce(_ message: String) {
        var announcement = AttributedString(message)
        announcement.accessibilitySpeechAnnouncementPriority = .high
        AccessibilityNotification.Announcement(announcement).post()
    }
}

// MARK: - Inaccessible

/// The error appears on screen, but VoiceOver says nothing and focus stays on
/// the button.
struct AnnouncementInaccessible: View {
    @State private var email = ""
    @State private var error: String?

    var body: some View {
        VStack(alignment: .leading, spacing: 20) {
            TextField("Email", text: $email)
                .textFieldStyle(.roundedBorder)

            Button("Submit") {
                error = email.isEmpty ? "Email is required" : nil
            }

            // ⚠️ The message shows visually, but nothing is announced and focus
            //    never moves here — a VoiceOver user just hears silence.
            if let error {
                Label(error, systemImage: "exclamationmark.triangle.fill")
                    .foregroundStyle(.red)
            }

            Text("Tap Submit with an empty field — VoiceOver stays silent.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}
