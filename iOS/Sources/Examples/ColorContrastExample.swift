import SwiftUI

// MARK: - Accessible

/// Uses adaptive system label styles, which keep a strong contrast ratio in
/// both light and dark mode and respond to Increase Contrast.
struct ColorContrastAccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            Text("Checkout")
                .font(.title2).bold()
                .foregroundStyle(.primary)
            Text("Your order ships in 2–3 business days.")
                .foregroundStyle(.secondary)
            Button("Place order") { }
                .buttonStyle(.borderedProminent)

            Text("High-contrast text stays readable in sunlight and for low-vision users.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// Hard-coded pale greys that fall below the WCAG 1.4.3 contrast minimum.
struct ColorContrastInaccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            // ⚠️ Light grey on the default background: well under 4.5:1, so it's
            //    a strain for low-vision users and hard to read in bright light.
            Text("Checkout")
                .font(.title2).bold()
                .foregroundStyle(Color(white: 0.72))
            Text("Your order ships in 2–3 business days.")
                .foregroundStyle(Color(white: 0.78))
            // ⚠️ Faint button title with almost no contrast against its fill.
            Button("Place order") { }
                .tint(Color(white: 0.85))
                .buttonStyle(.borderedProminent)

            Text("Try reading this outside, or with Increase Contrast on.")
                .font(.footnote)
                .foregroundStyle(Color(white: 0.78))
        }
        .padding()
    }
}
