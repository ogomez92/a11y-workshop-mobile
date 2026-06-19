import SwiftUI

// MARK: - Accessible

/// Uses semantic fonts and `@ScaledMetric` so everything grows with the user's
/// preferred text size.
struct DynamicTypeAccessible: View {
    @ScaledMetric private var iconSize: CGFloat = 32

    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            Label {
                VStack(alignment: .leading) {
                    Text("Breaking: SwiftUI makes accessibility the default")
                        .font(.headline)
                    Text("A longer subtitle that should wrap onto multiple lines at large text sizes.")
                        .font(.subheadline)
                        .foregroundStyle(.secondary)
                }
            } icon: {
                Image(systemName: "newspaper.fill")
                    .resizable()
                    .scaledToFit()
                    .frame(width: iconSize, height: iconSize)
                    .foregroundStyle(.tint)
            }

            Text("Raise the text size in Control Center and watch this scale.")
                .font(.footnote)
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// Hard-coded point sizes and a clipped fixed-height row that ignore Dynamic
/// Type entirely.
struct DynamicTypeInaccessible: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            // ⚠️ Fixed point sizes don't respond to the user's text-size setting.
            // ⚠️ The fixed height + clipped() chops the text at large sizes.
            Text("Breaking: SwiftUI makes accessibility the default")
                .font(.system(size: 15))
                .frame(height: 20)
                .clipped()
            Text("A longer subtitle that should wrap onto multiple lines at large text sizes.")
                .font(.system(size: 11))
                .lineLimit(1)

            Text("Raise the text size in Control Center — nothing here changes.")
                .font(.system(size: 11))
                .foregroundStyle(.secondary)
        }
        .padding()
    }
}
