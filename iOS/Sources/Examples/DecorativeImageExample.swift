import SwiftUI

// MARK: - Accessible

/// Decorative flourishes hidden from accessibility; only the meaningful content
/// remains, read as one clean phrase.
struct DecorativeImageAccessible: View {
    var body: some View {
        VStack(spacing: 20) {
            HStack {
                Image(systemName: "sparkles")
                    .accessibilityHidden(true)
                Text("Premium")
                    .font(.title2).bold()
                Image(systemName: "sparkles")
                    .accessibilityHidden(true)
            }
            // Combine so VoiceOver reads just "Premium", not "sparkles, Premium,
            // sparkles".
            .accessibilityElement(children: .combine)

            Image(systemName: "wand.and.stars")
                .resizable()
                .scaledToFit()
                .frame(height: 80)
                .foregroundStyle(.tint)
                .accessibilityHidden(true) // pure decoration

            Text("Upgrade to unlock everything.")
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// The same screen where every decorative image is announced, burying the real
/// content in noise.
struct DecorativeImageInaccessible: View {
    var body: some View {
        VStack(spacing: 20) {
            // ⚠️ The sparkles and the big wand are pure decoration, but VoiceOver
            //    dutifully reads each one before the user reaches the content.
            HStack {
                Image(systemName: "sparkles")
                Text("Premium")
                    .font(.title2).bold()
                Image(systemName: "sparkles")
            }

            Image(systemName: "wand.and.stars")
                .resizable()
                .scaledToFit()
                .frame(height: 80)
                .foregroundStyle(.tint)

            Text("Upgrade to unlock everything.")
        }
        .padding()
    }
}
