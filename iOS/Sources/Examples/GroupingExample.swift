import SwiftUI

// MARK: - Accessible

/// A profile card combined into a single element with one clear action.
struct GroupingAccessible: View {
    var body: some View {
        VStack {
            Button { } label: {
                ProfileCardContent()
            }
            .buttonStyle(.plain)
            // The four sub-views read as one element with one label…
            .accessibilityElement(children: .combine)
            // …or, for full control, replace .combine with .ignore and set a
            // manual .accessibilityLabel("Jane Appleseed, Product Designer").
            .accessibilityHint("Opens profile")
        }
        .padding()
    }
}

// MARK: - Inaccessible

/// The same card with no grouping: VoiceOver reads four disconnected fragments.
struct GroupingInaccessible: View {
    var body: some View {
        VStack {
            // ⚠️ Avatar, name, role, and chevron are four separate swipes, and
            //    there's no single action for the card.
            ProfileCardContent()
                .onTapGesture { }
        }
        .padding()
    }
}

// MARK: - Shared content

private struct ProfileCardContent: View {
    var body: some View {
        HStack {
            Image(systemName: "person.crop.circle.fill")
                .font(.largeTitle)
                .foregroundStyle(.tint)
            VStack(alignment: .leading) {
                Text("Jane Appleseed")
                Text("Product Designer")
                    .font(.caption)
                    .foregroundStyle(.secondary)
            }
            Spacer()
            Image(systemName: "chevron.right")
                .foregroundStyle(.secondary)
        }
        .padding()
        .background(.quaternary, in: .rect(cornerRadius: 12))
    }
}
