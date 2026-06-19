import SwiftUI

// MARK: - Accessible

/// Conveys an active "recording" state with a steady icon and text — no
/// flashing at all.
struct FlashingAccessible: View {
    var body: some View {
        VStack(spacing: 24) {
            Label("Recording", systemImage: "record.circle.fill")
                .font(.title2)
                .foregroundStyle(.red)

            Text("Status is shown with a steady icon and a word — no rapid flashing.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// Demonstrates the *anti-pattern* of flashing content.
///
/// Deliberately kept safe for a live demo: a small area, mild colours, opt-in
/// via a button, and ~2 Hz (below the WCAG three-flashes-per-second threshold).
/// Real offenders flash faster, brighter, and full-screen.
struct FlashingInaccessible: View {
    @State private var isLight = false
    @State private var playing = false

    var body: some View {
        VStack(spacing: 24) {
            // ⚠️ The anti-pattern: content that flashes to grab attention,
            //    with no regard for photosensitive or vestibular users.
            RoundedRectangle(cornerRadius: 16)
                .fill(isLight ? .yellow : .orange)
                .frame(width: 120, height: 120)
                .overlay {
                    Text("SALE")
                        .font(.headline)
                        .foregroundStyle(.black)
                }

            Button(playing ? "Stop" : "Play flashing demo") {
                playing.toggle()
            }

            Text("Kept deliberately small and ≈2 Hz. Real flashing content can trigger seizures.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
        .task(id: playing) {
            guard playing else { return }
            while !Task.isCancelled {
                isLight.toggle()
                try? await Task.sleep(for: .milliseconds(250)) // ~2 Hz
            }
        }
    }
}
