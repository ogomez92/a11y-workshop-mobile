import SwiftUI

// MARK: - Accessible

/// A close button whose tappable area meets the WCAG 2.2 minimum target size
/// (24×24 CSS px, SC 2.5.8) even though the glyph stays small.
struct HitTargetAccessible: View {
    var body: some View {
        VStack(spacing: 24) {
            HStack {
                Text("Notification")
                    .font(.headline)
                Spacer()
                Button { } label: {
                    Image(systemName: "xmark")
                }
                .frame(minWidth: 24, minHeight: 24)
                .contentShape(.rect)
                .accessibilityLabel("Close")
            }
            .padding()
            .background(.quaternary, in: .rect(cornerRadius: 12))

            Text("The “x” looks small, but the whole 24×24 area is tappable.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// A tiny close target well below the recommended minimum.
struct HitTargetInaccessible: View {
    var body: some View {
        VStack(spacing: 24) {
            HStack {
                Text("Notification")
                    .font(.headline)
                Spacer()
                // ⚠️ ~14 pt glyph with no padding: below the WCAG 24×24 minimum,
                //    so it's hard to hit for everyone and a small landing zone
                //    for VoiceOver and Switch Control.
                Image(systemName: "xmark")
                    .font(.system(size: 14))
                    .onTapGesture { }
            }
            .padding()
            .background(.quaternary, in: .rect(cornerRadius: 12))

            Text("Try to tap the tiny “x”.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}
