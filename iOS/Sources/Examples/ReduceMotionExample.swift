import SwiftUI

// MARK: - Accessible

/// Reads `accessibilityReduceMotion` and drops the large spring animation (using
/// a quick cross-fade instead) when the user has asked to reduce motion.
struct ReduceMotionAccessible: View {
    @Environment(\.accessibilityReduceMotion) private var reduceMotion
    @State private var expanded = false

    var body: some View {
        VStack(spacing: 24) {
            RoundedRectangle(cornerRadius: 16)
                .fill(.tint)
                .frame(width: expanded ? 240 : 120, height: 120)
                // No big movement when the user prefers reduced motion.
                .animation(reduceMotion ? nil : .spring, value: expanded)

            Button(expanded ? "Shrink" : "Expand") {
                expanded.toggle()
            }

            Text("Honours Settings ▸ Accessibility ▸ Motion ▸ Reduce Motion. Toggle it and tap again.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// Spins forever, ignoring the Reduce Motion setting entirely.
struct ReduceMotionInaccessible: View {
    @State private var animate = false

    var body: some View {
        VStack(spacing: 24) {
            // ⚠️ Continuous rotation that never checks accessibilityReduceMotion,
            //    so it keeps moving even for users who get motion sickness.
            Image(systemName: "arrow.2.circlepath")
                .font(.system(size: 80))
                .foregroundStyle(.tint)
                .rotationEffect(.degrees(animate ? 360 : 0))
                .animation(.linear(duration: 1).repeatForever(autoreverses: false), value: animate)

            Text("This keeps spinning even with Reduce Motion turned on.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
        .onAppear { animate = true }
    }
}
